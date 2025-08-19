package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.SdkSharedPrefs;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.19pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21700719pa {
    public static final AtomicLong LIZ = new AtomicLong(0);
    public static long LIZIZ = -1;
    public static final int LIZJ = Runtime.getRuntime().availableProcessors() + 1;
    public static final AtomicInteger LIZLLL = new AtomicInteger(0);

    public static boolean LIZLLL(String str) {
        SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
        boolean zLIZJ = Setting.LIZLLL().LIZJ("sdk_use_app_download_handler", false);
        if (TTWebContext.LJFF() != null && zLIZJ) {
            if (!sdkSharedPrefs.LJIIIIZZ(9999, str)) {
                return false;
            }
            return true;
        }
        SharedPreferences sharedPreferences = sdkSharedPrefs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_downloadSize");
        if (sharedPreferences.getLong(StringBuilderCache.release(sb), -1L) <= 0) {
            return false;
        }
        int iLIZLLL = sdkSharedPrefs.LIZLLL();
        for (int i = 0; i < iLIZLLL; i++) {
            if (!sdkSharedPrefs.LJIIIIZZ(i, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZIZ(String str, String str2) throws Throwable {
        File file = new File(str2);
        SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
        SharedPreferences sharedPreferences = sdkSharedPrefs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_downloadSize");
        long j = sharedPreferences.getLong(StringBuilderCache.release(sb), -1L);
        int iLIZLLL = sdkSharedPrefs.LIZLLL();
        int iLJ = Setting.LIZLLL().LJ(10, "sdk_download_seg_num");
        if (file.exists() && sdkSharedPrefs.LIZIZ.getStringSet("downloadUrls", new HashSet()).contains(str) && j > 0 && iLIZLLL == iLJ) {
            sdkSharedPrefs.LIZIZ.getString("download_seg_list", "");
            StringBuffer stringBuffer = C21700119pU.LIZ;
            return LJ(j, str, str2);
        }
        sdkSharedPrefs.LIZIZ(sdkSharedPrefs.LIZLLL(), "clearUrl");
        if (iLIZLLL != iLJ) {
            sdkSharedPrefs.LIZIZ.edit().putInt("download_seg_num", iLJ).apply();
        }
        SdkSharedPrefs sdkSharedPrefs2 = TTWebContext.getInstance().getSdkSharedPrefs();
        sdkSharedPrefs2.LIZIZ(sdkSharedPrefs2.LIZLLL(), str);
        LIZ.set(0L);
        StringBuffer stringBuffer2 = C21700119pU.LIZ;
        long jLIZJ = LIZJ(str, str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[Download] download length:");
        sb2.append(jLIZJ);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
        if (jLIZJ <= 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[Download] DownloadUtil error. length:");
            sb3.append(jLIZJ);
            C21704019q7.LIZIZ(StringBuilderCache.release(sb3));
            return false;
        }
        SharedPreferences.Editor editorEdit = sdkSharedPrefs2.LIZIZ.edit();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("_downloadSize");
        editorEdit.putLong(StringBuilderCache.release(sb4), jLIZJ).apply();
        return LJ(jLIZJ, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZJ(java.lang.String r17, java.lang.String r18) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "[Download] fileclose failed."
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "1"
            java.lang.String r4 = "getLength"
            java.lang.String r3 = "c.b.ly.we.uti.DownloadUtils"
            java.lang.String r10 = "[Download] getLength failed! url:"
            r15 = -1
            r11 = r18
            r12 = r17
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> La6
            r0.<init>(r12)     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> La6
            java.net.URLConnection r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(r0)     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> La6
            java.net.HttpURLConnection r9 = (java.net.HttpURLConnection) r9     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> La6
            r0 = 5000(0x1388, float:7.006E-42)
            r9.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            java.lang.String r0 = "HEAD"
            r9.setRequestMethod(r0)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(r9)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 != r0) goto L35
            int r0 = r9.getContentLength()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            long r1 = (long) r0     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            goto L37
        L35:
            r1 = -1
        L37:
            r13 = 0
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 > 0) goto L41
            r9.disconnect()
            return r13
        L41:
            java.io.File r13 = new java.io.File     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            r13.<init>(r11)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            java.io.RandomAccessFile r8 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            java.lang.String r0 = "rwd"
            r8.<init>(r13, r0)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L68
            r8.setLength(r1)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L94
            r9.disconnect()
            r8.close()     // Catch: java.io.IOException -> L57
            goto L5f
        L57:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            X.C21704019q7.LIZJ(r7, r0)
            return r1
        L5f:
            return r1
        L60:
            r2 = move-exception
            goto L6a
        L62:
            r1 = move-exception
            r8 = 0
            goto L91
        L65:
            r2 = move-exception
            r9 = 0
            goto L69
        L68:
            r2 = move-exception
        L69:
            r8 = 0
        L6a:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L90
            java.lang.String r1 = " dest:"
            java.lang.String r0 = "\n"
            java.lang.String r0 = O.O.C(r10, r12, r1, r11, r0)     // Catch: java.lang.Throwable -> L90
            X.C21704019q7.LIZJ(r0, r2)     // Catch: java.lang.Throwable -> L90
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)     // Catch: java.lang.Throwable -> L90
            if (r9 == 0) goto L8f
            r9.disconnect()
            if (r8 == 0) goto L8f
            r8.close()     // Catch: java.io.IOException -> L88
            return r15
        L88:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            X.C21704019q7.LIZJ(r7, r0)
        L8f:
            return r15
        L90:
            r1 = move-exception
        L91:
            if (r9 == 0) goto La7
            goto L95
        L94:
            r1 = move-exception
        L95:
            r9.disconnect()
            if (r8 == 0) goto La7
            r8.close()     // Catch: java.io.IOException -> L9e
            throw r1
        L9e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            X.C21704019q7.LIZJ(r7, r0)
            throw r1
        La6:
            r1 = move-exception
        La7:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21700719pa.LIZJ(java.lang.String, java.lang.String):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0367 A[EDGE_INSN: B:181:0x0367->B:133:0x0367 BREAK  A[LOOP:0: B:8:0x002e->B:183:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(long r30, java.lang.String r32, final java.lang.String r33) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21700719pa.LJ(long, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00d9: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:34:0x00de (LINE:67502297), block:B:32:0x00d9 */
    public static boolean LIZ(URL url, long j, long j2, RandomAccessFile randomAccessFile) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        ReadableByteChannel readableByteChannelNewChannel = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setRequestMethod("GET");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bytes=");
                    sb.append(j);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb.append(j2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Range", StringBuilderCache.release(sb));
                    randomAccessFile.seek(j);
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 206) {
                        readableByteChannelNewChannel = Channels.newChannel(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection));
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4096);
                        while (readableByteChannelNewChannel.read(byteBufferAllocate) != -1) {
                            byteBufferAllocate.flip();
                            LIZ.addAndGet(byteBufferAllocate.limit());
                            randomAccessFile.getChannel().write(byteBufferAllocate);
                            byteBufferAllocate.clear();
                        }
                        TTWebContext.LJIIIZ().LIZJ(LIZ.get(), LIZIZ);
                    }
                    httpURLConnection.disconnect();
                    if (readableByteChannelNewChannel != null) {
                        try {
                            readableByteChannelNewChannel.close();
                            return true;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.DownloadUtils", "doDownload", "java/io/IOException", ProfileManager.VERSION);
                            C21704119q8.LIZIZ("ReadableByteChannel close failed", e.toString());
                        }
                    }
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.DownloadUtils", "doDownload", "java/lang/Exception", ProfileManager.VERSION);
                    C21704119q8.LIZIZ("doDownload error=", e.toString());
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (readableByteChannelNewChannel != null) {
                        try {
                            readableByteChannelNewChannel.close();
                            return false;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.ly.we.uti.DownloadUtils", "doDownload", "java/io/IOException", ProfileManager.VERSION);
                            C21704119q8.LIZIZ("ReadableByteChannel close failed", e3.toString());
                            return false;
                        }
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                if (0 != 0) {
                    try {
                        readableByteChannelNewChannel.close();
                        throw th;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.ly.we.uti.DownloadUtils", "doDownload", "java/io/IOException", ProfileManager.VERSION);
                        C21704119q8.LIZIZ("ReadableByteChannel close failed", e4.toString());
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            httpURLConnection = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
