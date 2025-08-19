package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1HkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370611HkG {
    public AVMDLDataLoader.MDLDownloader.MDLDownloadTask LIZ;
    public Runnable LIZIZ;
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public C2370691HkO LIZLLL;

    public final void LIZ() {
        TTVideoEngineLog.d("Image.Loader", "MDLDownloader cancel");
        Runnable runnable = this.LIZIZ;
        if (runnable != null) {
            runnable.run();
            this.LIZIZ = null;
        }
        if (!this.LIZJ.compareAndSet(false, true)) {
            TTVideoEngineLog.d("Image.Loader", "MDLDownloader already stopped, skip cancel");
            return;
        }
        C2370691HkO c2370691HkO = this.LIZLLL;
        if (c2370691HkO != null) {
            c2370691HkO.LIZ(-2, -999, "User cancelled");
        }
        if (this.LIZ != null) {
            C2370591HkE.LIZLLL.schedule(new Runnable() { // from class: X.1HkI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.stop(0);
                }
            }, 50L, TimeUnit.MILLISECONDS);
        }
    }
}
