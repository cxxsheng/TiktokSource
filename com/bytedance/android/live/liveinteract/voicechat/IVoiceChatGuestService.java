package com.bytedance.android.live.liveinteract.voicechat;

import X.C04YE;
import X.C07ED;
import X.C0C61;
import X.C0CAV;
import X.C0CB2;
import X.C0CBT;
import X.C0CDJ;
import X.C0Q36;
import X.C309620By9;
import X.C310290BzE;
import X.C312970C8m;
import X.C313820CBt;
import X.InterfaceC270600AcJ;
import X.InterfaceC307300BuP;
import X.InterfaceC311570C3c;
import X.InterfaceC639450Ovs;
import X.InterfaceC667920Q1r;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.google.gson.JsonObject;
import java.util.List;

/* loaded from: classes52.dex */
public interface IVoiceChatGuestService extends IVoiceChatAdminService {
    public static final C313820CBt Companion = C313820CBt.LIZ;

    void apply(C312970C8m c312970C8m);

    void applyVoiceTalk(String str, LinkApplyType linkApplyType);

    void audioStageUpdateSeatLocation(List<C0Q36> list);

    void cancelApply(C04YE<Boolean> c04ye, boolean z, String str);

    void checkAndApply(int i, int i2, String str, int i3, int i4, boolean z, boolean z2, int i5, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo);

    void checkAndApply(int i, String str, int i2, LinkMatchType linkMatchType, String str2, String str3);

    void checkAndApply(int i, String str, int i2, String str2);

    void checkAndApplyFromH5(String str, int i, String str2, String str3);

    void checkAndReply(long j, String str, String str2, int i);

    C0CAV commonWindowManager();

    int currentCPositionOpenSource();

    ILinkPlayerInfoBridge currentCPositionUser();

    String currentCPositionUserType();

    void disconnect(int i, boolean z, boolean z2, boolean z3, InterfaceC311570C3c interfaceC311570C3c);

    void exitRoom();

    int getAnchorManualUiLayout();

    int getCurrentScene();

    C0CDJ getLinkVideoClient();

    JsonObject getLinkmicAreaFrameInfo();

    C0CBT getLinkmicReturnRoomParams();

    JsonObject getLinkmicSeatListInfo();

    C310290BzE getLogger();

    int getSelfSilenceType();

    InterfaceC667920Q1r getSwitchLayoutStatisticsUtils();

    JsonObject getTopLeftSeatFrameInfo();

    InterfaceC639450Ovs guestLiveStream();

    void hideFastMatchDialog();

    boolean interceptCloseRoomV2(Runnable runnable, boolean z);

    boolean isCurrentLinkPaid();

    boolean isInvited();

    boolean isNewWidget();

    void ktvApply(KtvMusic ktvMusic, String str, LinkApplyType linkApplyType, int i, InterfaceC270600AcJ interfaceC270600AcJ);

    void logChatMatchClick(int i);

    void logChatMatchShow(String str, boolean z);

    void onClickToolbar(int i);

    void onProfileCardClick(String str, int i, String str2);

    void onSei(String str, C0C61 c0c61);

    void onVoiceAnchorAvatarClicked();

    C309620By9 paidLinkManager();

    void replyCPosition(long j, String str, boolean z);

    void resetLinkmicReturnRoomParams(C0CBT c0cbt);

    void showCancelApplyDialog();

    void showFastMatchDialog(String str);

    void showFollowGuideDialog(boolean z, C07ED c07ed);

    void showInviteDialog(boolean z, String str, int i);

    void showInviteDialog(boolean z, String str, int i, String str2);

    void teamFightApply(int i, int i2, String str, int i3, String str2);

    void tryAutoFastMatch();

    void tryFastMatch(String str);

    void updatePosition(int i);

    void updateSelfMuteStatus(boolean z, boolean z2, C0CB2 c0cb2);

    boolean userIsCPosition(String str);

    InterfaceC307300BuP videoStylePaidLinkManager();
}
