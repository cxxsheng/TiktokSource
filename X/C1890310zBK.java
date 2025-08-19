package X;

import android.graphics.Bitmap;
import com.facebook.animated.webp.WebPFrame;
import com.facebook.animated.webp.WebPImage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890310zBK extends AbstractC1890330zBM {
    public static final /* synthetic */ int LIZJ = 0;
    public final WebPImage LIZ;
    public final int LIZIZ;

    @Override // X.AbstractC1890330zBM
    public final int LIZ() {
        return this.LIZ.getLoopCount();
    }

    @Override // X.AbstractC1890330zBM
    public final int LIZJ() {
        return this.LIZ.getFrameCount();
    }

    public final int LIZLLL() {
        return this.LIZ.getHeight();
    }

    public final int LJ() {
        return this.LIZ.getWidth();
    }

    public C1890310zBK(WebPImage webPImage) {
        int i;
        Intrinsics.checkNotNullParameter(webPImage, "webPImage");
        this.LIZ = webPImage;
        int[] frameDurations = webPImage.getFrameDurations();
        if (frameDurations != null) {
            i = frameDurations[0];
        } else {
            i = 40;
        }
        this.LIZIZ = i;
    }

    @Override // X.AbstractC1890330zBM
    public final void LIZIZ(int i, Bitmap bitmap, C962180b2L webpFrameInfo) {
        Intrinsics.checkNotNullParameter(webpFrameInfo, "webpFrameInfo");
        WebPFrame frame = this.LIZ.getFrame(i);
        if (bitmap != null) {
            bitmap.setWidth(frame.getWidth());
            bitmap.setHeight(frame.getHeight());
        }
        webpFrameInfo.LIZ = frame.getXOffset();
        webpFrameInfo.LIZIZ = frame.getYOffset();
        frame.renderFrame(frame.getWidth(), frame.getHeight(), bitmap);
    }
}
