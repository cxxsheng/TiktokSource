package X;

import O.O;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gDJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161180gDJ {
    public static IMotionDetector LIZ;
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("campaign", "Campaign", "BDUG_BID");

    public static void LIZIZ() {
        try {
            IMotionDetector iMotionDetector = LIZ;
            if (iMotionDetector != null) {
                iMotionDetector.stop();
            }
            LIZ = null;
            C1147990fs2.LIZ("ShakeDisableUtils", " destroyShakeListener.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.ut.cam9", "desshalis", "java/lang/Exception", ProfileManager.VERSION);
            C1147990fs2.LIZIZ("ShakeDisableUtils", O.C("destroyShakeListener. error = ", e.getMessage()));
        }
    }

    public static AbsBulletContainerActivity LIZ(Activity activity) {
        AbsBulletContainerActivity absBulletContainerActivity;
        if (ABManager.getInstance().getBooleanValue(true, "limit_ug_shack_listener", 31744, false)) {
            if ((activity instanceof AbsBulletContainerActivity) && (absBulletContainerActivity = (AbsBulletContainerActivity) activity) != null && LIZIZ.contains(absBulletContainerActivity.getBid())) {
                return absBulletContainerActivity;
            }
        } else if (activity instanceof AbsBulletContainerActivity) {
            return (AbsBulletContainerActivity) activity;
        }
        return null;
    }

    public static boolean LIZJ(String str) {
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "campaign_shake_disable");
            if (queryParameterSafely != null) {
                try {
                    if (Integer.parseInt(queryParameterSafely) == 1) {
                        return false;
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.ut.cam9", "iscam1shaena", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            }
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.awe1.ut.cam9", "iscam1shaena", "java/lang/Exception", ProfileManager.VERSION);
            C1147990fs2.LIZJ("ShakeDisableUtils", e2.getLocalizedMessage(), e2);
            return false;
        }
    }
}
