package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jNI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1282690jNI {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LockInfo{timestamp=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", rawAtrace='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", topActivityName='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", blockStackInfo='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", completeBlockStackInfo='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", ownerStackInfo='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", ownerThreadName='");
        sb.append(this.LJII);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[Catch: all -> 0x0064, TryCatch #0 {, blocks: (B:13:0x0031, B:18:0x004e, B:20:0x0052, B:21:0x0054, B:23:0x005c, B:24:0x005f, B:26:0x0061, B:17:0x0040), top: B:42:0x0031, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1282690jNI LIZ(java.lang.String r12) throws java.lang.NumberFormatException {
        /*
            r2 = 0
            if (r12 == 0) goto L8f
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L8f
            java.lang.String r0 = "&#&"
            java.lang.String[] r3 = r12.split(r0)
            int r1 = r3.length
            r0 = 3
            if (r1 == r0) goto L14
            return r2
        L14:
            r0 = 0
            r0 = r3[r0]
            long r8 = java.lang.Long.parseLong(r0)
            r0 = 1
            r0 = r3[r0]
            long r10 = java.lang.Long.parseLong(r0)
            r0 = 2
            r12 = r3[r0]
            X.0jNI r7 = new X.0jNI
            r7.<init>(r8, r10, r12)
            boolean r0 = com.bytedance.monitor.collector.LockMonitorManager.openFetchStack
            if (r0 == 0) goto L8b
            java.util.concurrent.BlockingQueue<java.lang.String> r6 = com.bytedance.monitor.collector.LockMonitorManager.sStackBlockingQueue
            monitor-enter(r6)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> L3f java.lang.Throwable -> L64
            r0 = 200(0xc8, double:9.9E-322)
            java.lang.Object r0 = r6.poll(r0, r3)     // Catch: java.lang.InterruptedException -> L3f java.lang.Throwable -> L64
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.InterruptedException -> L3f java.lang.Throwable -> L64
            r2 = r0
            if (r2 != 0) goto L61
            goto L4e
        L3f:
            r5 = move-exception
            java.lang.String r4 = "c.b.mon.collector.LockMonitorManager$LockInfo"
            java.lang.String r3 = "createLockInfo"
            java.lang.String r1 = "java/lang/InterruptedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r1, r0)     // Catch: java.lang.Throwable -> L64
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Throwable -> L64
        L4e:
            java.lang.String r0 = com.bytedance.monitor.collector.LockMonitorManager.lastJavaStack     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L61
            java.lang.String r2 = com.bytedance.monitor.collector.LockMonitorManager.lastJavaStack     // Catch: java.lang.Throwable -> L64
        L54:
            java.util.concurrent.BlockingQueue<java.lang.String> r1 = com.bytedance.monitor.collector.LockMonitorManager.sStackBlockingQueue     // Catch: java.lang.Throwable -> L64
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L64
            if (r0 != 0) goto L5f
            r1.clear()     // Catch: java.lang.Throwable -> L64
        L5f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L64
            goto L67
        L61:
            com.bytedance.monitor.collector.LockMonitorManager.lastJavaStack = r2     // Catch: java.lang.Throwable -> L64
            goto L54
        L64:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L64
            throw r0
        L67:
            if (r2 == 0) goto L8b
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L8c
            java.lang.String r0 = "at "
            int r0 = r2.indexOf(r0)
            int r1 = r0 + 3
            r0 = 40
            int r0 = r2.indexOf(r0)
            if (r1 >= r0) goto L8c
            java.lang.String r0 = r2.substring(r1, r0)
        L83:
            boolean r0 = r12.contains(r0)
            if (r0 == 0) goto L8b
            r7.LJFF = r2
        L8b:
            return r7
        L8c:
            java.lang.String r0 = "unknownMethodName"
            goto L83
        L8f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1282690jNI.LIZ(java.lang.String):X.0jNI");
    }

    public C1282690jNI(long j, long j2, String str) {
        String strSubstring;
        String strSubstring2;
        this.LIZLLL = "unknown";
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        String strSubstring3 = str.substring(str.indexOf("monitor contention with owner"));
        this.LJII = strSubstring3.substring(30, strSubstring3.indexOf("(") - 1);
        int iIndexOf = strSubstring3.indexOf(" at ");
        if (iIndexOf != -1 && (strSubstring = strSubstring3.substring(iIndexOf + 5, strSubstring3.indexOf("waiters=", iIndexOf))) != null && (strSubstring2 = strSubstring.substring(strSubstring.indexOf(" "))) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring2.substring(1, strSubstring2.indexOf("(")));
            sb.append(strSubstring2.substring(strSubstring2.indexOf(")") + 1, strSubstring2.lastIndexOf(")") + 1));
            this.LJI = StringBuilderCache.release(sb);
        }
        String strSubstring4 = strSubstring3.substring(strSubstring3.indexOf("blocking from") + 14);
        String strSubstring5 = strSubstring4.substring(strSubstring4.indexOf(" ") + 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strSubstring5.substring(0, strSubstring5.indexOf("(")));
        sb2.append(strSubstring5.substring(strSubstring5.indexOf(")") + 1, strSubstring5.lastIndexOf(")") + 1));
        this.LJ = StringBuilderCache.release(sb2);
        InterfaceC1282620jNB interfaceC1282620jNB = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
        if (interfaceC1282620jNB != null) {
            String strLIZJ = interfaceC1282620jNB.LIZJ();
            if (!TextUtils.isEmpty(strLIZJ)) {
                this.LIZLLL = strLIZJ;
            }
        }
    }
}
