package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C0C7G;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1638690sdU;
import X.C1643770slg;
import X.C1644670sn8;
import X.C1645030sni;
import X.C1645320soB;
import X.C1645770sou;
import X.C1645800sox;
import X.C1647210srE;
import X.C1648290ssy;
import X.C1649250suW;
import X.C1650630swk;
import X.C17ZJ;
import X.C17ZK;
import X.C20936016pX;
import X.C658270Pl8;
import X.C960940b0L;
import X.InterfaceC1162204Zt;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC20938116ps;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GroupLiveReceiverService;
import com.bytedance.android.livesdk.gift.platform.business.effect.widget.VideoGiftWidgetV2;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftLogService extends C1645800sox {
    public static final /* synthetic */ int h = 0;
    public final InterfaceC1642330sjM d;
    public final IRoom e;
    public final C1645030sni f;
    public final CompositeDisposable g;

    @Override // X.C07VH
    public final void onStop() {
        ((LinkedHashMap) this.a).clear();
        this.g.clear();
    }

    public final void LJIIJJI() {
        float f;
        int i;
        int i2;
        InterfaceC1162204Zt<C960940b0L> interfaceC1162204ZtUl1;
        C960940b0L value;
        InterfaceC1162204Zt<C960940b0L> interfaceC1162204ZtUl12;
        C960940b0L value2;
        InterfaceC1162204Zt<C960940b0L> interfaceC1162204ZtUl13;
        C960940b0L value3;
        if (!this.d.isAnchor()) {
            return;
        }
        HashMap map = new HashMap();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtUl13 = giftContextLIZIZ.ul1()) != null && (value3 = interfaceC1162204ZtUl13.getValue()) != null) {
            f = value3.LIZ;
        } else {
            f = -1.0f;
        }
        map.put("deviceTemp", Float.valueOf(f));
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1162204ZtUl12 = giftContextLIZIZ2.ul1()) != null && (value2 = interfaceC1162204ZtUl12.getValue()) != null) {
            i = (int) value2.LIZIZ;
        } else {
            i = -1;
        }
        map.put("uiFps", Integer.valueOf(i));
        GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ3 != null && (interfaceC1162204ZtUl1 = giftContextLIZIZ3.ul1()) != null && (value = interfaceC1162204ZtUl1.getValue()) != null) {
            i2 = (int) value.LIZJ;
        } else {
            i2 = -1;
        }
        map.put("fps", Integer.valueOf(i2));
        map.put("giftQueueSizeSmall", Integer.valueOf(C1638690sdU.LIZ().LJFF()));
        map.put("giftQueueSizeBig", Integer.valueOf(VideoGiftWidgetV2.P.LJI()));
        map.put("platform", 1);
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), map);
        if (Intrinsics.areEqual(map.get("fps"), (Object) (-1))) {
            return;
        }
        RxUtilKt.LIZIZ(((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).reportRoomEvent(4, this.d.k6().getId(), 5, json).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(191), 231), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(192), 231), new Action() { // from class: X.0sjg
            @Override // io.reactivex.functions.Action
            public final void run() {
                Integer numValueOf;
                InterfaceC1162204Zt<C960940b0L> interfaceC1162204ZtUl14;
                C960940b0L value4;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportEvent response complete fps: ");
                GiftContext giftContextLIZIZ4 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ4 != null && (interfaceC1162204ZtUl14 = giftContextLIZIZ4.ul1()) != null && (value4 = interfaceC1162204ZtUl14.getValue()) != null) {
                    numValueOf = Integer.valueOf((int) value4.LIZIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("giftQueueSizeBig: ");
                sb.append(VideoGiftWidgetV2.P.LJI());
                ALogger.e("GiftLogService", StringBuilderCache.release(sb));
            }
        }), this.g);
    }

    public GiftLogService(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.d = roomDataService;
        this.e = roomDataService.k6();
        this.f = new C1645030sni();
        this.g = new CompositeDisposable();
    }

    public static String LJIIIIZZ(String str) {
        IRoom room;
        String anchorId;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null || (anchorId = room.getAnchorId()) == null || Intrinsics.areEqual(anchorId, str)) {
            return "anchor";
        }
        return "guest";
    }

    public final String LJIILIIL(ReceiverType receiverType, String str) {
        Object objLJFF;
        if (C1647210srE.LIZLLL(this.d.k6())) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GroupLiveReceiverService.class);
            } else {
                objLJFF = null;
            }
            GroupLiveReceiverService groupLiveReceiverService = (GroupLiveReceiverService) objLJFF;
            if (groupLiveReceiverService != null) {
                return groupLiveReceiverService.LJFF(str);
            }
            return "group_room_owner";
        }
        int i = C1645320soB.LIZ[receiverType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "undefined";
                    }
                    return "other_anchor";
                }
                return "audience";
            }
            return "guest";
        }
        return "anchor";
    }

    public final void LJIIIZ(long j, String activityName, Map map) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        if (!this.d.isAnchor()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("activity_name", activityName);
        linkedHashMap.put("effect_id", String.valueOf(j));
        linkedHashMap.put("anchor_id", this.d.k6().getAnchorId());
        linkedHashMap.put("room_id", String.valueOf(this.e.getId()));
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_top_piaoping_effect_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJIIJ(String beforeToUserId, String toUserId, boolean z, int i, IRoom iRoom, String sendGiftScene, List<? extends IBaseUser> currentReceiverList, ReceiverType receiverType, boolean z2, ChangeReceiverSource source, List<? extends IBaseUser> list) {
        String anchorId;
        LiveMode streamType;
        String str;
        String anchorId2;
        String str2;
        Object objLJFF;
        Object obj;
        Object objLJFF2;
        String str3;
        Object objLJFF3;
        Object objLJFF4;
        ReceiverType receiverTypeLJJIIJ;
        String str4;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(beforeToUserId, "beforeToUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(sendGiftScene, "sendGiftScene");
        Intrinsics.checkNotNullParameter(currentReceiverList, "currentReceiverList");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = null;
        if (iRoom != null) {
            anchorId = iRoom.getAnchorId();
        } else {
            anchorId = null;
        }
        Intrinsics.areEqual(toUserId, anchorId);
        if (list == null) {
            toUserId.toString();
            linkedHashMap.put("to_user_id", toUserId);
            linkedHashMap.put("to_user_type", LJIILIIL(receiverType, toUserId));
        }
        linkedHashMap.put("send_user_count", String.valueOf(i));
        linkedHashMap.put("send_gift_scene", sendGiftScene);
        linkedHashMap.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(C1648290ssy.LJFF()));
        if (iRoom != null) {
            streamType = iRoom.getStreamType();
        } else {
            streamType = null;
        }
        linkedHashMap.put("live_type", C0C7G.LIZ(streamType));
        linkedHashMap.put("function_type2", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getFunctionTypeForLog());
        if (list != null) {
            linkedHashMap.put("full_seats_cnt", String.valueOf(list.size()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentReceiverList, 10));
        Iterator<T> it = currentReceiverList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IBaseUserBase) it.next()).getIdString());
        }
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        if (this.d.isAnchor()) {
            str = "anchor";
        } else if (arrayList2.contains(idString)) {
            str = "guest";
        } else {
            str = "user";
        }
        linkedHashMap.put("user_type", str);
        String str5 = "";
        if (iRoom == null || (anchorId2 = iRoom.getAnchorId()) == null) {
            anchorId2 = "";
        }
        linkedHashMap.put("anchor_id", anchorId2);
        toUserId.toString();
        linkedHashMap.put("click_user_id", toUserId);
        int i2 = C1645320soB.LIZ[receiverType.ordinal()];
        String str6 = ProfileManager.VERSION;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 && i2 == 4) {
                    str2 = "3";
                } else {
                    str2 = ProfileManager.VERSION;
                }
            } else {
                str2 = "4";
            }
        } else {
            str2 = "2";
        }
        linkedHashMap.put("click_user_type", str2);
        String connectionType = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getConnectionType();
        if (connectionType != null) {
            str5 = connectionType;
        }
        linkedHashMap.put("connection_type", str5);
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
        } else {
            objLJFF = null;
        }
        C1649250suW c1649250suW = (C1649250suW) objLJFF;
        if (c1649250suW != null && (map = c1649250suW.j) != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("before_to_user_id", beforeToUserId);
        linkedHashMap.put("before_to_user_type", LJIIIIZZ(beforeToUserId));
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("if_changed", obj);
        if (!z) {
            str6 = "0";
        }
        linkedHashMap.put("if_before_full_seats", str6);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ, GroupLiveReceiverService.class);
        } else {
            objLJFF2 = null;
        }
        GroupLiveReceiverService groupLiveReceiverService = (GroupLiveReceiverService) objLJFF2;
        if (groupLiveReceiverService != null) {
            groupLiveReceiverService.LIZ(toUserId, null, linkedHashMap);
        }
        if (receiverType == ReceiverType.AllMic) {
            linkedHashMap.put("click_type", "choose_all");
        } else {
            linkedHashMap.put("click_type", "choose_one");
        }
        if (source == ChangeReceiverSource.ReceiverPanel) {
            str3 = "list";
        } else {
            str3 = "outer";
        }
        linkedHashMap.put("change_position", str3);
        GiftPanelScope giftPanelScopeLIZ2 = C17ZJ.LIZ();
        if (giftPanelScopeLIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF3 = ScopeManager.LJFF(giftPanelScopeLIZ2, C1645770sou.class);
        } else {
            objLJFF3 = null;
        }
        C1645770sou c1645770sou = (C1645770sou) objLJFF3;
        if (c1645770sou != null && (str4 = c1645770sou.y) != null) {
            linkedHashMap.put("gift_panel_session_id", str4);
        }
        GiftPanelScope giftPanelScopeLIZ3 = C17ZJ.LIZ();
        if (giftPanelScopeLIZ3 != null) {
            ScopeManager.LIZ.getClass();
            if (ScopeManager.LJFF(giftPanelScopeLIZ3, C1645770sou.class) != null) {
                linkedHashMap.put("gift_dialog_request_id", C1645770sou.LJIIZILJ());
            }
        }
        if (list != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (IBaseUser iBaseUser : list) {
                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ2 != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF4 = ScopeManager.LJFF(giftScopeLIZIZ2, GiftReceiverRepoService.class);
                } else {
                    objLJFF4 = null;
                }
                GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF4;
                if (giftReceiverRepoService == null || (receiverTypeLJJIIJ = giftReceiverRepoService.LJJIIJ(iBaseUser)) == null) {
                    receiverTypeLJJIIJ = ReceiverType.Anchor;
                }
                arrayList3.add(LJIILIIL(receiverTypeLJJIIJ, iBaseUser.getIdString()));
            }
            arrayList = arrayList3;
        }
        linkedHashMap.put("to_user_type_list", String.valueOf(arrayList));
        if (list != null) {
            linkedHashMap.put("to_user_id_list", list.toString());
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF5 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF5 != null) {
            ((InterfaceC20867216eR) objLJFF5).LLIZLLLIL("gift_show_change_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
