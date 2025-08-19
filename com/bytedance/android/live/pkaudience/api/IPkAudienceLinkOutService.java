package com.bytedance.android.live.pkaudience.api;

import X.C060X;
import X.C0CLP;
import X.C0COI;
import X.C317110COk;
import X.InterfaceC316240CLb;
import X.InterfaceC317180COr;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@ServiceLookup("com.bytedance.android.live.livepkaudience.PkAudienceLinkServiceImp")
@ServiceDummyLookup("com.bytedance.android.live.pkaudience.api.PkAudienceLinkOutServiceDummy")
/* loaded from: classes52.dex */
public interface IPkAudienceLinkOutService extends IService {
    void addPkGuestListener(C0COI c0coi);

    void apply(int i, int i2, String str, int i3);

    void cancelApply();

    C060X createRevPkAudienceControlWidget(InterfaceC316240CLb interfaceC316240CLb, int i);

    C0CLP createRevRtcData();

    void disconnect(String str);

    void finishInteract(String str);

    List<String> getAllOwnGuestUidList();

    String getGuestAnchorLinkMicId();

    Object getGuestLinkViewNew();

    Client getGuestRtcClient();

    Object getLiveVideoClientFactory();

    C317110COk getPkAudienceLogData();

    String getPkGuestLynxData();

    InterfaceC317180COr getPkLinkUserInfoCenter();

    String getSelfAnchorLinkMicId();

    List<ILinkPlayerInfoBridge> getSelfOnlineUserList(boolean z);

    boolean handleInteractClick();

    void hideInteractDialog();

    void invite(long j, String str, String str2, int i, long j2);

    boolean isInSelfAnchorLink();

    boolean isLinkAudience();

    boolean isMuteRemoteAudio(String str);

    boolean isNotSelfGuestByIId(String str);

    boolean isNotSelfGuestByUid(String str);

    boolean isRealHasAudienceBeforePk();

    boolean isRtcEngineOn();

    boolean isSelfGuestByIId(String str);

    boolean isSelfGuestByUid(String str);

    boolean isUserInInteractAudience(boolean z, IBaseUser iBaseUser);

    void kickOut(String str, String str2, String str3);

    void kickOutAllGuest();

    void markSwitchToMulti(boolean z);

    void onFirstRemoteVideoSend();

    void onPKInteractBizEnd();

    void onPKInteractBizStart();

    void permit(ILinkPlayerInfoBridge iLinkPlayerInfoBridge);

    Disposable registerOnlineListChange(Function1<? super List<? extends ILinkPlayerInfoBridge>, Unit> function1);

    void registerPkGuestLynxDataObserver(Observer<String> observer);

    void resetLinkData();

    void setLinkerContentMap(ILinkerBattleConnectContent iLinkerBattleConnectContent);

    void setRevGuestManagerData(C0CLP c0clp, Object obj);

    void showInviteAndPermitDialog();

    void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> list, long j, Map<Long, ? extends IRoomLinkerContentBridge> map);

    void tryLoadPkAudienceWidget();

    void tryUnLoadPkAudienceWidget();

    void unLoadOtherWidget(int i);

    void unRegisterPkGuestLynxDataObserver(Observer<String> observer);
}
