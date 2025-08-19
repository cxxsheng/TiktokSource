package X;

import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;

/* renamed from: X.0C0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC310990C0w extends C0CDK {
    void addLinkTime();

    void cPosition(boolean z);

    void cameraOperation();

    void disconnect();

    void doDigitAvatarRecognition();

    void fastMatch();

    void follow();

    void inviteToKtvGroup();

    void openContributionList();

    void openKtvSingModePanel();

    void openOrderSongSingImagePanel();

    void openProgramPanel(LinkScreenCastType linkScreenCastType, String str, String str2);

    void report();

    void sendGift();

    void setKtvHost();

    void setRealtimeChorusHost();

    void setRealtimeChorusPermanentGuest();

    void showBeautyDialog(String str);

    void showEnlargeCPositionDialog(boolean z);

    void showPairDialog();

    void showProfile();

    void silence();

    void switchCamera(boolean z);

    void switchShowMode(C0C1L c0c1l, VideoShowMode videoShowMode);

    void unFollow();

    void unSilence();

    void unsetKtvHost();

    void updatePerformer(boolean z);

    void updateTeamFightCamp(int i, int i2, long j, String str);
}
