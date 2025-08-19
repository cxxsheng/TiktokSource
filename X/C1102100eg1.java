package X;

import android.app.Activity;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0eg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102100eg1 extends AbstractC1103300ehx<String> implements C0UKO {
    public C1102100eg1() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) (obj instanceof InterfaceC1106670enO ? obj : null);
        if (interfaceC1106670enO != null) {
            interfaceC1106670enO.LIZ(ProcessLifecycleOwner.Companion.get(), new InterfaceC1106700enR() { // from class: X.0eg3
                @Override // X.InterfaceC1106700enR
                public final void LIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void LIZLLL(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void onPause(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void onResume(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    ALog.i("LynxUrlData", "onResume activityName:" + activity.getClass().getCanonicalName());
                    if (activity instanceof AbsBulletContainerActivity) {
                        try {
                            String strValueOf = String.valueOf(((AbsBulletContainerActivity) activity).getSchema());
                            if (strValueOf.length() == 0) {
                                this.LIZ.LJIILIIL("");
                                ALog.i("LynxUrlData", "getUrl null");
                                return;
                            } else {
                                ALog.i("LynxUrlData", "getUrl:".concat(strValueOf));
                                this.LIZ.LJIILIIL(strValueOf);
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.ev.LynxUrlData$1", "ores3", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.i("LynxUrlData", "getUrl error:" + e);
                            return;
                        }
                    }
                    this.LIZ.LJIILIIL("");
                }
            }, null);
        }
    }

    public final void LJIILIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx url change:");
        sb.append(str);
        ALog.i("LynxUrlData", StringBuilderCache.release(sb));
        setValue(str);
    }
}
