package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.zip.Inflater;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449050HcS {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(android.content.Intent r12) {
        /*
            java.lang.String r9 = "open_url"
            java.lang.String r2 = ""
            java.lang.String r10 = "uncompressed vivo channel push msgBody = "
            java.lang.String r0 = "push_body"
            java.lang.String r3 = r12.getStringExtra(r0)
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L15
            r0 = r3
            goto L16
        L15:
            r0 = r2
        L16:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r9)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = "JSONObject(jsonStr ?: EM…SH_ACTIVITY_OPEN_URL_KEY)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L23
            return r1
        L23:
            r1 = move-exception
            java.lang.String r8 = "c.s.a.u.route_monitor.LaunchInfoHelper"
            java.lang.String r7 = "getOpenUrlFromPushActivity"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r8, r7, r6, r5)
            com.ss.android.ugc.route_monitor.utils.Logger r0 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            r0.LIZ(r1)
            android.os.Bundle r1 = r12.getExtras()
            r12 = 0
            if (r1 == 0) goto L6c
            java.lang.String r0 = "message_from"
            java.lang.Object r11 = r1.get(r0)
            if (r11 == 0) goto L6c
            boolean r1 = r11 instanceof java.lang.String
            java.lang.String r4 = "gint3ex"
            java.lang.String r0 = "c.s.a.u.route_monitor.ut.IntentDataHelper"
            if (r1 == 0) goto L5c
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> L52
            int r1 = java.lang.Integer.parseInt(r11)     // Catch: java.lang.Throwable -> L52
            goto L6d
        L52:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r0, r4, r6, r5)
            com.ss.android.ugc.route_monitor.utils.Logger r0 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            r0.LIZ(r1)
            goto L6c
        L5c:
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch: java.lang.Throwable -> L63
            int r1 = r11.intValue()     // Catch: java.lang.Throwable -> L63
            goto L6d
        L63:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r0, r4, r6, r5)
            com.ss.android.ugc.route_monitor.utils.Logger r0 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            r0.LIZ(r1)
        L6c:
            r1 = 0
        L6d:
            r0 = 11
            if (r0 != r1) goto L72
            r12 = 1
        L72:
            if (r12 == 0) goto La7
            r0 = 8
            byte[] r1 = android.util.Base64.decode(r3, r0)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = "Base64.decode(jsonStr, Base64.URL_SAFE)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L98
            java.lang.String r4 = LIZIZ(r1)     // Catch: java.lang.Throwable -> L98
            com.ss.android.ugc.route_monitor.utils.Logger r3 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ     // Catch: java.lang.Throwable -> L98
            java.lang.String r1 = "LaunchInfoHelper"
            java.lang.String r0 = r10.concat(r4)     // Catch: java.lang.Throwable -> L98
            r3.i(r1, r0)     // Catch: java.lang.Throwable -> L98
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L98
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r9)     // Catch: java.lang.Throwable -> L98
            goto La1
        L98:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r8, r7, r6, r5)
            com.ss.android.ugc.route_monitor.utils.Logger r0 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            r0.LIZ(r1)
        La1:
            java.lang.String r0 = "try {\n                  …_STRING\n                }"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
        La7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C449050HcS.LIZ(android.content.Intent):java.lang.String");
    }

    @JvmStatic
    public static final String LIZIZ(byte[] bArr) throws IOException {
        Inflater inflater = new Inflater();
        inflater.reset();
        inflater.setInput(bArr, 0, bArr.length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        try {
            try {
                byte[] bArr2 = new byte[1024];
                while (!inflater.finished()) {
                    byteArrayOutputStream.write(bArr2, 0, inflater.inflate(bArr2));
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkExpressionValueIsNotNull(byteArray, "o.toByteArray()");
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.LaunchInfoHelper", "uncompressToString", "java/io/IOException", ProfileManager.VERSION);
                    Logger.LIZJ.LIZ(e);
                }
                bArr = byteArray;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.route_monitor.LaunchInfoHelper", "uncompressToString", "java/io/IOException", ProfileManager.VERSION);
                    Logger.LIZJ.LIZ(e2);
                    throw th;
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.route_monitor.LaunchInfoHelper", "uncompressToString", "java/lang/Exception", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(e3);
            try {
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.route_monitor.LaunchInfoHelper", "uncompressToString", "java/io/IOException", ProfileManager.VERSION);
                Logger.LIZJ.LIZ(e4);
            }
        }
        inflater.end();
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(encoding)");
        return new String(bArr, charsetForName);
    }
}
