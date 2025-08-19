package X;

import android.graphics.Bitmap;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.Postprocessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776510wDm implements Postprocessor {
    public static final /* synthetic */ int LJ = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final Bitmap.Config LIZJ;
    public final float LIZLLL;

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public final String getName() {
        return "imChangePictureMosaicsProcessor";
    }

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public final CacheKey getPostprocessorCacheKey() {
        return new SimpleCacheKey("imChangePictureMosaicsProcessor");
    }

    public /* synthetic */ C1776510wDm(Bitmap.Config config) {
        this(config, 1.0f);
    }

    public C1776510wDm(Bitmap.Config config, float f) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = 9;
        this.LIZIZ = 9;
        this.LIZJ = config;
        this.LIZLLL = f;
    }

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
        CloseableReference<Bitmap> closeableReferenceCreateBitmap = bitmapFactory.createBitmap(C0OEA.LIZ(sourceBitmap, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL));
        Intrinsics.checkNotNullExpressionValue(closeableReferenceCreateBitmap, "createBitmap(...)");
        return closeableReferenceCreateBitmap;
    }
}
