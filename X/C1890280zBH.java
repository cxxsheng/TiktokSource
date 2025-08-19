package X;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.animated.base.AnimatedDrawableFrameInfo;
import com.facebook.imagepipeline.animated.base.AnimatedImageFrame;

/* renamed from: X.0zBH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890280zBH implements AnimatedImageFrame {
    public final C1890300zBJ LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final AnimatedDrawableFrameInfo.DisposalMethod LJFF;

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImageFrame
    public final void dispose() {
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImageFrame
    public final int getXOffset() {
        return 0;
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImageFrame
    public final int getYOffset() {
        return 0;
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImageFrame
    public final int getDurationMs() {
        return this.LIZJ;
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImageFrame
    public final int getHeight() {
        return this.LJ;
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImageFrame
    public final int getWidth() {
        return this.LIZLLL;
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImageFrame
    public final void renderFrame(int i, int i2, Bitmap bitmap) {
        C1890300zBJ c1890300zBJ = this.LIZ;
        int i3 = this.LIZIZ;
        synchronized (c1890300zBJ) {
            c1890300zBJ.LIZ.setTime(i3);
            Bitmap bitmap2 = c1890300zBJ.LIZLLL;
            if (bitmap2 != null && bitmap2.isRecycled()) {
                c1890300zBJ.LIZLLL = null;
            }
            if (c1890300zBJ.LIZLLL != bitmap) {
                c1890300zBJ.LIZLLL = bitmap;
                c1890300zBJ.LIZJ.setBitmap(bitmap);
            }
            c1890300zBJ.LIZIZ.LJ(i, i2);
            c1890300zBJ.LIZJ.save();
            c1890300zBJ.LIZJ.scale(c1890300zBJ.LIZIZ.LIZJ(), c1890300zBJ.LIZIZ.LIZJ());
            c1890300zBJ.LIZ.draw(c1890300zBJ.LIZJ, c1890300zBJ.LIZIZ.LIZIZ(), c1890300zBJ.LIZIZ.LIZLLL());
            c1890300zBJ.LIZJ.restore();
        }
    }

    public C1890280zBH(C1890300zBJ c1890300zBJ, int i, int i2, int i3, int i4, AnimatedDrawableFrameInfo.DisposalMethod disposalMethod) {
        this.LIZ = c1890300zBJ;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = disposalMethod;
    }
}
