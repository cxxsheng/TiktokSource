package X;

import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0zEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1892450zEm extends BaseDataSubscriber<Void> {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ C1892360zEd LIZIZ;
    public final /* synthetic */ ImageDownloadListener LIZJ;
    public final /* synthetic */ C1892340zEb LIZLLL;

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onNewResultImpl(DataSource<Void> dataSource) {
    }

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<Void> dataSource) {
        final Throwable failureCause = dataSource.getFailureCause();
        if (this.LIZ) {
            C1892340zEb c1892340zEb = this.LIZLLL;
            C1892360zEd c1892360zEd = this.LIZIZ;
            c1892340zEb.getClass();
            C1892340zEb.LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZJ.onFailed(failureCause);
                }
            });
            return;
        }
        this.LIZJ.onFailed(failureCause);
    }

    public C1892450zEm(C1892340zEb c1892340zEb, boolean z, C1892360zEd c1892360zEd, ImageDownloadListener imageDownloadListener) {
        this.LIZLLL = c1892340zEb;
        this.LIZ = z;
        this.LIZIZ = c1892360zEd;
        this.LIZJ = imageDownloadListener;
    }
}
