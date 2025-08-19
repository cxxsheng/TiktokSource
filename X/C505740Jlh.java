package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0Jlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505740Jlh {
    public static final JsonObject LIZIZ(JsonElement jsonElement) {
        Object objCreateFailure;
        boolean z = false;
        if (jsonElement != null && jsonElement.isJsonObject()) {
            z = true;
        }
        Object obj = null;
        if (!z) {
            return null;
        }
        try {
            objCreateFailure = jsonElement.getAsJsonObject();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.p.del1.poi29", "optasjob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonObject) obj;
    }

    public static final JsonObject LIZJ(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            return LIZIZ(jsonElement);
        }
        return null;
    }

    public static final JsonArray LIZ(JsonObject jsonObject, String str) {
        Object objCreateFailure;
        JsonElement jsonElement = jsonObject.get(str);
        Object obj = null;
        if (jsonElement == null || !jsonElement.isJsonArray()) {
            return null;
        }
        try {
            objCreateFailure = jsonElement.getAsJsonArray();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.p.del1.poi29", "optasjar", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonArray) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZLLL(com.google.gson.JsonObject r5, java.lang.String r6) {
        /*
            com.google.gson.JsonElement r6 = r5.get(r6)
            java.lang.String r5 = "c.b.lo.hos.p.plu.p.del1.poi29"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Throwable"
            r2 = 0
            if (r6 == 0) goto L1f
            boolean r1 = r6.isJsonPrimitive()
            r0 = 1
            if (r1 == r0) goto L15
            r0 = 0
        L15:
            if (r0 == 0) goto L1f
            com.google.gson.JsonPrimitive r1 = r6.getAsJsonPrimitive()     // Catch: java.lang.Throwable -> L21
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L21
            goto L2e
        L1f:
            r1 = r2
            goto L37
        L21:
            r1 = move-exception
            java.lang.String r0 = "optasjpri9"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r1)
        L2e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L35
            r1 = r2
        L35:
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
        L37:
            if (r1 == 0) goto L3a
            goto L3c
        L3a:
            r1 = r2
            goto L40
        L3c:
            java.lang.String r1 = r1.getAsString()     // Catch: java.lang.Throwable -> L44
        L40:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L44
            goto L51
        L44:
            r1 = move-exception
            java.lang.String r0 = "optasstr"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r1)
        L51:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L58
            r2 = r1
        L58:
            java.lang.String r2 = (java.lang.String) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C505740Jlh.LIZLLL(com.google.gson.JsonObject, java.lang.String):java.lang.String");
    }
}
