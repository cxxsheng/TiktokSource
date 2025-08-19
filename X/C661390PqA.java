package X;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;

/* renamed from: X.0PqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661390PqA extends BaseBitmapDataSubscriber {
    public final /* synthetic */ C661820Pqr LIZ;

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
    }

    public C661390PqA(C661820Pqr c661820Pqr) {
        this.LIZ = c661820Pqr;
    }

    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
    public final void onNewResultImpl(Bitmap bitmap) {
        Bitmap bitmapCopy;
        if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
            this.LIZ.LIZLLL(bitmapCopy);
        }
    }
}
