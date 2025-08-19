package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.liveinteract.voicechat.MuteStateChecker;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import java.util.List;
import java.util.Map;

/* renamed from: X.0CCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC314030CCo {
    public static final C313870CBy LJIIIZ = C313870CBy.LIZ;

    InterfaceC314230CDi O1();

    void accept(IBaseUser iBaseUser);

    void accept(String str, String str2);

    C0CCM cameraManager();

    boolean canSilenceSelf();

    List<LinkerHeadRenderInfo> getHeadPointList();

    InterfaceC671650QGa getInteractAnimationService();

    InterfaceC659200Pmd getLinkMicSeatCallback();

    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    List<ILinkPlayerInfoBridge> getOnlineUserList();

    void invite(C313120C9b c313120C9b);

    boolean isEngineOn();

    void kickOut(IBaseUser iBaseUser);

    boolean ktvWillAutoSilenceSelf();

    void logKtvCameraOperation(String str, boolean z);

    MuteStateChecker muteChecker();

    InterfaceC304590Bq2 muteManager();

    void onChangeMediaInfo(ILinkerChangeMediaInfoContent iLinkerChangeMediaInfoContent, int i);

    void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge);

    C0CBI rtcManger();

    void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv);

    void setPermitCallback(C0C95 c0c95);

    void showInviteAndPermitDialog(boolean z, String str, int i);

    void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends RoomLinkerContent> map, String str);
}
