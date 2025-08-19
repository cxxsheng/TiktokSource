package X;

import Y.AContinuationS693S0100000_49;
import android.content.Context;
import android.util.LruCache;
import bolts.Task;
import com.ss.android.cloudcontrol.library.utils.Worker;
import java.util.concurrent.Callable;

/* renamed from: X.1E7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280451E7s {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C2280491E7w LIZ = new LruCache<String, C2285481ERb>() { // from class: X.1E7w
        @Override // android.util.LruCache
        public final int sizeOf(String str, C2285481ERb c2285481ERb) {
            float[] fArr;
            C2285481ERb c2285481ERb2 = c2285481ERb;
            if (c2285481ERb2 != null && (fArr = c2285481ERb2.LJ) != null && fArr.length > 0) {
                float f = 1.0f;
                for (float f2 : fArr) {
                    f += f2;
                }
                return (int) f;
            }
            return 1;
        }
    };

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r2 == null) goto L28;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0038: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:38:? (LINE:33882168), block:B:20:0x0038 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2285481ERb LIZIZ(android.content.Context r7, java.lang.String r8) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "gkfim"
            java.lang.String r3 = "c.s.a.u.aw.ani2.key1"
            r1 = 0
            if (r7 == 0) goto L45
            android.content.res.Resources r0 = r7.getResources()     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L43
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L43
            java.io.InputStream r2 = r0.open(r8)     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L43
            X.1ERb r1 = X.C2285551ERi.LIZ(r2)     // Catch: java.io.IOException -> L1e java.lang.Throwable -> L37
            if (r2 == 0) goto L45
            goto L2d
        L1e:
            r0 = move-exception
            goto L22
        L20:
            r0 = move-exception
            r2 = r1
        L22:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L37
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L37
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r0)     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L45
        L2d:
            r2.close()     // Catch: java.io.IOException -> L31
            goto L36
        L31:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            return r1
        L36:
            return r1
        L37:
            r1 = move-exception
            if (r2 == 0) goto L44
            r2.close()     // Catch: java.io.IOException -> L3e
            throw r1
        L3e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            throw r1
        L43:
            r1 = move-exception
        L44:
            throw r1
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2280451E7s.LIZIZ(android.content.Context, java.lang.String):X.1ERb");
    }

    public final void LIZ(final Context context, final String str, InterfaceC2280441E7r interfaceC2280441E7r, boolean z) {
        if (str == null) {
            return;
        }
        C2285481ERb c2285481ERb = get(str);
        if (c2285481ERb != null) {
            interfaceC2280441E7r.LIZ(c2285481ERb);
        } else if (z) {
            Task.callInBackground(new Callable() { // from class: X.1E7u
                public final /* synthetic */ boolean d = true;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C2280451E7s c2280451E7s = this.a;
                    String str2 = str;
                    Context context2 = context;
                    boolean z2 = this.d;
                    c2280451E7s.getClass();
                    C2285481ERb c2285481ERbLIZIZ = C2280451E7s.LIZIZ(context2, str2);
                    if (c2285481ERbLIZIZ == null) {
                        return null;
                    }
                    if (!z2) {
                        return c2285481ERbLIZIZ;
                    }
                    c2280451E7s.LIZ.put(str2, c2285481ERbLIZIZ);
                    return c2285481ERbLIZIZ;
                }
            }).continueWith(new AContinuationS693S0100000_49(interfaceC2280441E7r, str, 7), Task.UI_THREAD_EXECUTOR);
        } else {
            Worker.postWorker(new RunnableC2280461E7t(this, str, context, interfaceC2280441E7r));
        }
    }
}
