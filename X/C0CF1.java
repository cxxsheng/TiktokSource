package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import java.util.List;
import java.util.Map;

/* renamed from: X.0CF1, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CF1 {
    public static final C0CC3 LLLIIIIL = C0CC3.LIZ;

    void LJJJJL(String str);

    void accept(String str, String str2);

    boolean canSilenceSelf();

    List<LinkerHeadRenderInfo> getHeadPointList();

    InterfaceC671650QGa getInteractAnimationService();

    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    List<ILinkPlayerInfoBridge> getOnlineUserList();

    void invite(C313120C9b c313120C9b);

    boolean isEngineOn();

    void kickOut(IBaseUser iBaseUser);

    InterfaceC304590Bq2 muteManager();

    void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge);

    void openEmojiDialog(String str, String str2);

    C0CBI rtcManger();

    void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv);

    void setPermitCallback(C0C95 c0c95);

    void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends RoomLinkerContent> map, String str);
}
