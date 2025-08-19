package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import com.facebook.imagepipeline.animated.base.AnimatedDrawableFrameInfo;

/* renamed from: X.0zAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1890100zAz {
    InterfaceC1890100zAz forNewBounds(Rect rect);

    C1889790zAU getAnimatedImageResult();

    int getDurationMsForFrame(int i);

    int getFrameCount();

    AnimatedDrawableFrameInfo getFrameInfo(int i);

    int getHeight();

    int getLoopCount();

    int getRenderedHeight();

    int getRenderedWidth();

    int getWidth();

    boolean isAnimatedHeifIndividualCacheEnabled();

    void renderFrame(int i, Canvas canvas);
}
