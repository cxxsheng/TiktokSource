package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16gK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20878916gK {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LJII(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.liv696", "matj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static void LIZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C21223317um.LIZ(tag, message);
    }

    public static void LIZJ(String tag, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C21223317um.LIZJ(2, tag, null, throwable);
    }

    public static void LJ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C21223317um.LIZLLL(tag, message);
    }

    public static void LJFF(String str, Map map) {
        if (str.length() != 0) {
            LJI(str, LJII(map));
        }
    }

    public static void LJIIIIZZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C21223317um.LJ(tag, message, null);
    }

    public static void LIZLLL(String tag, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (tag.length() != 0) {
            LIZIZ(tag, String.valueOf(LJII(map)), null);
        }
    }

    public static void LJI(String str, JSONObject jSONObject) {
        if (str.length() != 0 && jSONObject != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C21223317um.LIZLLL(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public static void LIZIZ(String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C21223317um.LIZIZ(tag, message, th);
    }
}
