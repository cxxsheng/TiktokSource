package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import java.util.Map;

/* renamed from: X.1Fgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2317441Fgh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String[] a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ C2317391Fgc e;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.e.LIZJ == null) {
            KryptonLLog.e("EffectDownloaderHelper", "download model support must not be null");
        } else {
            KryptonLLog.e("EffectDownloaderHelper", "fetchResourcesByRequirementsAndModelNames start");
            this.e.LIZJ.fetchResourcesByRequirementsAndModelNames(this.a, this.b, new IFetchResourceListener() { // from class: X.1Fgi
                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onFailure(Exception exc) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to download resource with error: ");
                    sb.append(exc);
                    KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb));
                    RunnableC2317441Fgh runnableC2317441Fgh = this.LIZ;
                    runnableC2317441Fgh.e.LIZ.LIZIZ(-1, runnableC2317441Fgh.d, exc.getMessage(), false);
                }

                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onSuccess(long j) {
                    KryptonLLog.w("EffectDownloaderHelper", "success download resource");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download model cost = ");
                    sb.append(jCurrentTimeMillis - this.LIZ.c);
                    KryptonLLog.w("EffectDownloaderHelper", StringBuilderCache.release(sb));
                    RunnableC2317441Fgh runnableC2317441Fgh = this.LIZ;
                    runnableC2317441Fgh.e.LIZ.LIZIZ(0, runnableC2317441Fgh.d, "", true);
                }
            });
        }
    }

    public RunnableC2317441Fgh(C2317391Fgc c2317391Fgc, String[] strArr, Map map, long j, long j2) {
        this.e = c2317391Fgc;
        this.a = strArr;
        this.b = map;
        this.c = j;
        this.d = j2;
    }
}
