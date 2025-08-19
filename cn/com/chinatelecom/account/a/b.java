package cn.com.chinatelecom.account.a;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;

/* loaded from: classes3.dex */
public class b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0085 A[Catch: Exception -> 0x0089, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0089, blocks: (B:19:0x003b, B:54:0x0085), top: B:74:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x008a -> B:73:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r5) throws java.io.IOException {
        /*
            java.io.File r2 = c(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            if (r2 == 0) goto L92
            boolean r0 = r2.exists()
            if (r0 == 0) goto L92
            r1 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L47
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L47
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L44
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L44
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L41
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L41
        L21:
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L2b
            r5.append(r0)     // Catch: java.lang.Throwable -> L3f
            goto L21
        L2b:
            r2.close()     // Catch: java.lang.Exception -> L2f
            goto L33
        L2f:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L33:
            r3.close()     // Catch: java.lang.Exception -> L37
            goto L3b
        L37:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L3b:
            r4.close()     // Catch: java.lang.Exception -> L89
            goto L8d
        L3f:
            r0 = move-exception
            goto L4b
        L41:
            r0 = move-exception
            r2 = r1
            goto L4b
        L44:
            r0 = move-exception
            r2 = r1
            goto L4a
        L47:
            r0 = move-exception
            r4 = r1
            r2 = r1
        L4a:
            r3 = r2
        L4b:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L4f
            goto L6f
        L4f:
            r1 = move-exception
            if (r2 == 0) goto L5a
            r2.close()     // Catch: java.lang.Exception -> L56
            goto L5a
        L56:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L5a:
            if (r3 == 0) goto L64
            r3.close()     // Catch: java.lang.Exception -> L60
            goto L64
        L60:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L64:
            if (r4 == 0) goto L6e
            r4.close()     // Catch: java.lang.Exception -> L6a
            throw r1
        L6a:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6e:
            throw r1
        L6f:
            if (r2 == 0) goto L79
            r2.close()     // Catch: java.lang.Exception -> L75
            goto L79
        L75:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L79:
            if (r3 == 0) goto L83
            r3.close()     // Catch: java.lang.Exception -> L7f
            goto L83
        L7f:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L83:
            if (r4 == 0) goto L8d
            r4.close()     // Catch: java.lang.Exception -> L89
            goto L8d
        L89:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L8d:
            java.lang.String r0 = r5.toString()
            return r0
        L92:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.chinatelecom.account.a.b.a(android.content.Context):java.lang.String");
    }

    public static void a(Context context, String str) {
        File fileC = c(context);
        if (fileC == null || !fileC.exists()) {
            a(b(context), str);
        } else {
            a(fileC, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.io.File r5, java.lang.String r6) throws java.lang.Throwable {
        /*
            if (r5 == 0) goto L67
            boolean r0 = r5.exists()
            if (r0 == 0) goto L67
            r4 = 0
            java.io.FileWriter r3 = new java.io.FileWriter     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L61
            r0 = 0
            r3.<init>(r5, r0)     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L61
            java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L4b
            r2.<init>(r3)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L4b
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
            if (r0 == 0) goto L1c
            java.lang.String r6 = ""
        L1c:
            r2.write(r6)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
            r2.flush()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
            r2.close()     // Catch: java.lang.Exception -> L26
            goto L2a
        L26:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L2a:
            r3.close()     // Catch: java.lang.Exception -> L63
            return
        L2e:
            r1 = move-exception
            r4 = r2
            goto L4e
        L31:
            r0 = move-exception
            r4 = r2
            goto L38
        L34:
            r0 = move-exception
            goto L38
        L36:
            r0 = move-exception
            r3 = r4
        L38:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L4b
            if (r4 == 0) goto L45
            r4.close()     // Catch: java.lang.Exception -> L41
            goto L45
        L41:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L45:
            if (r3 == 0) goto L67
            r3.close()     // Catch: java.lang.Exception -> L63
            return
        L4b:
            r1 = move-exception
            if (r4 == 0) goto L56
        L4e:
            r4.close()     // Catch: java.lang.Exception -> L52
            goto L56
        L52:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L56:
            if (r3 == 0) goto L62
            r3.close()     // Catch: java.lang.Exception -> L5c
            throw r1
        L5c:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L61:
            r1 = move-exception
        L62:
            throw r1
        L63:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.chinatelecom.account.a.b.a(java.io.File, java.lang.String):void");
    }

    public static File b(Context context) throws IOException {
        if (context == null) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
            sb.append("/eAccount/Log/");
            File file = new File(StringBuilderCache.release(sb));
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "ipa_ol.ds");
            if (file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            file2.createNewFile();
            return file2;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static File c(Context context) {
        if (context != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
                sb.append("/eAccount/Log/");
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    return null;
                }
                File file2 = new File(file, "ipa_ol.ds");
                if (file2.exists()) {
                    return file2;
                }
                return null;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }
}
