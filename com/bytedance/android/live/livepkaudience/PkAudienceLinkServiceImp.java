package com.bytedance.android.live.livepkaudience;

import X.C02OF;
import X.C04YG;
import X.C060X;
import X.C0AZ8;
import X.C0BXU;
import X.C0C8A;
import X.C0CAB;
import X.C0CLP;
import X.C0CN7;
import X.C0CNM;
import X.C0COH;
import X.C0COI;
import X.C270180Abd;
import X.C280530AsK;
import X.C294560BZr;
import X.C297790Bf4;
import X.C316580CMj;
import X.C316590CMk;
import X.C316600CMl;
import X.C316640CMp;
import X.C316690CMu;
import X.C316700CMv;
import X.C316710CMw;
import X.C316770CNc;
import X.C316850CNk;
import X.C317110COk;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import X.InterfaceC294550BZq;
import X.InterfaceC313390CAc;
import X.InterfaceC316240CLb;
import X.InterfaceC316610CMm;
import X.InterfaceC316670CMs;
import X.InterfaceC316960CNv;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractControlWidget;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent;
import com.bytedance.common.utility.Lists;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public class PkAudienceLinkServiceImp implements IPkAudienceLinkOutService {
    public final List<C0AZ8> infoCenterCallbacks = new ArrayList();
    public final C316710CMw infoCenterCallback = new C316770CNc() { // from class: X.0CMw
        @Override // X.C316770CNc, X.C0AZ8
        public final void LJIIJ(List<? extends LinkPlayerInfo> list) {
            Iterator<T> it = this.a.infoCenterCallbacks.iterator();
            while (it.hasNext()) {
                ((C0AZ8) it.next()).LJIIJ(list);
            }
        }
    };

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void cancelApply() {
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ != null) {
            interfaceC316610CMmLIZ.cancelApply();
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void hideInteractDialog() {
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            c0cnmLIZ.hideInteractDialog();
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void onFirstRemoteVideoSend() {
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ != null) {
            interfaceC316610CMmLIZ.onFirstRemoteVideoSend();
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void showInviteAndPermitDialog() {
        InterfaceC316670CMs.r2.getClass();
        InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
        if (interfaceC316670CMsLIZ != null) {
            interfaceC316670CMsLIZ.m3(false);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void tryLoadPkAudienceWidget() {
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            c0cnmLIZ.tryLoadPkAudienceWidget();
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void tryUnLoadPkAudienceWidget() {
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            c0cnmLIZ.tryUnLoadPkAudienceWidget();
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public C0CLP createRevRtcData() {
        C0CN7.LJJJJLI.getClass();
        C0CN7 c0cn7LIZ = C316580CMj.LIZ();
        if (c0cn7LIZ != null) {
            return c0cn7LIZ.createRtcData();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public String getGuestAnchorLinkMicId() {
        String str;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ == null || (str = c316640CMpLIZ.e) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public InterfaceC313390CAc getGuestLinkViewNew() {
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ != null) {
            return interfaceC316610CMmLIZ.getGuestLinkViewNew();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public Client getGuestRtcClient() {
        GuestRtcManager guestRtcManagerLLZ;
        InterfaceC316960CNv.z2.getClass();
        InterfaceC316960CNv interfaceC316960CNvLIZ = C316700CMv.LIZ();
        if (interfaceC316960CNvLIZ != null && (guestRtcManagerLLZ = interfaceC316960CNvLIZ.LLZ()) != null) {
            return guestRtcManagerLLZ.b;
        }
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public InterfaceC316240CLb getLiveVideoClientFactory() {
        C0CN7.LJJJJLI.getClass();
        C0CN7 c0cn7LIZ = C316580CMj.LIZ();
        if (c0cn7LIZ != null) {
            return c0cn7LIZ.getLiveVideoClientFactory();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public String getPkGuestLynxData() {
        MutableLiveData<String> mutableLiveData;
        String value;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ == null || (mutableLiveData = c316640CMpLIZ.q) == null || (value = mutableLiveData.getValue()) == null) {
            return "";
        }
        return value;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public String getSelfAnchorLinkMicId() {
        String str;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ == null || (str = c316640CMpLIZ.d) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean handleInteractClick() {
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            return c0cnmLIZ.handleInteractClick();
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isLinkAudience() {
        InterfaceC316670CMs interfaceC316670CMsLIZ;
        InterfaceC316670CMs.r2.getClass();
        if (C316590CMk.LIZ() == null || (interfaceC316670CMsLIZ = C316590CMk.LIZ()) == null || interfaceC316670CMsLIZ.LLILLIZIL() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isRealHasAudienceBeforePk() {
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            return c0cnmLIZ.m6();
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isRtcEngineOn() {
        C0CN7.LJJJJLI.getClass();
        C0CN7 c0cn7LIZ = C316580CMj.LIZ();
        if (c0cn7LIZ != null) {
            return c0cn7LIZ.isRtcEngineOn();
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void resetLinkData() {
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            c316640CMpLIZ.h = null;
            c316640CMpLIZ.f = "";
            c316640CMpLIZ.i = false;
            c316640CMpLIZ.j = false;
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public List<String> getAllOwnGuestUidList() {
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList;
        String idString;
        ArrayList arrayList = new ArrayList();
        LinkPkUserInfoCenter pkLinkUserInfoCenter = getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null && (copyOnWriteArrayList = pkLinkUserInfoCenter.d) != null) {
            Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                IBaseUser user = it.next().getUser();
                if (user != null && (idString = user.getIdString()) != null && C280530AsK.LIZIZ(idString) && isSelfGuestByUid(idString)) {
                    arrayList.add(idString);
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void onPKInteractBizEnd() {
        LinkPkUserInfoCenter linkUserCenter;
        InterfaceC316670CMs.r2.getClass();
        InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
        if (interfaceC316670CMsLIZ == null || (linkUserCenter = interfaceC316670CMsLIZ.getLinkUserCenter()) == null) {
            InterfaceC294550BZq.q2.getClass();
            InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
            if (interfaceC294550BZqLIZ == null || (linkUserCenter = interfaceC294550BZqLIZ.getLinkUserCenter()) == null) {
                return;
            }
        }
        linkUserCenter.LJJIJL(this.infoCenterCallback);
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void onPKInteractBizStart() {
        LinkPkUserInfoCenter linkUserCenter;
        InterfaceC316670CMs.r2.getClass();
        InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
        if (interfaceC316670CMsLIZ == null || (linkUserCenter = interfaceC316670CMsLIZ.getLinkUserCenter()) == null) {
            InterfaceC294550BZq.q2.getClass();
            InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
            if (interfaceC294550BZqLIZ == null || (linkUserCenter = interfaceC294550BZqLIZ.getLinkUserCenter()) == null) {
                return;
            }
        }
        linkUserCenter.LIZ(this.infoCenterCallback);
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public C317110COk getPkAudienceLogData() {
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            C951570alE c951570alE = c316640CMpLIZ.k;
            KProperty<?>[] kPropertyArr = C316640CMp.s;
            boolean zBooleanValue = ((Boolean) ((InterfaceC1162304Zu) c951570alE.LIZ(c316640CMpLIZ, kPropertyArr[0])).getValue()).booleanValue();
            return new C317110COk(c316640CMpLIZ.bl1().getValue().longValue(), c316640CMpLIZ.Zk1().getValue().longValue(), zBooleanValue, c316640CMpLIZ.al1().getValue().longValue(), ((Boolean) ((InterfaceC1162304Zu) c316640CMpLIZ.n.LIZ(c316640CMpLIZ, kPropertyArr[3])).getValue()).booleanValue());
        }
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public LinkPkUserInfoCenter getPkLinkUserInfoCenter() {
        InterfaceC294550BZq interfaceC294550BZqLIZ;
        if (!C270180Abd.LIZ(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlService().LIZJ(), 4)) {
            return null;
        }
        InterfaceC316670CMs.r2.getClass();
        if (C316590CMk.LIZ() != null) {
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ == null) {
                return null;
            }
            return interfaceC316670CMsLIZ.getLinkUserCenter();
        }
        InterfaceC294550BZq.q2.getClass();
        if (C294560BZr.LIZ() == null || (interfaceC294550BZqLIZ = C294560BZr.LIZ()) == null) {
            return null;
        }
        return interfaceC294550BZqLIZ.getLinkUserCenter();
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isInSelfAnchorLink() {
        String currentUserIdStr;
        RoomContext roomContextLIZLLL;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        if (currentUserIdStr != null && C280530AsK.LIZIZ(currentUserIdStr) && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
            if (c316640CMpLIZ != null && Intrinsics.areEqual(c316640CMpLIZ.b.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE), Boolean.TRUE) && isSelfGuestByUid(currentUserIdStr)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void kickOutAllGuest() {
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList;
        String idString;
        IBaseUser user;
        String secUid;
        LinkPkUserInfoCenter pkLinkUserInfoCenter = getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null && (copyOnWriteArrayList = pkLinkUserInfoCenter.d) != null) {
            Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                LinkPlayerInfo next = it.next();
                IBaseUser user2 = next.getUser();
                if (user2 != null && (idString = user2.getIdString()) != null && C280530AsK.LIZIZ(idString) && isSelfGuestByUid(idString) && (user = next.getUser()) != null && (secUid = user.getSecUid()) != null) {
                    InterfaceC316670CMs.r2.getClass();
                    InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                    if (interfaceC316670CMsLIZ != null) {
                        interfaceC316670CMsLIZ.kickOut(idString, secUid, "");
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isNotSelfGuestByIId(String str) {
        LinkPkUserInfoCenter pkLinkUserInfoCenter = getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null) {
            return pkLinkUserInfoCenter.LJIL(str);
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isNotSelfGuestByUid(String str) {
        LinkPkUserInfoCenter pkLinkUserInfoCenter = getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null) {
            return pkLinkUserInfoCenter.LJJ(str);
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isSelfGuestByIId(String str) {
        LinkPkUserInfoCenter pkLinkUserInfoCenter = getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null) {
            return pkLinkUserInfoCenter.LJJII(str);
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isSelfGuestByUid(String str) {
        LinkPkUserInfoCenter pkLinkUserInfoCenter = getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null) {
            return pkLinkUserInfoCenter.LJJIII(str);
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void markSwitchToMulti(boolean z) {
        InterfaceC316670CMs.r2.getClass();
        InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
        if (interfaceC316670CMsLIZ != null) {
            interfaceC316670CMsLIZ.markSwitchToMulti(z);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void unLoadOtherWidget(int i) {
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            c0cnmLIZ.unLoadOtherWidget(i);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void disconnect(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ != null) {
            interfaceC316610CMmLIZ.disconnect(reason);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void finishInteract(String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        InterfaceC316670CMs.r2.getClass();
        InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
        if (interfaceC316670CMsLIZ != null) {
            interfaceC316670CMsLIZ.finishInteract(reqFrom);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isMuteRemoteAudio(String interactId) {
        GuestRtcManager guestRtcManagerLLZ;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        InterfaceC316960CNv.z2.getClass();
        InterfaceC316960CNv interfaceC316960CNvLIZ = C316700CMv.LIZ();
        if (interfaceC316960CNvLIZ != null && (guestRtcManagerLLZ = interfaceC316960CNvLIZ.LLZ()) != null) {
            return guestRtcManagerLLZ.u.contains(interactId);
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void registerPkGuestLynxDataObserver(Observer<String> newObserver) {
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null && (mutableLiveData = c316640CMpLIZ.q) != null) {
            mutableLiveData.observeForever(newObserver);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void setLinkerContentMap(ILinkerBattleConnectContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C0CN7.LJJJJLI.getClass();
        C0CN7 c0cn7LIZ = C316580CMj.LIZ();
        if (c0cn7LIZ != null) {
            c0cn7LIZ.E0((LinkerBattleConnectContent) content);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void unRegisterPkGuestLynxDataObserver(Observer<String> newObserver) {
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null && (mutableLiveData = c316640CMpLIZ.q) != null) {
            mutableLiveData.removeObserver(newObserver);
        }
    }

    private final List<LinkPlayerInfo> getOnlineUserListInInteractAudience(boolean z) {
        LinkPkUserInfoCenter linkUserCenter;
        if (z) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ == null) {
                return null;
            }
            linkUserCenter = interfaceC316670CMsLIZ.getLinkUserCenter();
        } else {
            InterfaceC294550BZq.q2.getClass();
            InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
            if (interfaceC294550BZqLIZ == null) {
                return null;
            }
            linkUserCenter = interfaceC294550BZqLIZ.getLinkUserCenter();
        }
        if (linkUserCenter == null || Lists.isEmpty(linkUserCenter.d)) {
            return null;
        }
        return linkUserCenter.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Bf4, java.lang.Object] */
    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public Disposable registerOnlineListChange(final Function1<? super List<? extends ILinkPlayerInfoBridge>, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        InterfaceC316670CMs.r2.getClass();
        InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
        if (interfaceC316670CMsLIZ == null || interfaceC316670CMsLIZ.getLinkUserCenter() == null) {
            InterfaceC294550BZq.q2.getClass();
            InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
            if (interfaceC294550BZqLIZ != null) {
                interfaceC294550BZqLIZ.getLinkUserCenter();
            }
        }
        ?? r3 = new C316770CNc() { // from class: X.0Bf4
            @Override // X.C316770CNc, X.C0AZ8
            public final void LJIIJ(List<? extends LinkPlayerInfo> list) {
                Function1<List<? extends ILinkPlayerInfoBridge>, Unit> function1 = onChange;
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                function1.invoke(list);
            }
        };
        this.infoCenterCallbacks.add(r3);
        return Disposables.INSTANCE.fromAction(new ALambdaS531S0200000_6(this, (C297790Bf4) r3, 24));
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void addPkGuestListener(C0COI listener) {
        boolean zBooleanValue;
        PkAdminLinkManager pkAdminLinkManagerR1;
        C0CAB c0cabLLLLIIIILLL;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(listener, "listener");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean zIsTalkRoomAdmin = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();
        final C0COI c0coi = (C0COI) C02OF.LIZ(listener);
        C0BXU c0bxu = new C0BXU() { // from class: X.0CNu
            @Override // X.C0BXU, X.C0CAA
            public final void onPermitSuccess(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                C0COI c0coi2 = c0coi;
                if (c0coi2 != null) {
                    c0coi2.onPermitSuccess(uid);
                }
            }

            @Override // X.C0BXU, X.C0CAA
            public final void LJIILIIL(String uid, Throwable th) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                C0COI c0coi2 = c0coi;
                if (c0coi2 != null) {
                    c0coi2.LJIILIIL(uid, th);
                }
            }
        };
        if (zBooleanValue) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ != null && (c0cabLLLLIIIILLL = interfaceC316670CMsLIZ.LLLLIIIILLL()) != null) {
                c0cabLLLLIIIILLL.LIZ(c0bxu);
                return;
            }
            return;
        }
        if (!zIsTalkRoomAdmin) {
            return;
        }
        InterfaceC294550BZq.q2.getClass();
        InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
        if (interfaceC294550BZqLIZ == null || (pkAdminLinkManagerR1 = interfaceC294550BZqLIZ.r1()) == null) {
            return;
        }
        pkAdminLinkManagerR1.LIZ(c0bxu);
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void permit(ILinkPlayerInfoBridge user) {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(user, "user");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean zIsTalkRoomAdmin = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();
        if (zBooleanValue) {
            IBaseUser user2 = user.getUser();
            if (user2 != null) {
                InterfaceC316670CMs.r2.getClass();
                InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                if (interfaceC316670CMsLIZ != null) {
                    interfaceC316670CMsLIZ.He((User) user2);
                    return;
                }
                return;
            }
            return;
        }
        if (!zIsTalkRoomAdmin) {
            return;
        }
        InterfaceC294550BZq.q2.getClass();
        InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
        if (interfaceC294550BZqLIZ == null) {
            return;
        }
        interfaceC294550BZqLIZ.nd((LinkPlayerInfo) user);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> getSelfOnlineUserList(boolean r8) {
        /*
            r7 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r7.getPkLinkUserInfoCenter()
            r6 = 0
            if (r8 == 0) goto L87
            if (r0 == 0) goto L8c
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r0 = r0.d
        L10:
            if (r0 == 0) goto L8c
            java.util.Iterator r5 = r0.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r3 = r5.next()
            com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r3 = (com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo) r3
            r0 = 1
            if (r8 != r0) goto L61
            com.bytedance.android.live.base.model.user.UserIdCompat$Companion r2 = com.bytedance.android.live.base.model.user.UserIdCompat.Companion
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getUser()
            if (r0 == 0) goto L5f
            java.lang.String r1 = r0.getIdString()
        L31:
            X.0rPs r0 = X.C313670CBe.LJ()
            if (r0 == 0) goto L5d
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.getOwnerUserIdString()
        L49:
            boolean r0 = r2.compareEqual(r1, r0)
            if (r0 != 0) goto L16
            java.lang.String r0 = r3.getInteractId()
            boolean r0 = r7.isSelfGuestByIId(r0)
            if (r0 == 0) goto L16
            r4.add(r3)
            goto L16
        L5d:
            r0 = r6
            goto L49
        L5f:
            r1 = r6
            goto L31
        L61:
            if (r8 != 0) goto L16
            com.bytedance.android.live.base.model.user.UserIdCompat$Companion r2 = com.bytedance.android.live.base.model.user.UserIdCompat.Companion
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r7.getPkLinkUserInfoCenter()
            if (r0 == 0) goto L85
            java.lang.String r1 = com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter.LJIIJ()
        L6f:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getUser()
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.getIdString()
        L79:
            boolean r0 = r2.compareEqual(r1, r0)
            if (r0 != 0) goto L16
            r4.add(r3)
            goto L16
        L83:
            r0 = r6
            goto L79
        L85:
            r1 = r6
            goto L6f
        L87:
            if (r0 == 0) goto L8c
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r0 = r0.e
            goto L10
        L8c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.PkAudienceLinkServiceImp.getSelfOnlineUserList(boolean):java.util.List");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public C060X createRevPkAudienceControlWidget(InterfaceC316240CLb interfaceC316240CLb, int i) {
        return new LinkPkInteractControlWidget(interfaceC316240CLb, i);
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void setRevGuestManagerData(C0CLP revRtcData, Object obj) {
        InterfaceC316240CLb interfaceC316240CLb;
        Intrinsics.checkNotNullParameter(revRtcData, "revRtcData");
        if (obj instanceof InterfaceC316240CLb) {
            interfaceC316240CLb = (InterfaceC316240CLb) obj;
        } else {
            interfaceC316240CLb = null;
        }
        C0CN7.LJJJJLI.getClass();
        C0CN7 c0cn7LIZ = C316580CMj.LIZ();
        if (c0cn7LIZ != null) {
            c0cn7LIZ.u5(revRtcData, interfaceC316240CLb);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isUserInInteractAudience(boolean z, IBaseUser iBaseUser) {
        IBaseUser user;
        String idString;
        List<LinkPlayerInfo> onlineUserListInInteractAudience = getOnlineUserListInInteractAudience(z);
        if (iBaseUser != null && !Lists.isEmpty(onlineUserListInInteractAudience) && onlineUserListInInteractAudience != null) {
            for (LinkPlayerInfo linkPlayerInfo : onlineUserListInInteractAudience) {
                if (linkPlayerInfo != null && linkPlayerInfo.getUser() != null && (user = linkPlayerInfo.getUser()) != null && (idString = user.getIdString()) != null && KtExtFunsKt.parseLong(idString) == KtExtFunsKt.parseLong(iBaseUser.getIdString())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void kickOut(String uid, String str, String reqFrom) {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean zIsTalkRoomAdmin = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();
        if (zBooleanValue) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ != null) {
                interfaceC316670CMsLIZ.kickOut(uid, str, reqFrom);
                return;
            }
            return;
        }
        if (!zIsTalkRoomAdmin) {
            return;
        }
        InterfaceC294550BZq.q2.getClass();
        InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
        if (interfaceC294550BZqLIZ == null) {
            return;
        }
        interfaceC294550BZqLIZ.kickOut(uid, str, reqFrom);
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void apply(int i, int i2, String fromSource, int i3) {
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ != null) {
            interfaceC316610CMmLIZ.LLLLZI(i, i2, fromSource, C0C8A.LIZ(i3));
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> data, long j, Map<Long, ? extends IRoomLinkerContentBridge> map) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ != null) {
            List<? extends AnchorLinkUser> listCastToRealModelList = ModelXCastToKt.castToRealModelList(data);
            if (map != null) {
                linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(entry.getKey(), ModelXCastToKt.getFlexOriginInstance((FlexModel) entry.getValue()));
                }
            } else {
                linkedHashMap = null;
            }
            interfaceC316610CMmLIZ.switchAudioByClient(z, listCastToRealModelList, j, linkedHashMap);
        }
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void invite(long j, String uid, String str, int i, long j2) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        InterfaceC316670CMs.r2.getClass();
        InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
        if (interfaceC316670CMsLIZ != null) {
            if (str2 == null) {
                str2 = "";
            }
            interfaceC316670CMsLIZ.invite(j, uid, str2, i, j2);
        }
    }
}
