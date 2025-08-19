package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12W7, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12W7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Throwable th = new Throwable();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", message);
        jSONObject.put("stack", th.toString());
        C12W1.LIZ.getClass();
        C12W1.LIZIZ().LIZIZ();
    }

    public static void LIZIZ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", message);
        jSONObject.put("stack", th.toString());
        C12W1.LIZ.getClass();
        C12W1.LIZIZ().LIZIZ();
    }
}
