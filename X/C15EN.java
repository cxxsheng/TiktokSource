package X;

import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.util.HashMap;

/* renamed from: X.15EN, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15EN implements IBasePushPermissionLoadStrategy<IPushPermissionGuideData> {
    public final /* synthetic */ C20633615hr LIZ;

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final PermissionType getPermissionType() {
        return PermissionType.PERMISSION_TYPE_CUSTOMIZED;
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
        return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15EO
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                IPushPermissionGuideData iPushPermissionGuideData2 = iPushPermissionGuideData;
                if (this.LIZ.LIZ.isAdded()) {
                    int i = C15EQ.LIZ[iPushPermissionGuideData2.LJII().ordinal()];
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            return;
                        }
                        ((HashMap) this.LIZ.LIZ.L).put(iPushPermissionGuideData2.LJII(), iPushPermissionGuideData2);
                        return;
                    }
                    C20633615hr c20633615hr = this.LIZ.LIZ;
                    if (c20633615hr.P || c20633615hr.getParentFragmentManager().isStateSaved()) {
                        return;
                    }
                    this.LIZ.LIZ.P = true;
                    PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(iPushPermissionGuideData2, new C15DS()).show(this.LIZ.LIZ.getParentFragmentManager(), String.valueOf(PermissionScene.SCENE_ENTER_SETTINGS));
                }
            }
        };
    }

    public C15EN(C20633615hr c20633615hr) {
        this.LIZ = c20633615hr;
    }
}
