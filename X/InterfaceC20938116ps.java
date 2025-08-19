package X;

import Y.AObjectS180S0100000_43;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.asr.GiftSpeechSdkManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import java.util.Map;

/* renamed from: X.16ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20938116ps extends InterfaceC926170a6G {
    C0C6R AY();

    C1487260ohF CG();

    void CM();

    boolean Cc1();

    InterfaceC1642340sjN Kb1();

    void Mg();

    void Nd1(boolean z, InterfaceC1487270ohG interfaceC1487270ohG);

    C1647320srP RX0();

    void SV(int i);

    void T(long j, String str, Map map, boolean z);

    boolean a90(List<Integer> list);

    void bc(int i, boolean z);

    String changeMode2String(int i);

    InterfaceC1644660sn7 dO0();

    boolean dynamicFromAudience();

    void ek();

    C1460060nzN getAdventureService();

    C1487350ohO getAudioTalkService();

    String getCurrentFunctionType();

    int getCurrentScene();

    C316830CNi getData();

    String getDisplayTicketStr(long j, List<Long> list, String str, String str2);

    String getFunctionTypeForLog();

    C671850QGu getInteractAnimationService();

    C0QIV getInteractAudienceService();

    String getLinkConnectionType();

    String getLiveTypeForLog();

    int getMultiInteractMode();

    int getMultiLinkScene();

    List<C647580PLl> getOnlineList();

    C210138174z getRadioLinkService();

    void hV0(AObjectS180S0100000_43 aObjectS180S0100000_43);

    boolean isAudienceLinkEngineOn();

    boolean isMicRoomHost(String str);

    int kw();

    void multiAnchorLoadVideoTalk();

    void multiAnchorUnloadVideoTalk();

    C210137174y nj();

    void o5(Map<String, String> map);

    boolean pD(C04YE c04ye);

    void pkInviteFailLoadWidget();

    void pkInviteUnloadWidget();

    void showLynxGuestContributionRankList(Context context, IBaseUser iBaseUser, IRoom iRoom, Map<String, String> map);

    boolean ul0(IRoom iRoom);

    void w70(AObjectS180S0100000_43 aObjectS180S0100000_43);

    void wL0(boolean z, GiftSpeechSdkManager giftSpeechSdkManager);

    int xI0();

    void y9(int i, boolean z);
}
