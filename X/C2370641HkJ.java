package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1HkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370641HkJ extends AVMDLDataLoader.MDLDownloader.MDLTaskCallback {
    public int LIZ;
    public final /* synthetic */ C2370691HkO LIZIZ;
    public final /* synthetic */ AVMDLDataLoader.MDLDownloader.MDLDownloadTask LIZJ;
    public final /* synthetic */ C2370611HkG LIZLLL;

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLTaskCallback
    public final int onData(int i, long j, long j2, byte[] bArr) {
        return 0;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLTaskCallback
    public final int onInfos(final int i, final String str, final String str2) {
        C2370591HkE.LIZLLL.execute(new Runnable(i, str, str2) { // from class: X.0zDP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        return 0;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLTaskCallback
    public final int onError(int i, int i2, String str) {
        this.LIZ = i2;
        if (this.LIZLLL.LIZJ.compareAndSet(false, true)) {
            C2370691HkO c2370691HkO = this.LIZIZ;
            if (c2370691HkO != null) {
                c2370691HkO.LIZ(i, i2, str);
            }
            C2370591HkE.LIZLLL.schedule(new Runnable() { // from class: X.1HkN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.stop(0);
                }
            }, 50L, TimeUnit.MILLISECONDS);
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2370641HkJ(AVMDLDataLoader.MDLDownloader mDLDownloader, C2370691HkO c2370691HkO, AVMDLDataLoader.MDLDownloader.MDLDownloadTask mDLDownloadTask, C2370611HkG c2370611HkG) {
        super();
        this.LIZIZ = c2370691HkO;
        this.LIZJ = mDLDownloadTask;
        this.LIZLLL = c2370611HkG;
        this.LIZ = 0;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLTaskCallback
    public final int onResponse(int i, int i2, long j, String str) {
        C2370591HkE.LIZLLL.execute(new RunnableC1891370zD2(this, str, i, i2, j));
        return 0;
    }
}
