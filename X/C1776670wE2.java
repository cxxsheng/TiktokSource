package X;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wE2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776670wE2 extends BasePostprocessor {
    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
        int i;
        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
        int width = sourceBitmap.getWidth();
        int height = sourceBitmap.getHeight();
        float f = height / width;
        int i2 = 120;
        if (width < height) {
            i = (int) (120 * f);
        } else {
            i2 = (int) (120 / f);
            i = 120;
        }
        CloseableReference<Bitmap> closeableReferenceCreateScaledBitmap = bitmapFactory.createScaledBitmap(sourceBitmap, i2, i, true);
        CloseableReference<Bitmap> closeableReferenceCreateBitmap = bitmapFactory.createBitmap(C2293811Ejg.LIZ(closeableReferenceCreateScaledBitmap.get(), true));
        try {
            return CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
        } finally {
            CloseableReference.closeSafely(closeableReferenceCreateBitmap);
            CloseableReference.closeSafely(closeableReferenceCreateScaledBitmap);
        }
    }
}
