package X;

import android.graphics.drawable.Drawable;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0z2M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884750z2M {
    public static final C1884750z2M LIZ = new C1884750z2M();

    @JvmStatic
    public static final CloseableImage LIZLLL(CloseableReference closeableReference) {
        SlcDebug.LIZ(CloseableReference.isValid(closeableReference), null, null);
        if (closeableReference == null) {
            return null;
        }
        return (CloseableImage) closeableReference.get();
    }

    @JvmStatic
    public static final void LJ(Runnable runnable) {
        if (ThreadMethodProxy.currentThread().getName().equals("slice-image-request-thread")) {
            runnable.run();
        } else {
            SliceRender.INSTANCE.getImageRequestExecutor$slice_render_release().execute(runnable);
        }
    }

    public static ScalingUtils.ScaleType LIZIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1274273297) {
                if (iHashCode == 1671566394 && str.equals("center_crop")) {
                    return ScalingUtils.ScaleType.CENTER_CROP;
                }
            } else if (str.equals("fit_xy")) {
                return ScalingUtils.ScaleType.FIT_XY;
            }
        }
        return ScalingUtils.ScaleType.FIT_CENTER;
    }

    @JvmStatic
    public static final CloseableReference<CloseableImage> LIZJ(MemoryCache<CacheKey, CloseableImage> memoryCache, CacheKey cacheKey) {
        if (memoryCache == null) {
            return null;
        }
        CloseableReference<CloseableImage> closeableReference = memoryCache.get(cacheKey);
        if (closeableReference != null && !closeableReference.get().getQualityInfo().isOfFullQuality()) {
            closeableReference.close();
            return null;
        }
        return closeableReference;
    }

    @JvmStatic
    public static final Drawable LIZ(CloseableReference<CloseableImage> closeableReference, DrawableFactory drawableFactory, Drawable drawable) {
        Preconditions.checkState(CloseableReference.isValid(closeableReference));
        CloseableImage closeableImage = closeableReference.get();
        Drawable drawableCreateDrawable = drawableFactory.createDrawable(closeableImage, drawable);
        if (drawableCreateDrawable == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unrecognized image class: ");
            sb.append(closeableImage);
            SlcDebug.assertNotPossible(new UnsupportedOperationException(StringBuilderCache.release(sb)), null);
            return null;
        }
        return drawableCreateDrawable;
    }
}
