package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import org.json.JSONObject;

/* renamed from: X.1Gam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339251Gam {
    public static final boolean LIZ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final JSONObject LIZIZ(Object obj) {
        try {
            Gson gson = C496101pk.LIZ;
            return FastJSONObject.anyToJSONObject(C496101pk.LIZ, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.ext1.StringExtensionsKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LIZJ(java.lang.String r4) {
        /*
            if (r4 == 0) goto La
            int r0 = r4.length()     // Catch: java.lang.Exception -> L13
            if (r0 == 0) goto La
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            if (r0 != 0) goto L1f
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L13
            r0.<init>(r4)     // Catch: java.lang.Exception -> L13
            return r0
        L13:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.mar.sd.im.ext1.StringExtensionsKt"
            java.lang.String r0 = "tjsonobornu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L1f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2339251Gam.LIZJ(java.lang.String):org.json.JSONObject");
    }
}
