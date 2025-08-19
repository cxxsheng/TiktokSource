package com.bytedance.android.live.livepkaudience.presenter;

import X.AbstractC293880BXb;
import X.C04YG;
import X.C0BXM;
import X.C1452920nnr;
import X.C1483850obk;
import X.C1484160ocF;
import X.C14NT;
import X.C1873907Fm;
import X.C20675715oe;
import X.C2359291HGy;
import X.C267220ASn;
import X.C274780Aj3;
import X.C297250BeC;
import X.InterfaceC1419010mvA;
import X.InterfaceC1485280oe3;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListSource;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.livepkaudience.base.PkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.TEMP_FIX_SHARE_CALLBACK;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S1110100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS60S0201000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class PkAudienceApplyListPresenter extends C0BXM {
    public final Room LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final String LJFF;

    @Override // X.C0BXM
    public final void LIZLLL() {
        Room room = this.LIZJ;
        if (room != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC1419010mvA) ((PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class)).getLinkWaitingList(room.getId(), 50L, "", WaitingListType.UNKNOWN.ordinal(), WaitingListSource.ANCHOR_PANEL.ordinal()).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, this, 35), 238), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 85), 238));
        }
    }

    @Override // X.C0BXM
    public final void LJ() {
        Room room = this.LIZJ;
        if (room != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC1419010mvA) ((PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class)).getInviteList(room.getId(), 1, "").as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 86), 238), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 87), 238));
        }
    }

    @Override // X.C0BXM
    public final void LJII() {
        if (this.LIZJ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC918970Zue) ((PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class)).getAnchorFriends(10L).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 89), 238), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 90), 238));
        }
    }

    @Override // X.C0BXM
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
            ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.LJIIJ(ILiveMiddlewareShareService.class);
            C1873907Fm c1873907Fm = new C1873907Fm(null);
            c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
            c1873907Fm.LIZIZ = activity;
            C1484160ocF c1484160ocFLIZ = c1873907Fm.LIZ();
            String str = this.LJFF;
            LiveShareType liveShareType = LiveShareType.SHARE_DIALOG;
            if (TEMP_FIX_SHARE_CALLBACK.INSTANCE.getValue().booleanValue()) {
                c14nt = new C14NT() { // from class: X.0BXF
                    public final /* synthetic */ int LIZIZ = 0;

                    @Override // X.C14NT
                    public final void LIZ(Throwable th) {
                    }

                    @Override // X.C14NT
                    public final boolean LIZJ(ShareParams shareParams) {
                        return false;
                    }

                    @Override // X.C14NT
                    public final void onSuccess(String platform, String shareType) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(platform, "platform");
                        Intrinsics.checkNotNullParameter(shareType, "shareType");
                        HashMap map = new HashMap();
                        Room room = this.LIZ.LIZJ;
                        if (room != null && room.isLiveTypeAudio()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            map.put("live_type", "voice_live");
                        } else {
                            map.put("live_type", "video_live");
                        }
                        if (this.LIZIZ == 0) {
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
                c14nt = new C1483850obk() { // from class: X.0BXG
                    public final /* synthetic */ int LIZIZ = 0;

                    @Override // X.C1483850obk, X.C14NT
                    public final void onSuccess(String platform, String shareType) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(platform, "platform");
                        Intrinsics.checkNotNullParameter(shareType, "shareType");
                        HashMap map = new HashMap();
                        Room room = this.LIZ.LIZJ;
                        if (room != null && room.isLiveTypeAudio()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            map.put("live_type", "voice_live");
                        } else {
                            map.put("live_type", "video_live");
                        }
                        if (this.LIZIZ == 0) {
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
            iLiveMiddlewareShareService.share(c1484160ocFLIZ, str, liveShareType, c14nt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkAudienceApplyListPresenter(Room room, AbstractC293880BXb view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = room;
        this.LIZLLL = true;
        this.LJFF = "PkAudienceApplyListPresenter";
    }

    public final void LJIIIZ(int i, Function1<? super Integer, Unit> onUpdateSuccess) {
        String str;
        Intrinsics.checkNotNullParameter(onUpdateSuccess, "onUpdateSuccess");
        Room room = this.LIZJ;
        if (room != null) {
            Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, 4));
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", 58);
            jSONObject.put("value", i);
            jSONArray.put(jSONObject);
            mapMutableMapOf.put("incremental_update", jSONArray);
            ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(room.getRoomId(), mapMutableMapOf).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS60S0201000_6(this, (PkAudienceApplyListPresenter) onUpdateSuccess, (Function1<? super Integer, Unit>) i, 2), 238), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 494), 238));
            if (i == 41) {
                str = "money_first";
            } else {
                str = "time_first";
            }
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("ordering_type", str));
            C297250BeC.LJIIJ(mapHashMapOf);
            C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), mapHashMapOf);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_apply_list_order_change_success", mapHashMapOf, C274780Aj3.class, Room.class);
        }
    }

    @Override // X.C0BXM
    public final void LJFF(int i, String reqSource, String cursor, long j, boolean z) {
        Intrinsics.checkNotNullParameter(reqSource, "reqSource");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (z) {
            this.LIZLLL = true;
        } else {
            ((AbstractC293880BXb) this.LIZIZ).xV(this.LIZLLL);
        }
        if (this.LIZLLL && !this.LJ) {
            this.LJ = true;
            Room room = this.LIZJ;
            if (room != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((InterfaceC1419010mvA) ((PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class)).getLinkWaitingList(room.getId(), j, cursor, i, WaitingListSource.ANCHOR_PANEL.ordinal()).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS1S1110100_5(jCurrentTimeMillis, this, z, reqSource, 0), 238), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 88), 238));
            }
        }
    }
}
