package X;

import com.ss.ttvideoengine.utils.Error;

/* renamed from: X.14Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20268814Cl {
    void onBuffering();

    void onError(Error error);

    void onIdle();

    void onPaused();

    void onPlayCompleted();

    void onPlaying();

    void onPreparing();

    void onProgressUpdate(int i, int i2);

    void onRelease();

    void onRenderStart();

    void onVideoSizeChanged(int i, int i2);
}
