package X;

import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;

/* renamed from: X.04JH, reason: invalid class name */
/* loaded from: classes23.dex */
public interface C04JH extends InterfaceC1445020nb7 {
    boolean AU(Runnable runnable);

    C04J9 Fm();

    void ensureMute(boolean z);

    boolean isPrePullStream();

    void mutePlayerClient(boolean z);

    void prePullStream(boolean z, String str);

    void resetSmoothDoubleRenderSurface();

    ILivePlatformPlayer roomPlayerContext();

    void stopPlayerForNextRoomPrePullStream();

    boolean uc1(String str);
}
