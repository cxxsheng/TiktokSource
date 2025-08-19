package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ZF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Object obj) {
        if (obj != null) {
            try {
                String json = new Gson().toJson(obj);
                Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(any)");
                return json;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.motion.ut.Utils", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "{}";
            }
        }
        return "{}";
    }
}
