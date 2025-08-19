package X;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.videoshop.widget.CropStrategy;

/* renamed from: X.1HSV, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1HSV {
    boolean LIZ();

    void LIZIZ();

    void LIZJ(Bitmap bitmap);

    void LIZLLL(int i);

    void LJ();

    void LJFF();

    View getBlackCoverView();

    ViewGroup.LayoutParams getLayoutParams();

    int getTextureLayout();

    ViewGroup getVideoContainer();

    int getVideoHeight();

    InterfaceC2362221HSf getVideoView();

    int getVideoViewMarginTop();

    int getVideoWidth();

    void setCropStrategy(CropStrategy cropStrategy);

    void setOptimizeBlackSide(boolean z);

    void setOptimizeNormalFillScreen(boolean z);

    void setTextureLayout(int i);

    void setVideoSize(int i, int i2);

    void setZoomingEnabled(boolean z);
}
