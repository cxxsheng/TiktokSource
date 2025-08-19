package X;

import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("device_score")
/* renamed from: X.01zI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C555301zI {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Float LIZ() {
        /*
            java.lang.String r3 = "overall_score"
            r5 = 0
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L32
            java.lang.Class<com.google.gson.JsonObject> r1 = com.google.gson.JsonObject.class
            java.lang.String r0 = "device_score"
            java.lang.Object r1 = r2.getValueSafely(r0, r1, r5)     // Catch: java.lang.Throwable -> L32
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L1e
            boolean r0 = r1.has(r3)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L1b
            r1 = r5
        L1b:
            if (r1 == 0) goto L1e
            goto L20
        L1e:
            r1 = r5
            goto L2e
        L20:
            com.google.gson.JsonPrimitive r0 = r1.getAsJsonPrimitive(r3)     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L1e
            float r0 = r0.getAsFloat()     // Catch: java.lang.Throwable -> L32
            java.lang.Float r1 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Throwable -> L32
        L2e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L32
            goto L45
        L32:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.set1.dev24"
            java.lang.String r2 = "gove4sco"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L45:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L4c
            r5 = r1
        L4c:
            java.lang.Float r5 = (java.lang.Float) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C555301zI.LIZ():java.lang.Float");
    }
}
