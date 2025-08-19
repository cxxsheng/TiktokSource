package com.bytedance.android.live.liveinteract.linkpanel.list;

import X.C0BTH;
import X.C0BY3;
import X.C0BY4;
import X.C0C58;
import X.C0Q6W;
import X.C12M5;
import X.C1452930nns;
import X.C1483850obk;
import X.C1484160ocF;
import X.C14NT;
import X.C1873907Fm;
import X.C20675715oe;
import X.C274780Aj3;
import X.C289910BHu;
import X.C295180Bar;
import X.C309360Bxj;
import X.InterfaceC1419010mvA;
import X.InterfaceC1591810rPs;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListSource;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1120000_6;
import kotlin.jvm.internal.ALambdaS0S1120100_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS60S0201000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public abstract class BaseTalkApplyListPresenter extends C0BY3 {
    public final IRoom LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final String LJI;
    public Pair<Integer, Integer> LJII;

    @Override // X.C0BY3
    public final Pair<Integer, Integer> LJIIIZ() {
        return this.LJII;
    }

    @Override // X.C0BY3
    public final void LJIIIIZZ() {
        if (this.LIZJ != null) {
            ((InterfaceC918970Zue) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getAnchorFriends(10L).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 218), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 219), 104));
        }
    }

    @Override // X.C0BY3
    public final void LIZLLL() {
        IRoom iRoom = this.LIZJ;
        if (iRoom != null) {
            if (!C0Q6W.LJIIL() && !C0Q6W.LJIIZILJ()) {
                ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getAllList(iRoom.getId(), iRoom.getOwnerUserIdString(), KtExtFunsKt.parseLong(iRoom.getOwnerUserIdString()), 1, 0, false, "linkCheckApply").as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 212), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 213), 104));
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getLinkWaitingList(iRoom.getId(), 50L, "", WaitingListType.UNKNOWN.ordinal(), WaitingListSource.ANCHOR_PANEL.ordinal()).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 21), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 22), 104));
            }
        }
    }

    @Override // X.C0BY3
    public final void LJ() {
        IRoom iRoom = this.LIZJ;
        if (iRoom != null) {
            if (C0Q6W.LJIIL()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getInviteList(iRoom.getId(), 1).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 23), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 24), 104));
            } else {
                ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getAllList(iRoom.getId(), iRoom.getOwnerUserIdString(), KtExtFunsKt.parseLong(iRoom.getOwnerUserIdString()), 1, 1, false, "linkCheckInvite").as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 214), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 215), 104));
            }
        }
    }

    @Override // X.C0BY3
    public final void LJFF(long j) {
        ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).closePaidLinkGuide(j).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 216), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 217), 104));
    }

    @Override // X.C0BY3
    public final void LJIIJ(Activity activity) {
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
            String str = this.LJI;
            LiveShareType liveShareType = LiveShareType.SHARE_DIALOG;
            if (((Boolean) C0Q6W.LLIILZL.getValue(null, C0Q6W.LIZ[116])).booleanValue()) {
                c14nt = new C14NT() { // from class: X.0BXB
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
                        boolean zIsLiveTypeAudio;
                        Intrinsics.checkNotNullParameter(platform, "platform");
                        Intrinsics.checkNotNullParameter(shareType, "shareType");
                        HashMap map = new HashMap();
                        IRoom iRoom2 = this.LIZ.LIZJ;
                        if (iRoom2 != null) {
                            zIsLiveTypeAudio = iRoom2.isLiveTypeAudio();
                        } else {
                            zIsLiveTypeAudio = false;
                        }
                        if (zIsLiveTypeAudio) {
                            map.put("live_type", "voice_live");
                        } else {
                            map.put("live_type", "video_live");
                        }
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
                c14nt = new C1483850obk() { // from class: X.0BXC
                    public final /* synthetic */ int LIZIZ = 0;

                    @Override // X.C1483850obk, X.C14NT
                    public final void onSuccess(String platform, String shareType) {
                        boolean zIsLiveTypeAudio;
                        Intrinsics.checkNotNullParameter(platform, "platform");
                        Intrinsics.checkNotNullParameter(shareType, "shareType");
                        HashMap map = new HashMap();
                        IRoom iRoom2 = this.LIZ.LIZJ;
                        if (iRoom2 != null) {
                            zIsLiveTypeAudio = iRoom2.isLiveTypeAudio();
                        } else {
                            zIsLiveTypeAudio = false;
                        }
                        if (zIsLiveTypeAudio) {
                            map.put("live_type", "voice_live");
                        } else {
                            map.put("live_type", "video_live");
                        }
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
            iLiveMiddlewareShareService.share(c1484160ocFLIZ, str, liveShareType, c14nt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTalkApplyListPresenter(IRoom iRoom, C0BY4 view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = iRoom;
        this.LJ = true;
        this.LJI = "BaseTalkApplyListPresenter";
        this.LJII = new Pair<>(0, 0);
    }

    @Override // X.C0BY3
    public final void LJIIJJI(int i, Function1<? super Integer, Unit> onUpdateSuccess) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(onUpdateSuccess, "onUpdateSuccess");
        IRoom iRoom = this.LIZJ;
        if (iRoom != null) {
            Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, 4));
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", 58);
            jSONObject.put("value", i);
            jSONArray.put(jSONObject);
            mapMutableMapOf.put("incremental_update", jSONArray);
            ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(iRoom.getRoomId(), mapMutableMapOf).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS60S0201000_6(this, (BaseTalkApplyListPresenter) onUpdateSuccess, (Function1<? super Integer, Unit>) i, 1), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 220), 104));
            if (i != 41) {
                if (i != 42) {
                    str = "time_first";
                } else {
                    str = "complex_value";
                }
            } else {
                str = "money_first";
            }
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("ordering_type", str));
            C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, mapHashMapOf);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_apply_list_order_change_success", mapHashMapOf, C274780Aj3.class, IRoom.class);
        }
    }

    public final void LJIIL(boolean z, C12M5<IWaitingListResponse> response, String reqSource, boolean z2) {
        ArrayList<ILinkPlayerInfoBridge> arrayListLJJJ;
        int size;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(reqSource, "reqSource");
        long modifyTimeInNano = 0;
        ArrayList<ILinkPlayerInfoBridge> arrayListLJJJ2 = null;
        if (!z) {
            List<IWaitingListUser> mWaitingUserInfo = response.LIZJ.getMWaitingUserInfo();
            if (mWaitingUserInfo != null) {
                arrayListLJJJ = LinkPanelUtilKt.LJJJ(mWaitingUserInfo);
            } else {
                arrayListLJJJ = null;
            }
            List listLIZ = KotlinTypeUtilsKt.LIZ(arrayListLJJJ);
            if (listLIZ != null && (size = listLIZ.size()) > 0) {
                modifyTimeInNano = ((ILinkPlayerInfoBridge) listLIZ.get(size - 1)).getModifyTimeInNano();
            }
        }
        this.LIZLLL = modifyTimeInNano;
        IWaitingListResponse iWaitingListResponse = response.LIZJ;
        C0C58.LJIIL().LJJJIL = iWaitingListResponse.getNow();
        this.LJ = iWaitingListResponse.getHasMore();
        if (iWaitingListResponse.getSortStrategy() != 71 && iWaitingListResponse.getSortStrategy() != 41) {
            if (iWaitingListResponse.getSortStrategy() == 42) {
                PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, 42);
            } else {
                PluginProperty<Integer> pluginProperty2 = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, 40);
            }
        } else {
            PluginProperty<Integer> pluginProperty3 = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, 41);
        }
        this.LJII = new Pair<>(Integer.valueOf((int) iWaitingListResponse.getNormalListTotalCount()), Integer.valueOf((int) iWaitingListResponse.getPaidListTotalCount()));
        C0BY4 c0by4 = (C0BY4) this.LIZIZ;
        if (c0by4 != null) {
            List<IWaitingListUser> mWaitingUserInfo2 = iWaitingListResponse.getMWaitingUserInfo();
            if (mWaitingUserInfo2 != null) {
                arrayListLJJJ2 = LinkPanelUtilKt.LJJJ(mWaitingUserInfo2);
            }
            List<? extends ILinkPlayerInfoBridge> listLIZ2 = KotlinTypeUtilsKt.LIZ(arrayListLJJJ2);
            if (listLIZ2 == null) {
                listLIZ2 = new ArrayList<>();
            }
            long totalCount = iWaitingListResponse.getTotalCount();
            boolean z3 = this.LJ;
            String nextCursor = iWaitingListResponse.getNextCursor();
            if (nextCursor == null) {
                nextCursor = "";
            }
            c0by4.th(listLIZ2, totalCount, z3, nextCursor, reqSource, iWaitingListResponse.getShowPaidLinkGuide(), iWaitingListResponse.getWaitingListType(), iWaitingListResponse.getShowPaidListTab(), z2);
        }
        C0BY4 c0by42 = (C0BY4) this.LIZIZ;
        if (c0by42 != null) {
            c0by42.Ig(iWaitingListResponse.getHasPreApply());
        }
    }

    @Override // X.C0BY3
    public final void LJI(String reqSource, int i, boolean z, boolean z2, String cursor, long j) {
        Intrinsics.checkNotNullParameter(reqSource, "reqSource");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (z) {
            this.LJ = true;
        } else {
            ((C0BY4) this.LIZIZ).Jg(this.LJ);
        }
        if (z2) {
            this.LJFF = false;
        }
        if (this.LJ && !this.LJFF) {
            this.LJFF = true;
            IRoom iRoom = this.LIZJ;
            if (iRoom != null) {
                if (!C0Q6W.LJIIL() && !C0Q6W.LJIIZILJ()) {
                    ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getPageList(iRoom.getId(), KtExtFunsKt.parseLong(iRoom.getOwnerUserIdString()), iRoom.getOwnerUserIdString(), 1, 0, j, true, "", this.LIZLLL, cursor, reqSource).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS0S1120000_6(this, z, reqSource, z2, 1), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, iRoom, 26), 104));
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getLinkWaitingList(iRoom.getId(), j, cursor, i, WaitingListSource.ANCHOR_PANEL.ordinal()).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS0S1120100_6(jCurrentTimeMillis, this, z, reqSource, z2, 1), 104), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(this, jCurrentTimeMillis, iRoom, 3), 104));
                }
            }
        }
    }
}
