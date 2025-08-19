package X;

import android.graphics.Bitmap;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.imagepipeline.nativecode.NativeRoundingFilter;
import com.facebook.imagepipeline.request.BasePostprocessor;

/* renamed from: X.0wE0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776650wE0 extends BasePostprocessor {
    public SimpleCacheKey LIZ;
    public final boolean LIZIZ;

    public C1776650wE0() {
        this(true);
    }

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public CacheKey getPostprocessorCacheKey() {
        if (this.LIZ == null) {
            if (this.LIZIZ) {
                this.LIZ = new SimpleCacheKey("RoundAsCirclePostprocessor#AntiAliased");
            } else {
                this.LIZ = new SimpleCacheKey("RoundAsCirclePostprocessor");
            }
        }
        return this.LIZ;
    }

    @Override // com.facebook.imagepipeline.request.BasePostprocessor
    public void process(Bitmap bitmap) {
        NativeRoundingFilter.toCircle(bitmap, this.LIZIZ);
    }

    public C1776650wE0(boolean z) {
        this.LIZIZ = z;
    }
}
