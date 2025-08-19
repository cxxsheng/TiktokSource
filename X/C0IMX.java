package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;

/* renamed from: X.0IMX, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IMX implements Runnable {
    public CallbackRunnable _d_p;
    public final WeakReference<TTVideoEngine> a;
    public final long b;

    @Override // java.lang.Runnable
    public final void run() {
        C0IMZ c0imz;
        TTVideoEngine tTVideoEngine = this.a.get();
        if (tTVideoEngine != null && (c0imz = C0IMZ.LIZLLL) != null) {
            long j = this.b;
            synchronized (c0imz) {
                if (!c0imz.LIZ.containsKey(Long.valueOf(j))) {
                    c0imz.LIZ.put(Long.valueOf(j), new WeakReference<>(tTVideoEngine));
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("new engine: ");
                        sb.append(j);
                        TTVideoEngineLog.d("VideoInfoCollecor", StringBuilderCache.release(sb));
                    }
                }
            }
        }
    }

    public C0IMX(long j, TTVideoEngine tTVideoEngine) {
        this.a = new WeakReference<>(tTVideoEngine);
        this.b = j;
    }
}
