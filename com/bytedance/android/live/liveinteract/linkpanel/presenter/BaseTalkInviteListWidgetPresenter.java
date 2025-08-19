package com.bytedance.android.live.liveinteract.linkpanel.presenter;

import X.AbstractC293770BWq;
import X.AbstractC293780BWr;
import X.C0Q6W;
import X.C1452930nns;
import X.C1483850obk;
import X.C1484160ocF;
import X.C14NT;
import X.C1873907Fm;
import X.C20675715oe;
import X.C293700BWj;
import X.C309360Bxj;
import X.C310600Bzj;
import X.InterfaceC1419010mvA;
import X.InterfaceC1591810rPs;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.linkpanel.model.AudienceInviteSource;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS86S0400000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;

/* loaded from: classes52.dex */
public abstract class BaseTalkInviteListWidgetPresenter extends AbstractC293780BWr {
    public final IRoom LIZJ;

    @Override // X.AbstractC293780BWr
    public final void LJFF() {
        if (this.LIZJ != null) {
            ((InterfaceC918970Zue) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getAnchorFriends(10L).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 223), 106), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 224), 106));
        }
    }

    @Override // X.AbstractC293780BWr
    public final void LJ() {
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        if (C0Q6W.LJIIL()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getInviteList(iRoom.getId(), 1).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 29), 106), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 30), 106));
        } else {
            ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getAllList(iRoom.getId(), iRoom.getOwnerUserIdString(), KtExtFunsKt.parseLong(iRoom.getOwnerUserIdString()), 1, 1, false, "fetchInviteList").as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 221), 106), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 222), 106));
        }
    }

    @Override // X.AbstractC293780BWr
    public final void LIZLLL(boolean z) {
        byte b;
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
        long id = iRoom.getId();
        if (z) {
            b = (byte) 3;
        } else {
            b = 2;
        }
        ((InterfaceC1419010mvA) linkAnchorApi.getInviteList(id, b).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 27), 106), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 28), 106));
    }

    @Override // X.AbstractC293780BWr
    public final void LJII(Activity activity) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        C14NT c14nt;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(this.LIZJ);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
            c20675715oeBuildUponRoom.LIZJ(currentUser.getIdString());
            c20675715oeBuildUponRoom.LJIJJ = true;
            c20675715oeBuildUponRoom.LJJIJL = ShareScene.LIVE;
            IRoom iRoom = this.LIZJ;
            if (iRoom != null) {
                InterfaceC1591810rPs interfaceC1591810rPsLJIILJJIL = C309360Bxj.LJIILJJIL(Long.valueOf(iRoom.getId()), null);
                Intrinsics.checkNotNull(c20675715oeBuildUponRoom);
                C1452930nns.LIZ(interfaceC1591810rPsLJIILJJIL, c20675715oeBuildUponRoom);
            }
            ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.LJIIJ(ILiveMiddlewareShareService.class);
            C1873907Fm c1873907Fm = new C1873907Fm(null);
            c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
            c1873907Fm.LIZIZ = activity;
            C1484160ocF c1484160ocFLIZ = c1873907Fm.LIZ();
            LiveShareType liveShareType = LiveShareType.SHARE_DIALOG;
            if (((Boolean) C0Q6W.LLIILZL.getValue(null, C0Q6W.LIZ[116])).booleanValue()) {
                c14nt = new C14NT() { // from class: X.0BX8
                    public final /* synthetic */ int LIZIZ = 1;

                    @Override // X.C14NT
                    public final void LIZ(Throwable th) {
                    }

                    @Override // X.C14NT
                    public final boolean LIZJ(ShareParams shareParams) {
                        return false;
                    }

                    @Override // X.C14NT
                    public final void onSuccess(String platform, String shareType) {
                        Intrinsics.checkNotNullParameter(platform, "platform");
                        Intrinsics.checkNotNullParameter(shareType, "shareType");
                        HashMap map = new HashMap();
                        this.LIZ.getClass();
                        map.put("live_type", "voice_live");
                        if (this.LIZIZ == 0) {
                            map.put("event_page", "apply_message_panel");
                        } else {
                            map.put("event_page", "invite_connection_panel");
                        }
                        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, map);
                        if (C0Q6X.LIZLLL()) {
                            MiddlewareLiveLogger.inst().sendLog("livesdk_share", map, LiveAdLog.inst(), C274780Aj3.class, Room.class);
                        } else {
                            MiddlewareLiveLogger.inst().sendLog("livesdk_share", map, LiveAdLog.inst());
                        }
                    }
                };
            } else {
                c14nt = new C1483850obk() { // from class: X.0BX9
                    public final /* synthetic */ int LIZIZ = 1;

                    @Override // X.C1483850obk, X.C14NT
                    public final void onSuccess(String platform, String shareType) {
                        Intrinsics.checkNotNullParameter(platform, "platform");
                        Intrinsics.checkNotNullParameter(shareType, "shareType");
                        HashMap map = new HashMap();
                        this.LIZ.getClass();
                        map.put("live_type", "voice_live");
                        if (this.LIZIZ == 0) {
                            map.put("event_page", "apply_message_panel");
                        } else {
                            map.put("event_page", "invite_connection_panel");
                        }
                        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, map);
                        if (C0Q6X.LIZLLL()) {
                            MiddlewareLiveLogger.inst().sendLog("livesdk_share", map, LiveAdLog.inst(), C274780Aj3.class, Room.class);
                        } else {
                            MiddlewareLiveLogger.inst().sendLog("livesdk_share", map, LiveAdLog.inst());
                        }
                    }
                };
            }
            iLiveMiddlewareShareService.share(c1484160ocFLIZ, "BaseTalkInviteListPresenter", liveShareType, c14nt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTalkInviteListWidgetPresenter(IRoom iRoom, AbstractC293770BWq view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = iRoom;
    }

    @Override // X.AbstractC293780BWr
    public final void LJI(int i, List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> friendList, Function2<? super List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, ? super IRoom, Unit> callback) {
        Intrinsics.checkNotNullParameter(friendList, "friendList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        int value = 0;
        if (!(friendList instanceof Collection) || !friendList.isEmpty()) {
            Iterator<T> it = friendList.iterator();
            while (it.hasNext()) {
                if (((IMiddlewareHostSocial.InviteFriendsConfig.Friend) it.next()).isNormalUser()) {
                    C293700BWj.LIZ("panel_friends");
                    if (C0Q6W.LJJJLIIL() && C310600Bzj.LIZ()) {
                        value = AudienceInviteSource.REALTIME_CHORUS.getValue();
                    }
                    ((InterfaceC918970Zue) ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).invite(iRoom.getId(), null, null, new JSONArray((Collection) SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(friendList), AFLambdaS358S0000000_6.get$arr$(65)), new ALambdaS890S0100000_6(this, 225)))).toString(), new JSONArray((Collection) SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(friendList), AFLambdaS358S0000000_6.get$arr$(66)), new ALambdaS890S0100000_6(this, 226)))).toString(), 0, i, 0, 0, 0L, value).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS86S0400000_6((List) friendList, (List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>) callback, (Function2<? super List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, ? super IRoom, Unit>) iRoom, (IRoom) this, (BaseTalkInviteListWidgetPresenter) 2), 106), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 228), 106));
                    return;
                }
            }
        }
        callback.invoke(friendList, iRoom);
        AbstractC293770BWq abstractC293770BWq = (AbstractC293770BWq) this.LIZIZ;
        if (abstractC293770BWq != null) {
            abstractC293770BWq.Kg(friendList, null);
        }
    }
}
