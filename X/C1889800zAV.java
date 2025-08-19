package X;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import java.util.List;

/* renamed from: X.0zAV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889800zAV {
    public final AnimatedImage LIZ;
    public CloseableReference<Bitmap> LIZIZ;
    public List<CloseableReference<Bitmap>> LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public int getFrameForPreview() {
        return this.LIZLLL;
    }

    public AnimatedImage getImage() {
        return this.LIZ;
    }

    public boolean isAnimHeifIndividualCacheForCurrentRequestEnabled() {
        return this.LJ;
    }

    public List<CloseableReference<Bitmap>> getDecodedFrames() {
        return CloseableReference.cloneOrNull(this.LIZJ);
    }

    public CloseableReference<Bitmap> getPreviewBitmap() {
        return CloseableReference.cloneOrNull(this.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1889790zAU build() {
        try {
            return new C1889790zAU(this);
        } finally {
            CloseableReference.closeSafely(this.LIZIZ);
            this.LIZIZ = null;
            CloseableReference.closeSafely(this.LIZJ);
            this.LIZJ = null;
        }
    }

    public C1889800zAV setAnimHeifIndividualCacheForCurrentRequestEnabled(boolean z) {
        this.LJ = z;
        return this;
    }

    public C1889800zAV setFrameForPreview(int i) {
        this.LIZLLL = i;
        return this;
    }

    public C1889800zAV(AnimatedImage animatedImage) {
        this.LIZ = animatedImage;
    }

    public C1889800zAV setDecodedFrames(List<CloseableReference<Bitmap>> list) {
        this.LIZJ = CloseableReference.cloneOrNull(list);
        return this;
    }

    public C1889800zAV setPreviewBitmap(CloseableReference<Bitmap> closeableReference) {
        this.LIZIZ = CloseableReference.cloneOrNull(closeableReference);
        return this;
    }
}
