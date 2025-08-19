package X;

import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0zEL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892180zEL extends BaseBitmapDataSubscriber {
    public final /* synthetic */ DataSource LIZ;
    public final /* synthetic */ C1892360zEd LIZIZ;
    public final /* synthetic */ ImageLoadListener LIZJ;
    public final /* synthetic */ C1892340zEb LIZLLL;

    @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
    public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
        if (dataSource == null) {
            return;
        }
        dataSource.close();
        C1892340zEb c1892340zEb = this.LIZLLL;
        C1892360zEd c1892360zEd = this.LIZIZ;
        c1892340zEb.getClass();
        C1892340zEb.LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zES
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ.onCanceled();
            }
        });
    }

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
        if (dataSource == null) {
            return;
        }
        final Throwable failureCause = dataSource.getFailureCause();
        C1892340zEb c1892340zEb = this.LIZLLL;
        C1892360zEd c1892360zEd = this.LIZIZ;
        c1892340zEb.getClass();
        C1892340zEb.LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZJ.onFailed(failureCause);
            }
        });
    }

    @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
    public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
        if (dataSource == null) {
            return;
        }
        final float progress = dataSource.getProgress();
        C1892340zEb c1892340zEb = this.LIZLLL;
        C1892360zEd c1892360zEd = this.LIZIZ;
        c1892340zEb.getClass();
        C1892340zEb.LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zER
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZJ.onProgress(progress);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b A[Catch: OutOfMemoryError -> 0x00a2, TryCatch #0 {OutOfMemoryError -> 0x00a2, blocks: (B:16:0x0051, B:18:0x0057, B:20:0x005b, B:25:0x0080, B:27:0x0084, B:28:0x0089, B:21:0x006f, B:24:0x007b), top: B:50:0x0051 }] */
    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNewResultImpl(final android.graphics.Bitmap r8) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1892180zEL.onNewResultImpl(android.graphics.Bitmap):void");
    }

    public C1892180zEL(C1892340zEb c1892340zEb, DataSource dataSource, C1892360zEd c1892360zEd, ImageLoadListener imageLoadListener) {
        this.LIZLLL = c1892340zEb;
        this.LIZ = dataSource;
        this.LIZIZ = c1892360zEd;
        this.LIZJ = imageLoadListener;
    }
}
