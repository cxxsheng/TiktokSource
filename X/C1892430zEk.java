package X;

import android.net.Uri;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.facebook.cache.common.CacheKey;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;

/* renamed from: X.0zEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1892430zEk extends BaseDataSubscriber<Void> {
    public final /* synthetic */ Uri LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ C1892360zEd LIZJ;
    public final /* synthetic */ ImageDownloadListener LIZLLL;
    public final /* synthetic */ C1892340zEb LJ;

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<Void> dataSource) {
        final Throwable failureCause = dataSource.getFailureCause();
        if (this.LIZIZ) {
            C1892340zEb c1892340zEb = this.LJ;
            C1892360zEd c1892360zEd = this.LIZJ;
            c1892340zEb.getClass();
            C1892340zEb.LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZLLL.onFailed(failureCause);
                }
            });
            return;
        }
        this.LIZLLL.onFailed(failureCause);
    }

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onNewResultImpl(DataSource<Void> dataSource) {
        if (!dataSource.isFinished()) {
            return;
        }
        final File fileLJII = this.LJ.LIZ.LJII(this.LIZ);
        if (this.LIZIZ) {
            C1892340zEb c1892340zEb = this.LJ;
            C1892360zEd c1892360zEd = this.LIZJ;
            c1892340zEb.getClass();
            C1892340zEb.LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    File file = fileLJII;
                    if (file != null) {
                        this.b.LIZLLL.onCompleted(file);
                        return;
                    }
                    CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(this.b.LIZ), this.b.LIZJ.LJJIIJ);
                    C1892370zEe c1892370zEe = C1892580zEz.LIZ;
                    C1892430zEk c1892430zEk = this.b;
                    c1892370zEe.LIZLLL(encodedCacheKey, new C1892470zEo(c1892430zEk.LJ, c1892430zEk.LIZJ, c1892430zEk.LIZLLL));
                }
            });
            return;
        }
        if (fileLJII != null) {
            this.LIZLLL.onCompleted(fileLJII);
            return;
        }
        C1892580zEz.LIZ.LIZLLL(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(this.LIZ), this.LIZJ.LJJIIJ), new C1892470zEo(this.LJ, this.LIZJ, this.LIZLLL));
    }

    public C1892430zEk(C1892340zEb c1892340zEb, Uri uri, boolean z, C1892360zEd c1892360zEd, ImageDownloadListener imageDownloadListener) {
        this.LJ = c1892340zEb;
        this.LIZ = uri;
        this.LIZIZ = z;
        this.LIZJ = c1892360zEd;
        this.LIZLLL = imageDownloadListener;
    }
}
