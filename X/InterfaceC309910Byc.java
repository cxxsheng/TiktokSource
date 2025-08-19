package X;

import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Byc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC309910Byc extends C0C3L {
    public static final C313420CAf n2 = C313420CAf.LIZ;

    void De(long j, String str, long j2, String str2, Function1<? super Boolean, Unit> function1);

    void Ge(int i, Integer num, String str, boolean z, boolean z2);

    C0CAV LJJIJIIJI();

    void LJJIJLIJ(IBaseUser iBaseUser);

    void LJJJLZIJ(int i, String str, int i2, String str2);

    void LJJZZIII();

    Client LJLLLLLL();

    void LLIIZ(int i, Integer num, String str);

    void LLLF();

    IVideoTalkLayoutConfig LLLLLZL();

    void LLLLZ(boolean z, List<? extends IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends IRoomLinkerContentBridge> map);

    void LLLLZLL(int i, int i2);

    void LLLZZIL(InterfaceC311580C3d interfaceC311580C3d);

    void LLZLLLL(long j);

    void M(ILinkerClientUIInfoChangeContent iLinkerClientUIInfoChangeContent);

    void R(View view);

    void Rf(String str);

    void Uc(String str, String str2);

    void X(String str, boolean z, C0CB2 c0cb2);

    void X1(long j, String str, boolean z, String str2, Function1<? super Boolean, Unit> function1);

    void Xd(String str, String str2);

    void Xe(String str, boolean z, C0CB2 c0cb2);

    void Ze(boolean z);

    void closeMultiEnlargePosition(long j, List<String> list);

    void commonWMUpdateLiveCoreAndRtcInfo(String str);

    int currentCPositionOpenSource();

    ILinkPlayerInfoBridge currentCPositionUser();

    String currentCPositionUserType();

    void d0(boolean z, String str);

    void finishVideoTalk(String str);

    void forceReverseCamera();

    List<ILinkPlayerInfoBridge> getCrossRoomFightLinkUserInfoList();

    InterfaceC671650QGa getInteractAnimationService();

    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    JsonObject getLinkmicAreaFrameInfo();

    JsonObject getLinkmicSeatListInfo();

    InterfaceC639450Ovs getLiveStream();

    Config.MixStreamType getMixStreamType();

    ArrayList<ILinkPlayerInfoBridge> getOnlineList();

    InterfaceC667920Q1r getSwitchLayoutStatisticsUtils();

    void invite(C313120C9b c313120C9b);

    boolean isEngineOn();

    void onChangeMediaInfo(ILinkerChangeMediaInfoContent iLinkerChangeMediaInfoContent, int i);

    void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge);

    InterfaceC307300BuP paidLinkManager();

    void permit(ILinkPlayerInfoBridge iLinkPlayerInfoBridge);

    void replyCPosition(long j, String str, boolean z);

    void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv);

    void setPermitCallback(C0C95 c0c95);

    void showBeautyDialog();

    boolean userIsCPosition(String str);
}
