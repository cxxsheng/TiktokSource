package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData;
import com.google.gson.JsonObject;
import java.util.List;

/* renamed from: X.0ByT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC309820ByT extends IVoiceChatAdminService {
    public static final C313830CBu LJJJJL = C313830CBu.LIZ;

    void B4(ISwitchSceneResponse iSwitchSceneResponse, String str, String str2);

    void audioStageUpdateSeatLocation(List<C0Q36> list);

    InterfaceC639450Ovs c();

    C0CAV commonWindowManager();

    void continueAnchorLinkMic(int i, ILinkmicInfoWithRtcInfoData iLinkmicInfoWithRtcInfoData);

    int currentCPositionOpenSource();

    ILinkPlayerInfoBridge currentCPositionUser();

    String currentCPositionUserType();

    void finishAudioTalk(String str);

    int getAnchorManualUiLayout();

    int getCurrentScene();

    JsonObject getLinkmicAreaFrameInfo();

    JsonObject getLinkmicSeatListInfo();

    C310290BzE getLogger();

    Config.MixStreamType getMixStreamType();

    int getSelfSilenceType();

    InterfaceC667920Q1r getSwitchLayoutStatisticsUtils();

    JsonObject getTopLeftSeatFrameInfo();

    boolean isNewWidget();

    void onVoiceAnchorAvatarClicked();

    boolean r6();

    void replyCPosition(long j, String str, boolean z);

    void switchVoiceSceneWithCheck(Context context, String str);

    void uf(int i);

    void updateSelfMuteStatus(boolean z, boolean z2, C0CB2 c0cb2);

    boolean userIsCPosition(String str);

    InterfaceC307300BuP videoStylePaidLinkManager();

    void y4(int i);
}
