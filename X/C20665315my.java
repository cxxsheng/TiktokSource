package X;

import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20665315my {
    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONArray LIZ(java.lang.String r4) {
        /*
            if (r4 == 0) goto La
            int r0 = r4.length()     // Catch: java.lang.Exception -> L13
            if (r0 == 0) goto La
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            if (r0 != 0) goto L22
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L13
            r0.<init>(r4)     // Catch: java.lang.Exception -> L13
            return r0
        L13:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.ass1.uti.JsonUtilKt"
            java.lang.String r0 = "toJSONArrayOrNull"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
        L22:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20665315my.LIZ(java.lang.String):org.json.JSONArray");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LIZIZ(java.lang.String r4) {
        /*
            if (r4 == 0) goto La
            int r0 = r4.length()     // Catch: java.lang.Exception -> L13
            if (r0 == 0) goto La
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            if (r0 != 0) goto L22
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L13
            r0.<init>(r4)     // Catch: java.lang.Exception -> L13
            return r0
        L13:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.ass1.uti.JsonUtilKt"
            java.lang.String r0 = "tjsonobornu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
        L22:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20665315my.LIZIZ(java.lang.String):org.json.JSONObject");
    }

    public static final Object LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (StringsKt__StringsKt.startsWith$default((CharSequence) str, '{', false, 2, (Object) null)) {
            return LIZIZ(str);
        }
        if (!StringsKt__StringsKt.startsWith$default((CharSequence) str, '[', false, 2, (Object) null)) {
            return null;
        }
        return LIZ(str);
    }
}
