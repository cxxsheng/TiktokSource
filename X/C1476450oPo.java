package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476450oPo {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(File res) {
        List<C1476470oPq> list;
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(res, "res");
        C1476430oPm c1476430oPmLIZJ = LIZJ(FilesKt__UtilsKt.resolve(res, "config.json"));
        if (c1476430oPmLIZJ != null && (list = c1476430oPmLIZJ.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C1476470oPq c1476470oPq = (C1476470oPq) next;
                    if (Intrinsics.areEqual(c1476470oPq.LIZ, "panel") && Intrinsics.areEqual(c1476470oPq.LIZIZ, "introduce")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1476470oPq c1476470oPq2 = (C1476470oPq) next;
            if (c1476470oPq2 != null && (str = c1476470oPq2.LIZJ) != null) {
                return str;
            }
            return "";
        }
        return "";
    }

    public static C1476430oPm LIZJ(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                try {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                        try {
                            String text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            try {
                                try {
                                    return C1476440oPn.LIZ(new JSONObject(text));
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ut.ope4", "pares2con", "org/json/JSONException", ProfileManager.VERSION);
                                    return null;
                                }
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.ope.ut.ope4", "reajfinpstr1", "org/json/JSONException", ProfileManager.VERSION);
                                return null;
                            }
                        } finally {
                            th = th;
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.l.bro2.ope.ut.ope4", "reajfinpstr1", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.l.bro2.ope.ut.ope4", "ginpstr1bpat", "java/io/IOException", ProfileManager.VERSION);
                }
            } else {
                try {
                    FilesKt__UtilsKt.deleteRecursively(file);
                    return null;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.a.l.bro2.ope.ut.ope4", "ginpstr1bpat", "java/io/IOException", ProfileManager.VERSION);
                    ALogger.e("GameFileUtils", String.valueOf(e5.getMessage()));
                    return null;
                }
            }
        }
        return null;
    }

    public static String LIZLLL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(url, "")) {
            return "";
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new URL(url).openStream()));
            StringBuilder sb = new StringBuilder();
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                sb.append(line);
            }
            bufferedReader.close();
            String string = sb.toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.ut.ope4", "reafiwur", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OpenPlatformFileUtil : ");
            sb2.append(th);
            ALogger.e("OpenPlatform", StringBuilderCache.release(sb2));
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] LIZIZ(java.lang.String r10) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "1"
            java.lang.String r4 = "lores2"
            java.lang.String r3 = "c.b.a.l.bro2.ope.ut.ope4"
            java.lang.String r0 = "src"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 20480(0x5000, float:2.8699E-41)
            byte[] r9 = new byte[r0]
            r8 = 0
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L88
            r7.<init>(r10)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L88
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            int r0 = r7.available()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
        L20:
            int r1 = r7.read(r9)     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> L83
            r0 = -1
            if (r1 == r0) goto L2c
            r0 = 0
            r2.write(r9, r0, r1)     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> L83
            goto L20
        L2c:
            r2.flush()     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> L83
            byte[] r1 = r2.toByteArray()     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> L83
            r7.close()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4d
            goto L3e
        L37:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)     // Catch: java.lang.Throwable -> L4d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L4d
        L3e:
            r2.close()     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L4a
            goto L4c
        L42:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)     // Catch: java.lang.Throwable -> L4a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L4a:
            r0 = move-exception
            throw r0
        L4c:
            return r1
        L4d:
            r0 = move-exception
            throw r0
        L4f:
            r1 = move-exception
            goto L59
        L51:
            r1 = move-exception
            goto L85
        L53:
            r1 = move-exception
            r2 = r8
            goto L59
        L56:
            r1 = move-exception
            r2 = r8
            r7 = r8
        L59:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L83
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L83
            if (r7 == 0) goto L71
            r7.close()     // Catch: java.io.IOException -> L67 java.lang.Throwable -> L6f
            goto L71
        L67:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)     // Catch: java.lang.Throwable -> L6f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L6f
            goto L71
        L6f:
            r0 = move-exception
            throw r0
        L71:
            if (r2 == 0) goto L82
            r2.close()     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L7f
            goto L81
        L77:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)     // Catch: java.lang.Throwable -> L7f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L7f
            return r8
        L7f:
            r0 = move-exception
            throw r0
        L81:
            return r8
        L82:
            return r8
        L83:
            r1 = move-exception
            r8 = r2
        L85:
            r2 = r8
            r8 = r7
            goto L8a
        L88:
            r1 = move-exception
            r2 = r8
        L8a:
            if (r8 == 0) goto L9a
            r8.close()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> L98
            goto L9a
        L90:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)     // Catch: java.lang.Throwable -> L98
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L98
            goto L9a
        L98:
            r0 = move-exception
            throw r0
        L9a:
            if (r2 == 0) goto Laa
            r2.close()     // Catch: java.io.IOException -> La0 java.lang.Throwable -> La8
            throw r1
        La0:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)     // Catch: java.lang.Throwable -> La8
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> La8
            throw r1
        La8:
            r0 = move-exception
            throw r0
        Laa:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1476450oPo.LIZIZ(java.lang.String):byte[]");
    }
}
