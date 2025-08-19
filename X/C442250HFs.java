package X;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: X.0HFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442250HFs {
    public static C442250HFs LIZIZ;
    public final JSONObject LIZ;

    public static C442250HFs LIZIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (C442250HFs.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C442250HFs(context);
                }
            }
        }
        return LIZIZ;
    }

    public final String LIZ(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str) || (jSONObject = this.LIZ) == null) {
            return null;
        }
        return jSONObject.optString(str, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C442250HFs(android.content.Context r10) throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r4 = "c.s.a.u.aw.ap.ser.awe25"
            java.lang.String r3 = "1"
            r9.<init>()
            java.lang.String r1 = "assets-map/aweme.json"
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "reaasstx"
            r8 = 0
            android.content.res.AssetManager r0 = r10.getAssets()     // Catch: java.io.IOException -> L31 java.lang.Throwable -> L70
            java.io.InputStream r5 = r0.open(r1)     // Catch: java.io.IOException -> L31 java.lang.Throwable -> L70
            int r0 = r5.available()     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L64
            byte[] r2 = new byte[r0]     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L64
            r5.read(r2)     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L64
            r5.close()     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L64
            java.lang.String r1 = new java.lang.String     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L64
            java.lang.String r0 = "utf-8"
            r1.<init>(r2, r0)     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L64
            r5.close()     // Catch: java.io.IOException -> L44
            goto L48
        L2f:
            r0 = move-exception
            goto L33
        L31:
            r0 = move-exception
            r5 = r8
        L33:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r6, r7, r3)     // Catch: java.lang.Throwable -> L64
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L64
            if (r5 == 0) goto L49
            r5.close()     // Catch: java.io.IOException -> L3f
            goto L49
        L3f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r6, r7, r3)
            goto L49
        L44:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r6, r7, r3)
        L48:
            r8 = r1
        L49:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L63
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L57
            r0.<init>(r8)     // Catch: org.json.JSONException -> L57
            r9.LIZ = r0     // Catch: org.json.JSONException -> L57
            return
        L57:
            r2 = move-exception
            java.lang.String r1 = "<i"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
        L63:
            return
        L64:
            r1 = move-exception
            if (r5 == 0) goto L71
            r5.close()     // Catch: java.io.IOException -> L6b
            throw r1
        L6b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r6, r7, r3)
            throw r1
        L70:
            r1 = move-exception
        L71:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C442250HFs.<init>(android.content.Context):void");
    }
}
