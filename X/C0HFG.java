package X;

import android.app.Activity;
import com.byted.mgl.merge.service.api.shortcut.BdpShortcutService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.shortcut.AddShortcutExperiment;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.bdp.appbase.util.RomUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HFG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HFG extends AbstractProcess {
    public final String LIZJ;

    @Override // com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess
    public final void LIZJ() {
    }

    @Override // com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess
    public final void LIZLLL(final AbstractProcess.Action action) {
        if (((Boolean) AddShortcutExperiment.LIZLLL.getValue()).booleanValue()) {
            int iIsRomPermissionGranted = ((BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class)).isRomPermissionGranted();
            if (iIsRomPermissionGranted != 0) {
                if (iIsRomPermissionGranted != 1) {
                    if (iIsRomPermissionGranted == 2) {
                        C0HCX.LJII(this.LIZ.LIZ.getCurrentActivity(), this.LIZ.LJI, new C0HCZ() { // from class: X.0HFH
                            @Override // X.C0HCZ
                            public final void onGranted() {
                                BdpLogger.i(this.LIZ.LIZJ, "requestShortcutPermission onGranted");
                                this.LIZ.LIZ(action);
                            }

                            @Override // X.C0HCZ
                            public final void onUncertain() {
                                BdpLogger.i(this.LIZ.LIZJ, "requestShortcutPermission onUncertain");
                                this.LIZ.LIZ(action);
                            }

                            @Override // X.C0HCZ
                            public final void onDenied(int i) {
                                ResultType resultType;
                                BdpLogger.i(this.LIZ.LIZJ, "requestShortcutPermission onDenied");
                                C0HFG c0hfg = this.LIZ;
                                if (i == 0) {
                                    resultType = ResultType.PERMISSION_DENY;
                                } else {
                                    resultType = ResultType.ROM_PERMISSION_DENY;
                                }
                                c0hfg.LIZIZ(resultType, ProfileManager.VERSION);
                            }
                        });
                        return;
                    }
                    return;
                } else {
                    BdpLogger.i(this.LIZJ, "isRomPermissionGranted onGranted");
                    LIZ(action);
                    return;
                }
            }
            C0HCX.LJII(this.LIZ.LIZ.getCurrentActivity(), this.LIZ.LJI, new C0HCZ() { // from class: X.0HFH
                @Override // X.C0HCZ
                public final void onGranted() {
                    BdpLogger.i(this.LIZ.LIZJ, "requestShortcutPermission onGranted");
                    this.LIZ.LIZ(action);
                }

                @Override // X.C0HCZ
                public final void onUncertain() {
                    BdpLogger.i(this.LIZ.LIZJ, "requestShortcutPermission onUncertain");
                    this.LIZ.LIZ(action);
                }

                @Override // X.C0HCZ
                public final void onDenied(int i) {
                    ResultType resultType;
                    BdpLogger.i(this.LIZ.LIZJ, "requestShortcutPermission onDenied");
                    C0HFG c0hfg = this.LIZ;
                    if (i == 0) {
                        resultType = ResultType.PERMISSION_DENY;
                    } else {
                        resultType = ResultType.ROM_PERMISSION_DENY;
                    }
                    c0hfg.LIZIZ(resultType, ProfileManager.VERSION);
                }
            });
            return;
        }
        Activity currentActivity = this.LIZ.LIZ.getCurrentActivity();
        RomUtil.RomEntity romEntity = this.LIZ.LJI;
        C0HCZ c0hcz = new C0HCZ() { // from class: X.0HFI
            @Override // X.C0HCZ
            public final void onGranted() {
                this.LIZ.LIZ(action);
            }

            @Override // X.C0HCZ
            public final void onUncertain() {
                this.LIZ.LIZ(action);
            }

            @Override // X.C0HCZ
            public final void onDenied(int i) {
                ResultType resultType;
                C0HFG c0hfg = this.LIZ;
                if (i == 0) {
                    resultType = ResultType.PERMISSION_DENY;
                } else {
                    resultType = ResultType.ROM_PERMISSION_DENY;
                }
                c0hfg.LIZIZ(resultType, "0");
            }
        };
        if (((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(currentActivity, "com.android.launcher.permission.INSTALL_SHORTCUT")) {
            C0HCX.LIZ(currentActivity, romEntity, c0hcz);
        } else {
            C0HCX.LJII(currentActivity, romEntity, c0hcz);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HFG(C0HFQ chain, C0HFE c0hfe) {
        super(chain, c0hfe);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZJ = "ProcessPermission";
    }
}
