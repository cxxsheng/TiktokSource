package Y;

import X.C1289060jXZ;
import X.C1292150jcY;
import X.C1294410jgC;
import X.C1294520jgN;
import X.C1294530jgO;
import X.InterfaceC1290060jZB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.cache.disk.DiskCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class AOSubscribeS89S1100000_27 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v11, types: [char[]] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [char[]] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.InputStreamReader, java.io.Reader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$0(Y.AOSubscribeS89S1100000_27 r7, io.reactivex.ObservableEmitter r8) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "emitter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l1
            X.0zJH r0 = (X.C1895240zJH) r0
            java.lang.String r2 = r7.s0
            r0.getClass()
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "reaconjfi"
            java.lang.String r4 = "c.b.a.l.liv1.ani1.dat.int31"
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            boolean r0 = r0.exists()
            r1 = 0
            if (r0 == 0) goto L75
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.io.IOException -> L47 java.lang.Throwable -> L73
            r3.<init>(r2)     // Catch: java.io.IOException -> L47 java.lang.Throwable -> L73
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            java.lang.String r0 = "UTF-8"
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            int r0 = r3.available()     // Catch: java.io.IOException -> L40 java.lang.Throwable -> L5f
            char[] r1 = new char[r0]     // Catch: java.io.IOException -> L40 java.lang.Throwable -> L5f
            r2.read(r1)     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L5f
            r2.close()     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L5f
            r3.close()     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L5f
            goto L58
        L3e:
            r0 = move-exception
            goto L4a
        L40:
            r0 = move-exception
            goto L4a
        L42:
            r1 = move-exception
            goto L67
        L44:
            r0 = move-exception
            r2 = r1
            goto L4a
        L47:
            r0 = move-exception
            r2 = r1
            r3 = r1
        L4a:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L5f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L5f
            if (r2 == 0) goto L55
            r2.close()     // Catch: java.io.IOException -> L78
        L55:
            if (r3 == 0) goto L7f
            goto L5b
        L58:
            r2.close()     // Catch: java.io.IOException -> L78
        L5b:
            r3.close()     // Catch: java.io.IOException -> L78
            goto L7f
        L5f:
            r1 = move-exception
            if (r2 == 0) goto L65
            r2.close()     // Catch: java.io.IOException -> L6b
        L65:
            if (r3 == 0) goto L74
        L67:
            r3.close()     // Catch: java.io.IOException -> L6b
            throw r1
        L6b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L73:
            r1 = move-exception
        L74:
            throw r1
        L75:
            java.lang.String r0 = ""
            goto L86
        L78:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L7f:
            if (r1 == 0) goto L75
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
        L86:
            r8.onNext(r0)
            r8.onComplete()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS89S1100000_27.subscribe$0(Y.AOSubscribeS89S1100000_27, io.reactivex.ObservableEmitter):void");
    }

    public static final void subscribe$1(AOSubscribeS89S1100000_27 aOSubscribeS89S1100000_27, ObservableEmitter it) throws Throwable {
        C1294530jgO c1294530jgOLIZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        DiskCache diskCache = C1292150jcY.LIZIZ;
        Boolean boolValueOf = null;
        OutputStreamWriter outputStreamWriter = null;
        if (diskCache != null) {
            String key = aOSubscribeS89S1100000_27.s0;
            Object obj = aOSubscribeS89S1100000_27.l1;
            Intrinsics.checkNotNullParameter(key, "key");
            boolean z = false;
            try {
                C1294520jgN c1294520jgN = (C1294520jgN) diskCache.LIZIZ.getValue();
                if (c1294520jgN != null && (c1294530jgOLIZJ = c1294520jgN.LIZJ(key)) != null) {
                    OutputStream saveStream = c1294530jgOLIZJ.LIZIZ(0);
                    InterfaceC1290060jZB interfaceC1290060jZB = (InterfaceC1290060jZB) diskCache.LIZJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(saveStream, "saveStream");
                    if (interfaceC1290060jZB.LIZIZ(saveStream, obj)) {
                        int i = diskCache.LIZLLL;
                        String strValueOf = String.valueOf(System.currentTimeMillis());
                        try {
                            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(c1294530jgOLIZJ.LIZIZ(i), C1294410jgC.LIZIZ);
                            try {
                                outputStreamWriter2.write(strValueOf);
                                C1294410jgC.LIZ(outputStreamWriter2);
                                if (c1294530jgOLIZJ.LIZJ) {
                                    c1294530jgOLIZJ.LIZLLL.LIZ(c1294530jgOLIZJ, false);
                                    c1294530jgOLIZJ.LIZLLL.LJIILJJIL(c1294530jgOLIZJ.LIZ.LIZ);
                                } else {
                                    c1294530jgOLIZJ.LIZLLL.LIZ(c1294530jgOLIZJ, true);
                                }
                                z = true;
                            } catch (Throwable th) {
                                th = th;
                                outputStreamWriter = outputStreamWriter2;
                                C1294410jgC.LIZ(outputStreamWriter);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.dis4.DiskCache", "pu", "java/io/IOException", ProfileManager.VERSION);
                int i2 = C1289060jXZ.LIZ;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        if (!it.isDisposed()) {
            if (boolValueOf != null) {
                it.onNext(boolValueOf);
            }
            it.onComplete();
        }
    }

    public AOSubscribeS89S1100000_27(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
