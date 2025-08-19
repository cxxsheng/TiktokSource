package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;

/* renamed from: X.0wDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776430wDe extends BasePostprocessor {
    public final ITransform LIZ;
    public C1776440wDf LIZIZ;

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public final String getName() {
        return this.LIZ.getKey();
    }

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public final CacheKey getPostprocessorCacheKey() {
        return new SimpleCacheKey(this.LIZ.getKey());
    }

    public C1776430wDe(ITransform iTransform) {
        this.LIZ = iTransform;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wDf] */
    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public final CloseableReference<Bitmap> process(Bitmap bitmap, final PlatformBitmapFactory platformBitmapFactory) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new IBitmapFactory() { // from class: X.0wDf
                @Override // com.bytedance.lighten.core.listener.IBitmapFactory
                public final BitmapSupplier createBitmap(Bitmap bitmap2) {
                    return new C1776450wDg(platformBitmapFactory.createBitmap(bitmap2));
                }

                @Override // com.bytedance.lighten.core.listener.IBitmapFactory
                public final BitmapSupplier LIZ(int i, int i2, Bitmap.Config config) {
                    return new C1776450wDg(platformBitmapFactory.createBitmap(i, i2, config));
                }

                @Override // com.bytedance.lighten.core.listener.IBitmapFactory
                public final BitmapSupplier createBitmap(Bitmap bitmap2, int i, int i2, int i3, int i4) {
                    return new C1776450wDg(platformBitmapFactory.createBitmap(bitmap2, i, i2, i3, i4));
                }
            };
        }
        C1776450wDg c1776450wDg = (C1776450wDg) this.LIZ.transform(bitmap, this.LIZIZ);
        try {
            CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(c1776450wDg.LIZ);
            CloseableReference.closeSafely(c1776450wDg.LIZ);
            return closeableReferenceCloneOrNull;
        } catch (Throwable th) {
            if (c1776450wDg != null) {
                CloseableReference.closeSafely(c1776450wDg.LIZ);
            }
            throw th;
        }
    }
}
