package X;

import android.os.SystemClock;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.opt.ad.PreloadClassAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C708902iy {
    public static boolean LIZ;

    /* JADX WARN: Removed duplicated region for block: B:47:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ() throws java.lang.Throwable {
        /*
            java.lang.String r1 = "classes_jb"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "reacla1"
            java.lang.String r3 = "c.s.a.u.aw.op.ad.pre13"
            android.os.SystemClock.uptimeMillis()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r9 = 0
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()     // Catch: java.io.IOException -> L54 java.lang.Throwable -> L7b
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.io.IOException -> L54 java.lang.Throwable -> L7b
            java.io.InputStream r7 = r0.open(r1)     // Catch: java.io.IOException -> L54 java.lang.Throwable -> L7b
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L51
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L51
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L51
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L51
        L2a:
            java.lang.String r0 = r2.readLine()     // Catch: java.io.IOException -> L4c java.lang.Throwable -> L78
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.trim()     // Catch: java.io.IOException -> L4c java.lang.Throwable -> L78
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.io.IOException -> L4c java.lang.Throwable -> L78
            if (r0 != 0) goto L2a
            r8.add(r1)     // Catch: java.io.IOException -> L4c java.lang.Throwable -> L78
            goto L2a
        L3e:
            if (r7 == 0) goto L6c
            r7.close()     // Catch: java.io.IOException -> L44
            goto L6c
        L44:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L6c
        L4c:
            r0 = move-exception
            goto L57
        L4e:
            r1 = move-exception
            r2 = r9
            goto L79
        L51:
            r0 = move-exception
            r2 = r9
            goto L57
        L54:
            r0 = move-exception
            r2 = r9
            r7 = r2
        L57:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L78
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L78
            if (r7 == 0) goto L6a
            r7.close()     // Catch: java.io.IOException -> L63
            goto L6a
        L63:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6a:
            if (r2 == 0) goto L77
        L6c:
            r2.close()     // Catch: java.io.IOException -> L70
            return r8
        L70:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L77:
            return r8
        L78:
            r1 = move-exception
        L79:
            r9 = r7
            goto L7d
        L7b:
            r1 = move-exception
            r2 = r9
        L7d:
            if (r9 == 0) goto L8a
            r9.close()     // Catch: java.io.IOException -> L83
            goto L8a
        L83:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L8a:
            if (r2 == 0) goto L97
            r2.close()     // Catch: java.io.IOException -> L90
            throw r1
        L90:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L97:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C708902iy.LIZIZ():java.util.List");
    }

    public static void LIZJ(int i) {
        if (!LIZ && PreloadClassAB.LIZLLL == i) {
            LIZ = true;
            int i2 = PreloadClassAB.LJ;
            if (i2 > 0) {
                ThreadUtils.LIZJ(i2, new Runnable() { // from class: X.02j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Task.callInBackground(new CallableC709002iz());
                    }
                });
            } else {
                Task.callInBackground(new CallableC709002iz());
            }
        }
    }

    public static void LIZ(List<String> list) throws InterruptedException {
        int i = PreloadClassAB.LJFF;
        int i2 = PreloadClassAB.LJI;
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        int i3 = ((size + i) - 1) / i;
        ArrayList arrayList2 = new ArrayList(i3);
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 * i;
            i4++;
            int i6 = i4 * i;
            if (i6 >= size) {
                i6 = size;
            }
            arrayList2.add(arrayList.subList(i5, i6));
        }
        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            List list2 = (List) arrayList2.get(i7);
            if (list2 != null && !list2.isEmpty()) {
                SystemClock.uptimeMillis();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) it.next());
                    } catch (ClassNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.ad.pre13", "locla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    }
                }
            }
            if (i7 < arrayList2.size() - 1) {
                try {
                    Thread.sleep(i2);
                } catch (InterruptedException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.op.ad.pre13", "loclaspl", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        }
    }
}
