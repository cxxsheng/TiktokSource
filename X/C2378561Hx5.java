package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1Hx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378561Hx5 {
    public long LIZ;
    public long LIZIZ;
    public final ReentrantLock LIZJ = new ReentrantLock();
    public final HashMap<String, C2378631HxC> LIZLLL = new HashMap<>();

    public final void LIZIZ(String str) {
        C2378631HxC c2378631HxC = this.LIZLLL.get(str);
        if (c2378631HxC == null) {
            return;
        }
        if (c2378631HxC.LIZ > this.LIZIZ && !c2378631HxC.LJ) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trigger preload ");
                sb.append(str);
                sb.append(" playable buffer is: ");
                sb.append(c2378631HxC.LIZ);
                TTVideoEngineLog.d("PreloadUtil", StringBuilderCache.release(sb));
            }
            int i = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            long j = c2378631HxC.LIZ;
            C2378571Hx6 c2378571Hx6 = dataLoaderHelper.LIZ;
            if (c2378571Hx6 != null) {
                c2378571Hx6.onNotify(9, 0L, j, "");
            }
            c2378631HxC.LJ = true;
        }
        if (!c2378631HxC.LIZLLL) {
            long j2 = c2378631HxC.LIZJ;
            if (j2 <= 0 || c2378631HxC.LIZ + c2378631HxC.LIZIZ + 1000 < j2) {
                if (c2378631HxC.LIZ < this.LIZ) {
                    int i2 = DataLoaderHelper.LJJLIL;
                    DataLoaderHelper dataLoaderHelper2 = C0IQ1.LIZ;
                    long jLIZIZ = dataLoaderHelper2.LJ.LIZIZ() + dataLoaderHelper2.LJFF.LIZIZ() + dataLoaderHelper2.LIZLLL.LIZIZ();
                    if (c2378631HxC.LJ && jLIZIZ > 0) {
                        LIZ("low_buffer", str);
                        c2378631HxC.LJ = false;
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (!c2378631HxC.LJ) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cached video trigger preload ");
                sb2.append(str);
                sb2.append(" playable buffer is: ");
                sb2.append(c2378631HxC.LIZ);
                TTVideoEngineLog.d("PreloadUtil", StringBuilderCache.release(sb2));
            }
            int i3 = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper3 = C0IQ1.LIZ;
            long j3 = c2378631HxC.LIZ;
            C2378571Hx6 c2378571Hx62 = dataLoaderHelper3.LIZ;
            if (c2378571Hx62 != null) {
                c2378571Hx62.onNotify(9, 0L, j3, "");
            }
            c2378631HxC.LJ = true;
        }
    }

    public static void LIZ(String str, String str2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel preload because:");
            sb.append(str);
            sb.append(" traceId:");
            sb.append(str2);
            TTVideoEngineLog.d("PreloadUtil", StringBuilderCache.release(sb));
        }
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIIJ();
        C2378571Hx6 c2378571Hx6 = dataLoaderHelper.LIZ;
        if (c2378571Hx6 != null) {
            c2378571Hx6.onNotify(8, 0L, 0L, str);
        }
    }
}
