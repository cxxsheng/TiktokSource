package X;

import android.content.Context;
import android.view.SurfaceView;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Byf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC309940Byf extends C0C2U {
    public static final C312800C7v o2 = C312800C7v.LIZ;

    void G4(int i, String str);

    void Hd(IText iText);

    ILayerControl.ILayer L(String str);

    void L3(ILinkMicMessageBridge iLinkMicMessageBridge);

    C0CAV LJJIJIIJI();

    Client LJLLLLLL();

    void LL(Context context, IRoom iRoom, int i, InterfaceC270610AcK interfaceC270610AcK);

    void LLF(int i, Integer num, String str, Boolean bool);

    void LLLIZZ();

    void LLLLLLJ(long j, String str, String str2, int i, int i2);

    IVideoTalkLayoutConfig LLLLLZL();

    void LLLLZ(boolean z, List<? extends IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends IRoomLinkerContentBridge> map);

    void LLLLZLL(int i, int i2);

    boolean LLZILL();

    void LLZLLLL(long j);

    void M(ILinkerClientUIInfoChangeContent iLinkerClientUIInfoChangeContent);

    void Ma(int i, int i2, String str, String str2, Integer num, LinkApplyType linkApplyType, InterfaceC270600AcJ interfaceC270600AcJ);

    void N5(String str, String str2);

    void R0(int i, C0C77 c0c77, String str, boolean z);

    void R2(String str, C0CB2 c0cb2);

    InterfaceC313390CAc R3();

    void S7(int i, boolean z, boolean z2, InterfaceC311570C3c interfaceC311570C3c);

    void Y0(String str, int i, String str2);

    void apply(C312970C8m c312970C8m);

    void cancelApply(C04YE<Boolean> c04ye, boolean z, String str);

    void commonWMUpdateLiveCoreAndRtcInfo(String str);

    int currentCPositionOpenSource();

    ILinkPlayerInfoBridge currentCPositionUser();

    String currentCPositionUserType();

    void exitRoom();

    void fb();

    void forceReverseCamera();

    List<ILinkPlayerInfoBridge> getCrossRoomFightLinkUserInfoList();

    InterfaceC671650QGa getInteractAnimationService();

    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    JsonObject getLinkmicAreaFrameInfo();

    InterfaceC313370CAa getLinkmicReturnRoomParams();

    JsonObject getLinkmicSeatListInfo();

    InterfaceC639450Ovs getLiveStream();

    int getSelfSilenceType();

    InterfaceC667920Q1r getSwitchLayoutStatisticsUtils();

    void i(SurfaceView surfaceView);

    boolean isCurrentLinkPaid();

    boolean isEngineOn();

    void kd(String str, C0CB2 c0cb2);

    C0C0Z muteChecker();

    void onChangeMediaInfo(ILinkerChangeMediaInfoContent iLinkerChangeMediaInfoContent, int i);

    void onProfileCardClick(String str, int i, String str2);

    InterfaceC307300BuP paidLinkManager();

    void pd();

    void replyCPosition(long j, String str, boolean z);

    void s2(int i, int i2, LinkApplyType linkApplyType, LinkMatchType linkMatchType, String str);

    void showFollowGuideDialog(boolean z, C07ED c07ed);

    SurfaceView t();

    void tryAutoFastMatch();

    boolean userIsCPosition(String str);

    void yg(int i, int i2, String str, LinkApplyType linkApplyType, InterfaceC270600AcJ interfaceC270600AcJ);
}
