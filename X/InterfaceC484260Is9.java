package X;

import android.view.Surface;
import android.view.SurfaceView;

/* renamed from: X.0Is9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC484260Is9 {
    void bindSurface(Surface surface, Integer num, Integer num2, Integer num3, Integer num4);

    void changeEngineState(boolean z);

    SurfaceView getGameSurfaceView();

    void muteAudio(boolean z);

    void notifyEnterFromFeedDirectPlay();

    void notifyExitToFeedFeedDirectPlay();

    void onCreateContainerActivity(boolean z);

    void preBootGame();

    void realShowGame();

    void setMetaReady();

    void startLaunch();

    void unbindSurface();
}
