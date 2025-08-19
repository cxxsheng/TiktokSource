package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0IMY, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IMY implements Runnable {
    public CallbackRunnable _d_p;
    public final long a;

    @Override // java.lang.Runnable
    public final void run() {
        C0IMZ c0imz = C0IMZ.LIZLLL;
        if (c0imz != null) {
            long j = this.a;
            synchronized (c0imz) {
                try {
                    if (c0imz.LIZ.containsKey(Long.valueOf(j))) {
                        TTVideoEngine tTVideoEngine = c0imz.LIZ.get(Long.valueOf(j)).get();
                        if (tTVideoEngine != null) {
                            long longOption = tTVideoEngine.getLongOption(81);
                            if (longOption > 0) {
                                c0imz.LIZIZ += longOption;
                            }
                            c0imz.LIZ.remove(Long.valueOf(j));
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("delete engine: ");
                                sb.append(j);
                                sb.append(", waste data: ");
                                sb.append(longOption);
                                TTVideoEngineLog.d("VideoInfoCollecor", StringBuilderCache.release(sb));
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.vid69", "unr2eng", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public C0IMY(long j) {
        this.a = j;
    }
}
