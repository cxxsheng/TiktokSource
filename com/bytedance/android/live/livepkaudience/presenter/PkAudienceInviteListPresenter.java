package com.bytedance.android.live.livepkaudience.presenter;

import X.C04YG;
import X.C0BXK;
import X.C0BXL;
import X.C0BXO;
import X.C0CNM;
import X.C1452920nnr;
import X.C1483850obk;
import X.C1484160ocF;
import X.C14NT;
import X.C1621630sBy;
import X.C1873907Fm;
import X.C20675715oe;
import X.C304860BqT;
import X.C316690CMu;
import X.InterfaceC1419010mvA;
import X.InterfaceC1485280oe3;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.base.PkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.TEMP_FIX_SHARE_CALLBACK;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS86S0400000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;

/* loaded from: classes52.dex */
public final class PkAudienceInviteListPresenter extends C0BXL {
    public final IRoom LIZJ;

    @Override // X.C0BXL
    public final void LJFF() {
        if (this.LIZJ != null) {
            ((InterfaceC918970Zue) ((PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class)).getAnchorFriends(10L).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 495), 239), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 496), 239));
        }
    }

    @Override // X.C0BXL
    public final void LJ(boolean z) {
        String strFa;
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PkAudienceApi pkAudienceApi = (PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class);
        long id = iRoom.getId();
        if (z) {
            C0CNM.w2.getClass();
            C0CNM c0cnmLIZ = C316690CMu.LIZ();
            if (c0cnmLIZ != null) {
                strFa = c0cnmLIZ.Fa();
            } else {
                strFa = null;
            }
        } else {
            strFa = "";
        }
        ((InterfaceC1419010mvA) pkAudienceApi.getInviteList(id, 1, strFa).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 93), 239), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 94), 239));
    }

    @Override // X.C0BXL
    public final void LJI(LinkPlayerInfo userInfo) {
        String idString;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        if (C304860BqT.LIZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119be3));
            return;
        }
        PkAudienceApi pkAudienceApi = (PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class);
        long id = iRoom.getId();
        IBaseUser user = userInfo.getUser();
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        ((InterfaceC1419010mvA) pkAudienceApi.inviteFriends(id, new JSONArray((Collection) CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(KtExtFunsKt.parseLong(idString)))).toString(), 0, 0L).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(userInfo, this, 57), 239), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 497), 239));
    }

    @Override // X.C0BXL
    public final void LJIIIIZZ(Activity activity) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        C14NT c14nt;
        RoomContext roomContextLIZLLL;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(this.LIZJ);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            c20675715oeBuildUponRoom.LIZJ(currentUser.getIdString());
            c20675715oeBuildUponRoom.LJIJJ = true;
            c20675715oeBuildUponRoom.LJJIJL = ShareScene.LIVE;
            if (this.LIZJ != null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null) {
                Intrinsics.checkNotNull(c20675715oeBuildUponRoom);
                C1452920nnr.LIZ(roomContextLIZLLL, c20675715oeBuildUponRoom);
            }
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
            C1873907Fm c1873907Fm = new C1873907Fm(null);
            c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
            c1873907Fm.LIZIZ = activity;
            C1484160ocF c1484160ocFLIZ = c1873907Fm.LIZ();
            LiveShareType liveShareType = LiveShareType.SHARE_DIALOG;
            if (TEMP_FIX_SHARE_CALLBACK.INSTANCE.getValue().booleanValue()) {
                c14nt = new C14NT() { // from class: X.0BXD
                    public final /* synthetic */ int LIZ = 1;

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
                        map.put("live_type", "video_live");
                        if (this.LIZ == 0) {
                            map.put("event_page", "apply_message_panel");
                        } else {
                            map.put("event_page", "invite_connection_panel");
                        }
                        C297250BeC.LJIIJ(map);
                        C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), map);
                        if (C0BXH.LIZ.getValue().booleanValue()) {
                            C2359291HGy.LIZLLL().sendLog("livesdk_share", map, LiveAdLog.inst(), C274780Aj3.class, Room.class);
                        } else {
                            C2359291HGy.LIZLLL().sendLog("livesdk_share", map, LiveAdLog.inst());
                        }
                    }
                };
            } else {
                c14nt = new C1483850obk() { // from class: X.0BXE
                    public final /* synthetic */ int LIZ = 1;

                    @Override // X.C1483850obk, X.C14NT
                    public final void onSuccess(String platform, String shareType) {
                        Intrinsics.checkNotNullParameter(platform, "platform");
                        Intrinsics.checkNotNullParameter(shareType, "shareType");
                        HashMap map = new HashMap();
                        map.put("live_type", "video_live");
                        if (this.LIZ == 0) {
                            map.put("event_page", "apply_message_panel");
                        } else {
                            map.put("event_page", "invite_connection_panel");
                        }
                        C297250BeC.LJIIJ(map);
                        C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), map);
                        if (C0BXH.LIZ.getValue().booleanValue()) {
                            C2359291HGy.LIZLLL().sendLog("livesdk_share", map, LiveAdLog.inst(), C274780Aj3.class, Room.class);
                        } else {
                            C2359291HGy.LIZLLL().sendLog("livesdk_share", map, LiveAdLog.inst());
                        }
                    }
                };
            }
            iLiveShareService.share(c1484160ocFLIZ, "PkAudienceInviteListPresenter", liveShareType, c14nt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkAudienceInviteListPresenter(Room room, C0BXO view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = room;
    }

    @Override // X.C0BXL
    public final void LIZLLL(boolean z, boolean z2) {
        byte b;
        String strFa;
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PkAudienceApi pkAudienceApi = (PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class);
        long id = iRoom.getId();
        if (z) {
            b = (byte) 3;
        } else {
            b = 2;
        }
        if (z2) {
            C0CNM.w2.getClass();
            C0CNM c0cnmLIZ = C316690CMu.LIZ();
            if (c0cnmLIZ != null) {
                strFa = c0cnmLIZ.Fa();
            } else {
                strFa = null;
            }
        } else {
            strFa = "";
        }
        ((InterfaceC1419010mvA) pkAudienceApi.getInviteList(id, b, strFa).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 91), 239), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 92), 239));
    }

    @Override // X.C0BXL
    public final void LJII(List friendList, C0BXK callback) {
        Intrinsics.checkNotNullParameter(friendList, "friendList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C304860BqT.LIZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119be3));
            return;
        }
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        if (!(friendList instanceof Collection) || !friendList.isEmpty()) {
            Iterator it = friendList.iterator();
            while (it.hasNext()) {
                if (((IMiddlewareHostSocial.InviteFriendsConfig.Friend) it.next()).isNormalUser()) {
                    ((InterfaceC1419010mvA) ((PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class)).inviteFriends(iRoom.getId(), new JSONArray((Collection) SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(friendList), AFLambdaS358S0000000_6.get$arr$(168)), new ALambdaS890S0100000_6(this, 498)))).toString(), 0, 0L).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS86S0400000_6(friendList, (List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>) callback, (Function2<? super List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, ? super IRoom, Unit>) iRoom, (IRoom) this, (PkAudienceInviteListPresenter) 3), 239), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, LivePhotoEditExperiments.DEFAULT), 239));
                    return;
                }
            }
        }
        callback.invoke(friendList, iRoom);
        C0BXO c0bxo = (C0BXO) this.LIZIZ;
        if (c0bxo != null) {
            c0bxo.AV(friendList);
        }
    }
}
