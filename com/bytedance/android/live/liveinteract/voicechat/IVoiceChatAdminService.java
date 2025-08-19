package com.bytedance.android.live.liveinteract.voicechat;

import X.C0C95;
import X.C0CBI;
import X.C313120C9b;
import X.C313810CBs;
import X.InterfaceC304590Bq2;
import X.InterfaceC313580CAv;
import X.InterfaceC659200Pmd;
import X.InterfaceC671650QGa;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public interface IVoiceChatAdminService {
    public static final C313810CBs Companion = C313810CBs.LIZ;

    void accept(IBaseUser iBaseUser);

    void accept(String str, String str2);

    boolean canSilenceSelf();

    void closeMultiEnlargePosition(long j, List<String> list);

    List<ILinkPlayerInfoBridge> getCrossRoomFightLinkUserInfoList();

    InterfaceC671650QGa getInteractAnimationService();

    InterfaceC659200Pmd getLinkMicSeatCallback();

    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    List<ILinkPlayerInfoBridge> getLinkWaitingList();

    List<ILinkPlayerInfoBridge> getOnlineUserList();

    void invite(C313120C9b c313120C9b);

    boolean isAnchor();

    boolean isDynamicAnimating();

    boolean isEngineOn();

    boolean isKtvOn();

    void kickOut(IBaseUser iBaseUser);

    boolean ktvWillAutoSilenceSelf();

    void logKtvCameraOperation(String str, boolean z);

    MuteStateChecker muteChecker();

    InterfaceC304590Bq2 muteManager();

    void onChangeMediaInfo(ILinkerChangeMediaInfoContent iLinkerChangeMediaInfoContent, int i);

    void onClientUIInfoChangeMessage(ILinkerClientUIInfoChangeContent iLinkerClientUIInfoChangeContent);

    void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge);

    void openEmojiDialog(String str, String str2);

    void removePermitCallback();

    C0CBI rtcManger();

    void setCPosition(long j, String str, boolean z, String str2);

    void setDynamicAnimatorListener(Function0<Unit> function0);

    void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv);

    void setPermitCallback(C0C95 c0c95);

    void showInviteAndPermitDialog(boolean z, String str, int i);

    void showInviteAndPermitDialog(boolean z, String str, int i, String str2);

    void switchAudioByClient(boolean z, List<? extends IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends IRoomLinkerContentBridge> map, String str);

    void updateMultiEnlargePosition(long j, String str, long j2, String str2);
}
