package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.animated.base.AnimatedDrawableFrameInfo;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.animated.base.AnimatedImageFrame;
import com.facebook.imagepipeline.animated.factory.AnimatedFactoryProvider;
import com.facebook.imagepipeline.core.ImagePipelineFactory;

/* renamed from: X.0zAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889860zAb implements InterfaceC1890100zAz {
    public final C1890190zB8 LIZ;
    public final C1889790zAU LIZIZ;
    public final AnimatedImage LIZJ;
    public final Rect LIZLLL;
    public final int[] LJ;
    public final AnimatedDrawableFrameInfo[] LJFF;
    public final Rect LJI = new Rect();
    public final Rect LJII = new Rect();
    public int LJIIIIZZ = 2;
    public Bitmap LJIIIZ;

    @Override // X.InterfaceC1890100zAz
    public C1889790zAU getAnimatedImageResult() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1890100zAz
    public int getFrameCount() {
        return this.LIZJ.getFrameCount();
    }

    @Override // X.InterfaceC1890100zAz
    public int getHeight() {
        return this.LIZJ.getHeight();
    }

    @Override // X.InterfaceC1890100zAz
    public int getLoopCount() {
        return this.LIZJ.getLoopCount();
    }

    @Override // X.InterfaceC1890100zAz
    public int getRenderedHeight() {
        return this.LIZLLL.height();
    }

    @Override // X.InterfaceC1890100zAz
    public int getRenderedWidth() {
        return this.LIZLLL.width();
    }

    @Override // X.InterfaceC1890100zAz
    public int getWidth() {
        return this.LIZJ.getWidth();
    }

    public final synchronized void LIZ() {
        Bitmap bitmap = this.LJIIIZ;
        if (bitmap != null) {
            bitmap.recycle();
            this.LJIIIZ = null;
        }
    }

    @Override // X.InterfaceC1890100zAz
    public boolean isAnimatedHeifIndividualCacheEnabled() {
        boolean zIsUseIndividualCacheForHeif = this.LIZIZ.isUseIndividualCacheForHeif();
        if (!ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheEnabled()) {
            if (zIsUseIndividualCacheForHeif && ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheForImageRequestEnabled()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void setDecodeType(int i) {
        this.LJIIIIZZ = i;
    }

    @Override // X.InterfaceC1890100zAz
    public int getDurationMsForFrame(int i) {
        return this.LJ[i];
    }

    @Override // X.InterfaceC1890100zAz
    public AnimatedDrawableFrameInfo getFrameInfo(int i) {
        return this.LJFF[i];
    }

    @Override // X.InterfaceC1890100zAz
    public InterfaceC1890100zAz forNewBounds(Rect rect) {
        if (LIZIZ(this.LIZJ, rect).equals(this.LIZLLL)) {
            return this;
        }
        return new C1889860zAb(this.LIZ, this.LIZIZ, rect);
    }

    @Override // X.InterfaceC1890100zAz
    public void renderFrame(int i, Canvas canvas) {
        AnimatedImageFrame frame = this.LIZJ.getFrame(i);
        try {
            if (this.LIZJ.doesRenderSupportScaling()) {
                LJFF(canvas, frame);
            } else {
                LJ(canvas, frame);
            }
        } finally {
            frame.dispose();
        }
    }

    public static Rect LIZIZ(AnimatedImage animatedImage, Rect rect) {
        if (rect == null) {
            return new Rect(0, 0, animatedImage.getWidth(), animatedImage.getHeight());
        }
        return new Rect(0, 0, Math.min(rect.width(), animatedImage.getWidth()), Math.min(rect.height(), animatedImage.getHeight()));
    }

    public final synchronized void LIZLLL(int i, int i2) {
        Bitmap bitmap = this.LJIIIZ;
        if (bitmap != null && (bitmap.getWidth() < i || this.LJIIIZ.getHeight() < i2)) {
            LIZ();
        }
        if (this.LJIIIZ == null) {
            AnimatedFactoryProvider.getAnimatedTempBitmapFactory();
            this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
    }

    public final void LJ(Canvas canvas, AnimatedImageFrame animatedImageFrame) {
        int width = animatedImageFrame.getWidth();
        int height = animatedImageFrame.getHeight();
        int xOffset = animatedImageFrame.getXOffset();
        int yOffset = animatedImageFrame.getYOffset();
        synchronized (this) {
            LIZLLL(width, height);
            synchronized (this.LJIIIZ) {
                this.LJIIIZ.eraseColor(0);
                try {
                    animatedImageFrame.renderFrame(width, height, this.LJIIIZ);
                    this.LJI.set(0, 0, width, height);
                    this.LJII.set(0, 0, width, height);
                    canvas.save();
                    canvas.translate(xOffset, yOffset);
                    canvas.drawBitmap(this.LJIIIZ, this.LJI, this.LJII, (Paint) null);
                    canvas.restore();
                } catch (IllegalStateException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(e.getMessage());
                    sb.append(LIZJ(this.LJIIIZ, width, height, null, this.LJIIIIZZ));
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final void LJFF(Canvas canvas, AnimatedImageFrame animatedImageFrame) {
        double dWidth = this.LIZLLL.width() / this.LIZJ.getWidth();
        double dHeight = this.LIZLLL.height() / this.LIZJ.getHeight();
        int iRound = (int) Math.round(animatedImageFrame.getWidth() * dWidth);
        int iRound2 = (int) Math.round(animatedImageFrame.getHeight() * dHeight);
        int xOffset = (int) (animatedImageFrame.getXOffset() * dWidth);
        int yOffset = (int) (animatedImageFrame.getYOffset() * dHeight);
        synchronized (this) {
            int iWidth = this.LIZLLL.width();
            int iHeight = this.LIZLLL.height();
            LIZLLL(iWidth, iHeight);
            synchronized (this.LJIIIZ) {
                this.LJIIIZ.eraseColor(0);
                try {
                    animatedImageFrame.renderFrame(iRound, iRound2, this.LJIIIZ);
                    this.LJI.set(0, 0, iWidth, iHeight);
                    this.LJII.set(xOffset, yOffset, iWidth + xOffset, iHeight + yOffset);
                    canvas.drawBitmap(this.LJIIIZ, this.LJI, this.LJII, (Paint) null);
                } catch (IllegalStateException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(e.getMessage());
                    sb.append(LIZJ(this.LJIIIZ, iRound, iRound2, this.LIZLLL, this.LJIIIIZZ));
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public C1889860zAb(C1890190zB8 c1890190zB8, C1889790zAU c1889790zAU, Rect rect) {
        this.LIZ = c1890190zB8;
        this.LIZIZ = c1889790zAU;
        AnimatedImage image = c1889790zAU.getImage();
        this.LIZJ = image;
        int[] frameDurations = image.getFrameDurations();
        this.LJ = frameDurations;
        c1890190zB8.fixFrameDurations(frameDurations);
        c1890190zB8.getTotalDurationFromFrameDurations(frameDurations);
        c1890190zB8.getFrameTimeStampsFromDurations(frameDurations);
        this.LIZLLL = LIZIZ(image, rect);
        this.LJFF = new AnimatedDrawableFrameInfo[image.getFrameCount()];
        for (int i = 0; i < this.LIZJ.getFrameCount(); i++) {
            this.LJFF[i] = this.LIZJ.getFrameInfo(i);
        }
    }

    public static String LIZJ(Bitmap bitmap, int i, int i2, Rect rect, int i3) {
        StringBuilder sb = new StringBuilder(", mTempBitmap:");
        sb.append(bitmap.getWidth());
        sb.append("x");
        sb.append(bitmap.getHeight());
        sb.append(", frame:");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        if (rect != null) {
            sb.append(", renderedBounds:");
            sb.append(rect.width());
            sb.append("x");
            sb.append(rect.height());
        }
        sb.append(", decodeType:");
        sb.append(i3);
        return sb.toString();
    }
}
