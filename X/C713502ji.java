package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C713502ji {
    public static final List<String> LIZ = Arrays.asList("Signal Catcher", "RenderThread", "HeapTaskDaemon", "FinalizerDaemon", "VideoRender", "AudioTrack");

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.lang.String> LIZIZ() throws java.io.IOException {
        /*
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "1"
            java.lang.String r5 = "gthili"
            java.lang.String r4 = "c.s.a.u.aw.boo3.tid"
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "/proc/"
            r1.append(r0)
            int r0 = android.os.Process.myPid()
            r1.append(r0)
            java.lang.String r0 = "/task/"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            boolean r0 = r2.isDirectory()
            if (r0 != 0) goto L32
            return r9
        L32:
            java.io.File[] r8 = r2.listFiles()
            if (r8 != 0) goto L39
            return r9
        L39:
            int r3 = r8.length
            r2 = 0
        L3b:
            if (r2 >= r3) goto La3
            r0 = r8[r2]
            r12 = 0
            java.io.BufferedReader r10 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L73
            java.io.FileReader r11 = new java.io.FileReader     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Throwable -> L73
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = "/stat"
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L73
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L73
            r0 = 100
            r10.<init>(r11, r0)     // Catch: java.lang.Throwable -> L73
            java.lang.String r1 = r10.readLine()     // Catch: java.lang.Throwable -> L70
            r10.close()     // Catch: java.io.IOException -> L68
            goto L88
        L68:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L88
        L70:
            r1 = move-exception
            r12 = r10
            goto L74
        L73:
            r1 = move-exception
        L74:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> L94
            if (r12 == 0) goto L86
            r12.close()     // Catch: java.io.IOException -> L7f
            goto L86
        L7f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L86:
            java.lang.String r1 = ""
        L88:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L91
            r9.add(r1)
        L91:
            int r2 = r2 + 1
            goto L3b
        L94:
            r1 = move-exception
            if (r12 == 0) goto La2
            r12.close()     // Catch: java.io.IOException -> L9b
            throw r1
        L9b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        La2:
            throw r1
        La3:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C713502ji.LIZIZ():java.util.List");
    }

    public static void LIZ(String[] strArr, InterfaceC713702jk interfaceC713702jk) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        if (!arrayList.isEmpty() && strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                Iterator it = arrayList.iterator();
                int i = -2;
                while (it.hasNext()) {
                    try {
                        String[] strArrSplit = ((String) it.next()).split("\\)")[0].split("\\(");
                        if (TextUtils.equals(str, strArrSplit[1].trim())) {
                            i = Integer.parseInt(strArrSplit[0].trim());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.boo3.tid", "fettid1bnam1", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
                if (i != -2) {
                    interfaceC713702jk.LIZ(i);
                }
            }
        }
    }
}
