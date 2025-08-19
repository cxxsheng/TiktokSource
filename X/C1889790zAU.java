package X;

import android.graphics.Bitmap;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import java.util.List;

/* renamed from: X.0zAU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889790zAU {
    public final AnimatedImage LIZ;
    public final int LIZIZ;
    public CloseableReference<Bitmap> LIZJ;
    public List<CloseableReference<Bitmap>> LIZLLL;
    public String LJ;
    public final boolean LJFF;

    public int getFrameForPreview() {
        return this.LIZIZ;
    }

    public AnimatedImage getImage() {
        return this.LIZ;
    }

    public String getSourceUri() {
        return this.LJ;
    }

    public boolean isUseIndividualCacheForHeif() {
        return this.LJFF;
    }

    public synchronized int getDecodedFrameSize() {
        int size;
        List<CloseableReference<Bitmap>> list = this.LIZLLL;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return size;
    }

    public synchronized CloseableReference<Bitmap> getPreviewBitmap() {
        return CloseableReference.cloneOrNull(this.LIZJ);
    }

    public synchronized void dispose() {
        CloseableReference.closeSafely(this.LIZJ);
        this.LIZJ = null;
        CloseableReference.closeSafely(this.LIZLLL);
        this.LIZLLL = null;
    }

    public static C1889790zAU forAnimatedImage(AnimatedImage animatedImage) {
        return new C1889790zAU(animatedImage);
    }

    public static C1889800zAV newBuilder(AnimatedImage animatedImage) {
        return new C1889800zAV(animatedImage);
    }

    public C1889790zAU(AnimatedImage animatedImage) {
        Preconditions.checkNotNull(animatedImage);
        this.LIZ = animatedImage;
        this.LIZIZ = 0;
    }

    public synchronized CloseableReference<Bitmap> getDecodedFrame(int i) {
        List<CloseableReference<Bitmap>> list = this.LIZLLL;
        if (list != null) {
            return CloseableReference.cloneOrNull(list.get(i));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean hasDecodedFrame(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.List<com.facebook.common.references.CloseableReference<android.graphics.Bitmap>> r0 = r1.LIZLLL     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1889790zAU.hasDecodedFrame(int):boolean");
    }

    public void setSourceUri(String str) {
        if (this.LIZ.getImageFormat() == DefaultImageFormats.WEBP_ANIMATED || this.LIZ.getImageFormat() == DefaultImageFormats.GIF) {
            this.LJ = str;
        }
    }

    public C1889790zAU(C1889800zAV c1889800zAV) {
        AnimatedImage image = c1889800zAV.getImage();
        Preconditions.checkNotNull(image);
        this.LIZ = image;
        this.LIZIZ = c1889800zAV.getFrameForPreview();
        this.LIZJ = c1889800zAV.getPreviewBitmap();
        this.LIZLLL = c1889800zAV.getDecodedFrames();
        this.LJFF = c1889800zAV.isAnimHeifIndividualCacheForCurrentRequestEnabled();
    }
}
