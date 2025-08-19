package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C437201gF {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("message_reach_red_dot_features", 1);

    public static void LIZ(Map map) {
        Keva keva = LIZ;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        try {
            keva.storeString("red_dot_features", GsonUtil.toJson(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.ca.MsgReachRedDotFeaturesCache", "updateRedDotFeatures", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("CommonKevaUtils", O.C("can storeGsonObject ", Map.class.getSimpleName(), ", key=red_dot_features"), e);
        }
    }
}
