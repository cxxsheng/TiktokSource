package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GroupLiveReceiverService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.sort.GiftStickerSortService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645770sou extends C1645800sox {
    public static final /* synthetic */ int z = 0;
    public final Bundle d;
    public final DataCenter e;
    public final GiftLogService f;
    public final InterfaceC1642330sjM g;
    public final C1649250suW h;
    public final GiftReceiverRepoService i;
    public final C1647370srU j;
    public final PropListService k;
    public final GiftDataStorageService l;

    /* renamed from: m, reason: collision with root package name */
    public final C1635830sYs f3532m;
    public final GiftListSortDataStore n;
    public final GroupLiveReceiverService o;
    public final C1643550slK p;
    public final GiftStickerSortService q;
    public final IRoom r;
    public final int[] s;

    /* renamed from: t, reason: collision with root package name */
    public long f3533t;
    public C1645690som u;
    public int v;
    public boolean w;
    public int x;
    public final String y;

    public final int LJIL() {
        return this.v;
    }

    public static String LJIILL() {
        return ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
    }

    public static String LJIIZILJ() {
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        String value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
            return "";
        }
        return value;
    }

    public final String LJIILLIIL() {
        String connectionType = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getConnectionType();
        if (connectionType == null) {
            return "";
        }
        return connectionType;
    }

    public final boolean LJIJI() {
        return TextUtils.equals(this.g.k6().getAnchorId(), this.g.m51().getUserId());
    }

    public final void LJJJ() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (LJIJI()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_anchor", str);
        LJJLI("livesdk_gift_recommend_to_find_chain_click", linkedHashMap, true);
    }

    public final void LJJJJL() {
        LJJLI("livesdk_prop_record_entrance_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_type", "panel")), true);
    }

    @Override // X.C1645800sox, X.C07VH
    public final void onStart() {
        this.f3533t = System.currentTimeMillis();
        C1645030sni c1645030sni = this.f.f;
        c1645030sni.LIZ = 0L;
        c1645030sni.LIZIZ = 0L;
        c1645030sni.LIZJ = 0L;
        c1645030sni.LIZLLL = 0L;
        c1645030sni.LJ = 0L;
        super.onStart();
    }

    public final boolean LJJIFFI() {
        IMainRoomOthersData others;
        IGroupLiveData groupLiveData;
        IMainRoom iMainRoom = (IMainRoom) this.g.k6().castToOrNull(IMainRoom.class);
        if (iMainRoom != null && (others = iMainRoom.getOthers()) != null && (groupLiveData = others.getGroupLiveData()) != null) {
            return groupLiveData.mo323isGroupLive();
        }
        return false;
    }

    @Override // X.C07VH
    public final void onStop() {
        boolean z2;
        String str;
        String string;
        Bundle value;
        long j = this.f3533t;
        HashMap map = new HashMap(1);
        map.put("stay_duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
        LIZJ(map);
        LIZ(map);
        map.put("tab_leave_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ()));
        if (GiftUtilsKt.LJIILL()) {
            LJJLI("tab_live", map, true);
        } else {
            LJJLI("livesdk_tab_leave", map, true);
        }
        GiftDataStorageService giftDataStorageService = this.l;
        int i = giftDataStorageService.c;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i2 = giftDataStorageService.b;
        int i3 = this.x;
        Pair[] pairArr = new Pair[5];
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("send_gift", str);
        pairArr[1] = TuplesKt.to("send_money", String.valueOf(i2));
        pairArr[2] = TuplesKt.to("send_cnt", String.valueOf(i));
        pairArr[3] = TuplesKt.to("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        pairArr[4] = TuplesKt.to("refresh_count", String.valueOf(i3));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (value = giftContextLIZIZ.nl1().getValue()) != null) {
            string = value.getString("gift_show_from");
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            if (!Intrinsics.areEqual("hourly", string) && !Intrinsics.areEqual("regional", string)) {
                if (Intrinsics.areEqual("bottom_tab", string)) {
                    linkedHashMap.put("gift_show_from", "icon");
                } else if (string != null) {
                    linkedHashMap.put("gift_show_from", string);
                }
            } else {
                linkedHashMap.put("gift_show_from", "hour_rank");
            }
        } else {
            linkedHashMap.put("gift_show_from", C1645650soi.LIZ);
        }
        linkedHashMap.put("send_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_send_gift_end", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            ((LinkedHashMap) this.a).clear();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJJLIIIJ(int i) {
        this.v = i;
    }

    public static List LJIJ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) ((PluginInfo) it.next()).getPluginId()));
            }
        }
        return arrayList;
    }

    public final String LJJ(String str) {
        String anchorId = this.g.k6().getAnchorId();
        if (anchorId == null) {
            anchorId = "";
        }
        if (Intrinsics.areEqual(str, anchorId)) {
            return "2";
        }
        if (this.i.LJJIFFI(4, str)) {
            return "3";
        }
        if (this.i.LJJIFFI(2, str)) {
            return "4";
        }
        this.i.LJJIFFI(1024, str);
        return ProfileManager.VERSION;
    }

    public final String LJJI(List<String> list) {
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        if (this.g.isAnchor()) {
            return "anchor";
        }
        if (((ArrayList) list).contains(idString)) {
            return "guest";
        }
        return "user";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(java.util.Map r4) {
        /*
            java.lang.String r0 = "tab_name"
            java.lang.Object r1 = r4.get(r0)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String r0 = "粉丝团"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L73
            X.0rzn r0 = X.C1635900sYz.LIZJ()
            r3 = 0
            if (r0 == 0) goto L7a
            X.04Zt r0 = r0.getProfile()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r0.getValue()
            X.17X2 r0 = (X.C17X2) r0
            if (r0 == 0) goto L7a
            X.17X1 r2 = r0.LIZ
            if (r2 == 0) goto L7b
            int r0 = r2.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2f:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "fans_level"
            r4.put(r0, r1)
            if (r2 == 0) goto L78
            X.17Wz r0 = r2.LIZJ
            if (r0 == 0) goto L78
            com.bytedance.android.live.profit.fansclub.FansClubUserStatus r0 = r0.LIZ
            if (r0 == 0) goto L78
            int r0 = r0.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L4a:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "fans_status"
            r4.put(r0, r1)
            if (r2 == 0) goto L74
            X.17X0 r2 = r2.LJ
            if (r2 == 0) goto L75
            java.lang.String r1 = r2.LIZIZ()
        L5d:
            java.lang.String r0 = "star_status"
            r4.put(r0, r1)
            if (r2 == 0) goto L6a
            long r0 = r2.LIZLLL
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L6a:
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "star_expire_date"
            r4.put(r0, r1)
        L73:
            return
        L74:
            r2 = r3
        L75:
            java.lang.String r1 = "nonactivated"
            goto L5d
        L78:
            r0 = r3
            goto L4a
        L7a:
            r2 = r3
        L7b:
            r0 = r3
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645770sou.LJIIJJI(java.util.Map):void");
    }

    public final void LJIIIZ(Map<String, String> map) {
        String string;
        String anchorId = this.r.getAnchorId();
        Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
        map.put("anchor_id", anchorId);
        map.put("room_id", String.valueOf(this.r.getId()));
        map.put("user_id", this.g.m51().getIdString());
        map.put("gift_dialog_request_id", LJIIZILJ());
        map.put("gift_panel_session_id", this.y);
        LJIIJ(map);
        Bundle bundle = this.d;
        if (bundle != null && (string = bundle.getString("gift_source")) != null) {
            map.put("gift_source", string);
        }
        LJIIJJI(map);
    }

    public final void LJIIJ(Map<String, String> paramMap) {
        String string;
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        Bundle bundle = this.d;
        if (bundle != null) {
            string = bundle.getString("gift_show_from");
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            if (!Intrinsics.areEqual("hourly", string) && !Intrinsics.areEqual("regional", string)) {
                if (Intrinsics.areEqual("bottom_tab", string)) {
                    paramMap.put("gift_show_from", "icon");
                    return;
                } else {
                    if (string == null) {
                        return;
                    }
                    paramMap.put("gift_show_from", string);
                    return;
                }
            }
            paramMap.put("gift_show_from", "hour_rank");
            return;
        }
        paramMap.put("gift_show_from", "default");
    }

    public final void LJIILIIL(Map<String, String> map) {
        InterfaceC20938116ps interfaceC20938116ps = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
        map.put("live_type", interfaceC20938116ps.getLiveTypeForLog());
        map.put("function_type", interfaceC20938116ps.getCurrentFunctionType());
        map.put("function_type2", interfaceC20938116ps.getFunctionTypeForLog());
        List<IBaseUser> list = this.i.LJII().LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((IBaseUserBase) it.next()).getIdString());
        }
        map.put("user_type", LJJI(arrayList));
    }

    public final void LJJJJZI(long j) {
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("is_anchor", String.valueOf(this.g.isAnchor() ? 1 : 0)), TuplesKt.to("selected_gift_id", String.valueOf(j))));
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.DRAWER_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_anchor_close_face_gift_effects_remind_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static Map LJIJJ(int i, long j) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_id", String.valueOf(j));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "";
                } else {
                    str = "unlocked";
                }
            } else {
                str = "process";
            }
        } else {
            str = "locked";
        }
        linkedHashMap.put("mission_type", str);
        return linkedHashMap;
    }

    public final void LJJIJIIJIL(int i, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (C1646760sqV.LIZLLL()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("user_id", userId);
        map.put("fansclub_status", String.valueOf(i));
        LJJLI("gift_panel_fans_club_bar_show", map, true);
    }

    public final String LJJLIIIJILLIZJL(IBaseUser iBaseUser, ReceiverType receiverType) {
        if (C1647210srE.LIZLLL(this.g.k6())) {
            return this.o.LJFF(iBaseUser.getIdString());
        }
        int i = C1645810soy.LIZ[receiverType.ordinal()];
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

    public static void LJJL(String str, Map map) {
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.RECOMMEND_SOURCE_LOG);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final C1645790sow LJIILJJIL(int i, boolean z2) {
        Bundle value;
        boolean z3;
        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
        String strLJIILL = LJIILL();
        HashMap<String, String> mapLJIIJJI = C1649330sue.LJIIJJI();
        String strA1 = ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i);
        String strChangeMode2String = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ());
        String strLJIILLIIL = LJIILLIIL();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        Object objLJFF = null;
        if (giftContextLIZIZ != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) != null) {
            value = interfaceC1162704ZyNl1.getValue();
        } else {
            value = null;
        }
        HashMap<String, String> mapFz = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).fz();
        boolean zLIZLLL = C1646480sq3.LIZLLL(i);
        GiftManagerKt.LIZ.getClass();
        Map mapLJIIJJI2 = GiftManagerKt.LJIIJJI();
        InterfaceC1647860ssH interfaceC1647860ssH = (InterfaceC1647860ssH) C1644670sn8.LIZ().LIZLLL(InterfaceC1647860ssH.class);
        String strLJJ = LJJ(this.h.h.getIdString());
        boolean z4 = true;
        if (this.j.LJII().size() > 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GroupLiveReceiverService.class);
        }
        GroupLiveReceiverService groupLiveReceiverService = (GroupLiveReceiverService) objLJFF;
        if (groupLiveReceiverService == null || !groupLiveReceiverService.LJII()) {
            z4 = false;
        }
        return new C1645790sow(strLJIILL, mapLJIIJJI, strA1, strChangeMode2String, strLJIILLIIL, value, mapFz, zLIZLLL, mapLJIIJJI2, interfaceC1647860ssH, strLJJ, z3, z4, LJJLIIIJILLIZJL(this.h.h, this.i.LJJIIJ(this.h.h)), z2);
    }

    public final void LJJIIJZLJL(int i, String buttonType) {
        String str;
        Object objLJFF;
        Object objLJFF2;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("tab_location", String.valueOf(i + 1));
        pairArr[1] = TuplesKt.to("gift_panel_session_id", this.y);
        pairArr[2] = TuplesKt.to("button_type", buttonType);
        if (this.g.isAnchor()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_anchor", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LJIIIZ(mapMutableMapOf);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1643550slK.class);
        } else {
            objLJFF = null;
        }
        C1643550slK c1643550slK = (C1643550slK) objLJFF;
        if (c1643550slK != null && (strLIZJ = c1643550slK.LIZJ()) != null) {
            mapMutableMapOf.put("room_live_scene", strLIZJ);
        }
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, GroupLiveReceiverService.class);
        } else {
            objLJFF2 = null;
        }
        GroupLiveReceiverService groupLiveReceiverService = (GroupLiveReceiverService) objLJFF2;
        if (groupLiveReceiverService != null) {
            String idString = this.h.h.getIdString();
            if (idString == null) {
                idString = "";
            }
            groupLiveReceiverService.LIZ(idString, null, mapMutableMapOf);
        }
        LJJLI("livesdk_gift_frequently_used_panel_click", mapMutableMapOf, true);
    }

    public final void LJJLI(final String str, final Map<String, String> map, boolean z2) {
        LJIIIZ(map);
        if (!z2) {
            LJJL(str, map);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GiftPanelLogService_sendPanelLog");
        transmitHandler.post(new Runnable() { // from class: X.0soz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1645770sou c1645770sou = this.a;
                String str2 = str;
                Map<String, String> map2 = map;
                c1645770sou.getClass();
                C1645770sou.LJJL(str2, map2);
            }
        });
    }

    public final void LJJIJIIJI(int i, String userId, String isVS) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(isVS, "isVS");
        if (C1646760sqV.LIZLLL()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("user_id", userId);
        map.put("is_vs", isVS);
        map.put("fansclub_status", String.valueOf(i));
        LJJLI("gift_panel_fans_club_bar_click", map, true);
    }

    public final void LJJJJLI(int i, long j, Map<String, String> map) {
        String str;
        HashMap map2 = new HashMap();
        map2.put("diamond_balance", String.valueOf(j));
        LJIIIZ(map2);
        if (map != null) {
            map2.putAll(map);
        }
        if (i == 1) {
            str = "livesdk_gift_panel_recharge_entrance_click";
        } else {
            str = "livesdk_gift_panel_recharge_entrance_show";
        }
        LJJLI(str, map2, true);
    }

    public final void LJJJJI(int i, int i2, Map<String, String> map) {
        String strLJIILL = LJIILL();
        strLJIILL.toString();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("user_id", strLJIILL), TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i2)));
        if (C1646480sq3.LIZLLL(i2)) {
            mapMutableMapOf.put("order_type", C1646480sq3.LIZ(i));
        }
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        LJJLI("livesdk_gift_order_click", mapMutableMapOf, true);
    }

    public final void LJJJZ(boolean z2, long j, Map map) {
        String string;
        IGift gift;
        if (z2) {
            map.put("is_prop", "2");
            map.put("gift_id", String.valueOf(j));
            return;
        }
        map.put("is_prop", ProfileManager.VERSION);
        IProp iPropLIZJ = this.k.LIZJ(Long.valueOf(j));
        if (iPropLIZJ == null || (gift = iPropLIZJ.getGift()) == null || (string = Long.valueOf(gift.getId()).toString()) == null) {
            string = "0";
        }
        map.put("gift_id", string);
        map.put("prop_id", String.valueOf(j));
        if (iPropLIZJ == null || iPropLIZJ.getPropType() != 5) {
            return;
        }
        map.put("recharge_vou_type", "cashback_coupon");
    }

    public final void LJJII(int i, int i2, String counterArea) {
        Intrinsics.checkNotNullParameter(counterArea, "counterArea");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        String idStr = this.r.getIdStr();
        idStr.toString();
        c1148680ft9.LIZ("room_id", idStr);
        String anchorId = this.r.getAnchorId();
        if (anchorId == null) {
            anchorId = "";
        }
        c1148680ft9.LIZ("anchor_id", anchorId);
        c1148680ft9.LIZ("gift_area", counterArea);
        c1148680ft9.LIZ("gift_cnt", String.valueOf(i));
        c1148680ft9.LIZ("gift_area_rank", String.valueOf(i2));
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_area_more_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJJIIZ(int i, int i2, String giftAreaName) {
        Intrinsics.checkNotNullParameter(giftAreaName, "giftAreaName");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        String idStr = this.r.getIdStr();
        idStr.toString();
        c1148680ft9.LIZ("room_id", idStr);
        String anchorId = this.r.getAnchorId();
        if (anchorId == null) {
            anchorId = "";
        }
        c1148680ft9.LIZ("anchor_id", anchorId);
        c1148680ft9.LIZ("user_id", LJIILL());
        c1148680ft9.LIZ("gift_area", giftAreaName);
        c1148680ft9.LIZ("gift_cnt", String.valueOf(i));
        c1148680ft9.LIZ("gift_area_rank", String.valueOf(i2));
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_area_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJJJJJ(int i, String toUserId, Map map) {
        Object objLJFF;
        int iLIZIZ;
        String str;
        String str2;
        Object objLJFF2;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1647430sra.class);
        } else {
            objLJFF = null;
        }
        C1647430sra c1647430sra = (C1647430sra) objLJFF;
        if (c1647430sra != null) {
            iLIZIZ = c1647430sra.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        if (Intrinsics.areEqual(toUserId, this.r.getAnchorId())) {
            str = "anchor";
        } else {
            str = "guest";
        }
        String strChangeMode2String = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(iLIZIZ);
        HashMap map2 = new HashMap();
        map2.put("to_user_id", toUserId);
        map2.put("send_user_count", String.valueOf(i));
        map2.put("send_gift_scene", strChangeMode2String);
        map2.put("to_user_type", str);
        map2.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(C1648290ssy.LJFF()));
        if (!this.i.LJIIIZ(1024).LIZ.isEmpty()) {
            str2 = "shortcut";
        } else {
            str2 = "no_shortcut";
        }
        map2.put("entrance_type", str2);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ, GroupLiveReceiverService.class);
        } else {
            objLJFF2 = null;
        }
        GroupLiveReceiverService groupLiveReceiverService = (GroupLiveReceiverService) objLJFF2;
        if (groupLiveReceiverService != null) {
            groupLiveReceiverService.LIZ(toUserId, null, map2);
        }
        map2.put("gift_panel_session_id", this.y);
        map2.put("gift_dialog_request_id", LJIIZILJ());
        if (map != null) {
            map2.putAll(map);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF3 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF3 != null) {
            ((InterfaceC20867216eR) objLJFF3).LLIZLLLIL("livesdk_gift_show_send_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJJJJIZL(int i, int i2, long j, String confirmType) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(confirmType, "confirmType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_id", String.valueOf(j));
        if (i2 != 1) {
            if (i2 != 2) {
                str = "0";
            } else {
                str = "2";
            }
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("business_type", str);
        if (i == 1) {
            str2 = "livesdk_gift_tab_popup_show";
        } else {
            linkedHashMap.put("confirm_type", confirmType);
            str2 = "livesdk_gift_tab_popup_click";
        }
        LJJLI(str2, linkedHashMap, true);
    }

    public final void LJJJJJL(int i, long j, long j2, String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("cards_left", String.valueOf(i));
        linkedHashMap.put("cards_time", desc);
        linkedHashMap.put("prop_def_type", String.valueOf(j));
        if (j == 4) {
            linkedHashMap.put("prop_def_sub_type", String.valueOf(j2));
        }
        LJJLI("popular_card_show", linkedHashMap, true);
    }

    public final void LJJJLZIJ(int i, int i2, int i3, long j) {
        String value;
        int i4;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_id", String.valueOf(j));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("gift_dialog_request_id", value);
        linkedHashMap.put("tab_location", String.valueOf(i2 + 1));
        int i5 = i + 1;
        int i6 = i5 % 8;
        if (i6 == 0) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        linkedHashMap.put("page_location", String.valueOf((i5 / 8) + i4));
        int[] iArr = this.s;
        if (i4 == 0) {
            i6 = 8;
        }
        linkedHashMap.put("gift_location", String.valueOf(iArr[i6]));
        linkedHashMap.put("gift_row_location", String.valueOf((i / 4) + 1));
        linkedHashMap.put("gift_column_location", String.valueOf((i % 4) + 1));
        linkedHashMap.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i3));
        LJJLI("livesdk_giftgroup_show", linkedHashMap, true);
    }

    public final void LJJIIJ(C1651860syj dialogIconModel, int i, int i2, String buttonType) {
        int iIntValue;
        int i3;
        Object obj;
        Object objLJFF;
        Object objLJFF2;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        Intrinsics.checkNotNullParameter(dialogIconModel, "dialogIconModel");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("gift_id", String.valueOf(dialogIconModel.LIZ.getId()));
        pairArr[1] = TuplesKt.to("gift_price", String.valueOf(dialogIconModel.LIZ.getDiamondCount()));
        pairArr[2] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i2));
        pairArr[3] = TuplesKt.to("tab_location", String.valueOf(i + 1));
        int i4 = (iIntValue + 1) - 1;
        pairArr[4] = TuplesKt.to("gift_column_location", String.valueOf((i4 % 4) + 1));
        pairArr[5] = TuplesKt.to("gift_row_location", String.valueOf((i4 / 4) + 1));
        pairArr[6] = TuplesKt.to("gift_panel_session_id", this.y);
        pairArr[7] = TuplesKt.to("button_type", buttonType);
        C1645690som c1645690som = dialogIconModel.LJJ;
        if (c1645690som != null) {
            i3 = c1645690som.LIZ;
        } else {
            i3 = -1;
        }
        pairArr[8] = TuplesKt.to("gift_position", String.valueOf(i3));
        boolean zIsAnchor = this.g.isAnchor();
        String str = ProfileManager.VERSION;
        if (!zIsAnchor) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[9] = TuplesKt.to("is_anchor", obj);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        GiftPreviewInfo giftPreviewInfo = dialogIconModel.LIZ.getGiftPreviewInfo();
        if (giftPreviewInfo == null || giftPreviewInfo.getLockStatus() != GiftPreviewInfo.UNLOCKED) {
            str = "0";
        }
        mapMutableMapOf.put("gift_unlock_status", str);
        LJIIIZ(mapMutableMapOf);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1643550slK.class);
        } else {
            objLJFF = null;
        }
        C1643550slK c1643550slK = (C1643550slK) objLJFF;
        if (c1643550slK != null) {
            String strLIZJ = c1643550slK.LIZJ();
            if (strLIZJ != null) {
                mapMutableMapOf.put("room_live_scene", strLIZJ);
            }
            String strLIZIZ = c1643550slK.LIZIZ(dialogIconModel.LIZ.getId());
            if (strLIZIZ != null) {
                mapMutableMapOf.put("buff_strategy", strLIZIZ);
            }
        }
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, GroupLiveReceiverService.class);
        } else {
            objLJFF2 = null;
        }
        GroupLiveReceiverService groupLiveReceiverService = (GroupLiveReceiverService) objLJFF2;
        if (groupLiveReceiverService != null) {
            String idString = this.h.h.getIdString();
            if (idString == null) {
                idString = "";
            }
            groupLiveReceiverService.LIZ(idString, null, mapMutableMapOf);
        }
        LJJLI("livesdk_gift_frequently_used_button_click", mapMutableMapOf, true);
    }

    public final void LJJJJZ(C1651860syj dialogIconModel, int i, int i2, String buttonType) {
        int iIntValue;
        int i3;
        Object obj;
        Object objLJFF;
        Object objLJFF2;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        Intrinsics.checkNotNullParameter(dialogIconModel, "dialogIconModel");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("gift_id", String.valueOf(dialogIconModel.LIZ.getId()));
        pairArr[1] = TuplesKt.to("gift_price", String.valueOf(dialogIconModel.LIZ.getDiamondCount()));
        pairArr[2] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i2));
        pairArr[3] = TuplesKt.to("tab_location", String.valueOf(i + 1));
        int i4 = (iIntValue + 1) - 1;
        pairArr[4] = TuplesKt.to("gift_column_location", String.valueOf((i4 % 4) + 1));
        pairArr[5] = TuplesKt.to("gift_row_location", String.valueOf((i4 / 4) + 1));
        pairArr[6] = TuplesKt.to("gift_panel_session_id", this.y);
        pairArr[7] = TuplesKt.to("button_type", buttonType);
        C1645690som c1645690som = dialogIconModel.LJJ;
        if (c1645690som != null) {
            i3 = c1645690som.LIZ;
        } else {
            i3 = -1;
        }
        pairArr[8] = TuplesKt.to("gift_position", String.valueOf(i3));
        boolean zIsAnchor = this.g.isAnchor();
        String str = ProfileManager.VERSION;
        if (!zIsAnchor) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[9] = TuplesKt.to("is_anchor", obj);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        GiftPreviewInfo giftPreviewInfo = dialogIconModel.LIZ.getGiftPreviewInfo();
        if (giftPreviewInfo == null || giftPreviewInfo.getLockStatus() != GiftPreviewInfo.UNLOCKED) {
            str = "0";
        }
        mapMutableMapOf.put("gift_unlock_status", str);
        LJIIIZ(mapMutableMapOf);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1643550slK.class);
        } else {
            objLJFF = null;
        }
        C1643550slK c1643550slK = (C1643550slK) objLJFF;
        if (c1643550slK != null) {
            String strLIZJ = c1643550slK.LIZJ();
            if (strLIZJ != null) {
                mapMutableMapOf.put("room_live_scene", strLIZJ);
            }
            String strLIZIZ = c1643550slK.LIZIZ(dialogIconModel.LIZ.getId());
            if (strLIZIZ != null) {
                mapMutableMapOf.put("buff_strategy", strLIZIZ);
            }
        }
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, GroupLiveReceiverService.class);
        } else {
            objLJFF2 = null;
        }
        GroupLiveReceiverService groupLiveReceiverService = (GroupLiveReceiverService) objLJFF2;
        if (groupLiveReceiverService != null) {
            String idString = this.h.h.getIdString();
            if (idString == null) {
                idString = "";
            }
            groupLiveReceiverService.LIZ(idString, null, mapMutableMapOf);
        }
        LJJLI("livesdk_gift_frequently_used_button_show", mapMutableMapOf, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(java.util.Map r5, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource r6, java.lang.String r7, java.util.List r8, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType r9) {
        /*
            r3 = 1
            if (r8 == 0) goto L73
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L73
            r0 = 0
        La:
            java.lang.String r2 = "1"
            java.lang.String r4 = "0"
            if (r0 == 0) goto L71
            r1 = r2
        L11:
            java.lang.String r0 = "base_icon"
            r5.put(r0, r1)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource.DIY_CARD
            if (r6 == r0) goto L6e
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource.BUFF_CARD
            if (r6 == r0) goto L6e
            if (r8 == 0) goto L6b
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L6b
            java.lang.String r1 = "last"
        L28:
            java.lang.String r0 = "icon_source"
            r5.put(r0, r1)
            if (r8 == 0) goto L69
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L69
            int[] r1 = X.C1645810soy.LIZIZ
            int r0 = r9.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L44
            r0 = 2
            if (r1 != r0) goto L69
            java.lang.String r2 = "2"
        L44:
            java.lang.String r0 = "customize"
            r5.put(r0, r2)
            java.lang.String r1 = "null"
            if (r7 != 0) goto L4e
            r7 = r1
        L4e:
            java.lang.String r0 = "card_name"
            r5.put(r0, r7)
            if (r8 == 0) goto L63
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L63
            java.util.List r0 = LJIJ(r8)
            java.lang.String r1 = r0.toString()
        L63:
            java.lang.String r0 = "plugins"
            r5.put(r0, r1)
            return
        L69:
            r2 = r4
            goto L44
        L6b:
            java.lang.String r1 = "base"
            goto L28
        L6e:
            java.lang.String r1 = "operation"
            goto L28
        L71:
            r1 = r4
            goto L11
        L73:
            r0 = 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645770sou.LJIIIIZZ(java.util.Map, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource, java.lang.String, java.util.List, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType):void");
    }

    public final void LJJIJIL(C1651860syj curGift, IGiftBuffInfo buffGift, boolean z2, int i, boolean z3, int i2) {
        Object obj;
        String name;
        Intrinsics.checkNotNullParameter(curGift, "curGift");
        Intrinsics.checkNotNullParameter(buffGift, "buffGift");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("origin_gift_id", String.valueOf(curGift.LIZIZ));
        pairArr[1] = TuplesKt.to("gift_price", String.valueOf(curGift.LIZ.getDiamondCount()));
        pairArr[2] = TuplesKt.to("gift_buff_id", String.valueOf(buffGift.getBuffGiftId()));
        pairArr[3] = TuplesKt.to("gift_buff_price", String.valueOf(buffGift.getBuffDiamondCount()));
        String str = ProfileManager.VERSION;
        if (!z3) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("gift_buff_unlock_type", obj);
        pairArr[5] = TuplesKt.to("card_location", String.valueOf(i2 + 1));
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(buffGift.getBuffGiftId(), null);
        if (iGiftLJIIIIZZ == null || (name = iGiftLJIIIIZZ.getName()) == null) {
            name = "";
        }
        pairArr[6] = TuplesKt.to("card_name", name);
        pairArr[7] = TuplesKt.to("chosen_type", String.valueOf(i));
        if (z2) {
            str = "0";
        }
        pairArr[8] = TuplesKt.to("gift_buff_click_type", str);
        pairArr[9] = TuplesKt.to("tag_type", "null");
        LJJLI("gift_buff_click", MapsKt__MapsKt.mutableMapOf(pairArr), true);
    }

    public final void LJJJJLL(IRoom iRoom, int i, long j, boolean z2, int i2, int i3, C1651860syj iconModel) {
        String str;
        int iIntValue;
        String value;
        String str2;
        String str3;
        String str4;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value2;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iRoom != null) {
            linkedHashMap.put("anchor_id", iRoom.getAnchorId());
            linkedHashMap.put("room_id", String.valueOf(iRoom.getId()));
        }
        if (z2) {
            str = "prop";
        } else {
            str = "gift";
        }
        linkedHashMap.put("type", str);
        linkedHashMap.put("id", String.valueOf(j));
        linkedHashMap.put("group_cnt", String.valueOf(i));
        LJJLI("group_cnt_click", linkedHashMap, true);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        int i4 = 0;
        if (giftContextLIZIZ != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ.dl1()) != null && (value2 = interfaceC1162704ZyDl1.getValue()) != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        int i5 = iIntValue + 1;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i2));
        linkedHashMap2.put("tab_location", String.valueOf(i3 + 1));
        linkedHashMap2.put("gift_id", String.valueOf(j));
        if (i5 % 8 != 0) {
            i4 = 1;
        }
        linkedHashMap2.put("page_location", String.valueOf((i5 / 8) + i4));
        int i6 = i5 - 1;
        linkedHashMap2.put("gift_row_location", String.valueOf((i6 / 4) + 1));
        linkedHashMap2.put("gift_column_location", String.valueOf((i6 % 4) + 1));
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        String str5 = "";
        if (giftContextLIZIZ2 == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ2.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
            value = "";
        }
        linkedHashMap2.put("gift_dialog_request_id", value);
        linkedHashMap2.put("gift_panel_session_id", this.y);
        C1645720sop c1645720sop = iconModel.LJJIFFI;
        if (c1645720sop == null || (str2 = c1645720sop.LIZIZ) == null) {
            str2 = "";
        }
        linkedHashMap2.put("strategy_scene", str2);
        C1645720sop c1645720sop2 = iconModel.LJJIFFI;
        if (c1645720sop2 == null || (str3 = c1645720sop2.LIZ) == null) {
            str3 = "";
        }
        linkedHashMap2.put("strategy_slice_id", str3);
        C1645720sop c1645720sop3 = iconModel.LJJIFFI;
        if (c1645720sop3 == null || (str4 = c1645720sop3.LIZJ) == null) {
            str4 = "not_strategy";
        }
        linkedHashMap2.put("strategy_insert_status", str4);
        String str6 = this.n.f6480m;
        if (str6 != null) {
            str5 = str6;
        }
        linkedHashMap2.put("room_live_scene", str5);
        linkedHashMap2.put("to_user_id", this.h.h.getIdString());
        linkedHashMap2.put("to_user_type", LJJLIIIJILLIZJL(this.h.h, this.i.LJJIIJ(this.h.h)));
        LJJLI("livesdk_giftgroup_click", linkedHashMap2, true);
    }

    public final void LJJJLIIL(int i, int i2, String showType, String toUserId, IRoom iRoom, boolean z2, String str, Map map) {
        String anchorId;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = ((LinkedHashMap) this.a).get("red_dot");
        if (obj == null) {
            obj = "";
        }
        linkedHashMap.put("red_dot", obj);
        Object obj2 = ((LinkedHashMap) this.a).get("tab_location");
        if (obj2 == null) {
            obj2 = "";
        }
        linkedHashMap.put("tab_location", obj2);
        Object obj3 = ((LinkedHashMap) this.a).get("from_tab_name");
        if (obj3 == null) {
            obj3 = "";
        }
        linkedHashMap.put("from_tab_name", obj3);
        Object obj4 = ((LinkedHashMap) this.a).get("from_tab_location");
        if (obj4 == null) {
            obj4 = "";
        }
        linkedHashMap.put("from_tab_location", obj4);
        Object obj5 = ((LinkedHashMap) this.a).get("tab_gift_cnt");
        if (obj5 == null) {
            obj5 = "";
        }
        linkedHashMap.put("tab_gift_cnt", obj5);
        linkedHashMap.put("gift_tab_from", String.valueOf(i));
        linkedHashMap.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        linkedHashMap.put("tab_show_type", showType);
        linkedHashMap.put("send_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ()));
        String str4 = "0";
        if (iRoom == null || (anchorId = iRoom.getAnchorId()) == null) {
            anchorId = "0";
        }
        if (!Intrinsics.areEqual(toUserId, anchorId)) {
            str2 = "guest";
        } else {
            str2 = "anchor";
        }
        linkedHashMap.put("to_user_type", str2);
        linkedHashMap.put("connection_type", LJIILLIIL());
        linkedHashMap.put("anchor_cnt", ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkAnchorCount());
        if (z2) {
            str4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_prop_show", str4);
        LIZ(linkedHashMap);
        if (i == i2) {
            str3 = "stay";
        } else {
            str3 = "change";
        }
        linkedHashMap.put("click_type", str3);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("sub_tab_name", str);
        linkedHashMap.put("gift_panel_session_id", this.y);
        linkedHashMap.putAll(((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevLinkControlService().LJIILIIL());
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (GiftUtilsKt.LJIILL()) {
            LJJLI("gift_panel_subtab_click", linkedHashMap, true);
        } else {
            LJJLI("livesdk_gift_tab_click", linkedHashMap, true);
        }
    }

    public final void LJJJJ(long j, boolean z2, int i, int i2, int i3, boolean z3, long j2, long j3, int i4) {
        int i5;
        int i6;
        String str;
        String str2;
        Map mapLJIIJJI;
        if (j <= 0) {
            return;
        }
        String strLJIILL = LJIILL();
        int i7 = i3 + 1;
        int i8 = i7 % 8;
        if (i8 == 0) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        if (C1645680sol.LIZIZ()) {
            i6 = i3 / 4;
        } else {
            i6 = (i3 % 8) / 4;
        }
        int i9 = i6 + 1;
        int i10 = (i3 % 4) + 1;
        if (C1645650soi.LJIIIZ()) {
            i10 = 5 - i10;
        }
        String str3 = C1649330sue.LJIIJJI().get(String.valueOf(j));
        int iLIZ = C20866216eH.LIZ();
        Pair[] pairArr = new Pair[12];
        strLJIILL.toString();
        pairArr[0] = TuplesKt.to("user_id", strLJIILL);
        pairArr[1] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        pairArr[2] = TuplesKt.to("tab_location", String.valueOf(i2 + 1));
        pairArr[3] = TuplesKt.to("page_location", String.valueOf((i7 / 8) + i5));
        int[] iArr = this.s;
        if (i5 == 0) {
            i8 = 8;
        }
        pairArr[4] = TuplesKt.to("gift_location", String.valueOf(iArr[i8]));
        if (z3) {
            str = "light_sweep";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        pairArr[5] = TuplesKt.to("show_mode", str);
        pairArr[6] = TuplesKt.to("gift_row_location", String.valueOf(i9));
        pairArr[7] = TuplesKt.to("gift_column_location", String.valueOf(i10));
        pairArr[8] = TuplesKt.to("show_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(iLIZ));
        pairArr[9] = TuplesKt.to("appear_time", String.valueOf(j2));
        pairArr[10] = TuplesKt.to("disappear_time", String.valueOf(j3));
        pairArr[11] = TuplesKt.to("time_interval", String.valueOf(j3 - j2));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C1646480sq3.LIZLLL(i)) {
            mapMutableMapOf.put("order_type", C1646480sq3.LIZ(i4));
        }
        GiftManagerKt.LIZ.getClass();
        Map mapLJIIJJI2 = GiftManagerKt.LJIIJJI();
        if (mapLJIIJJI2 != null && !mapLJIIJJI2.isEmpty() && (mapLJIIJJI = GiftManagerKt.LJIIJJI()) != null) {
            mapMutableMapOf.putAll(mapLJIIJJI);
        }
        if (((InterfaceC1647860ssH) C1644670sn8.LIZ().LIZLLL(InterfaceC1647860ssH.class)).LIZIZ() == 0) {
            str2 = "slide";
        } else {
            str2 = "scroll";
        }
        mapMutableMapOf.put("gift_show_type", str2);
        if (str3 != null) {
            mapMutableMapOf.put("light_sweep_cnt", str3);
        }
        LJJJZ(z2, j, mapMutableMapOf);
        LJJLI("livesdk_distinct_gift_show_for_strategy", mapMutableMapOf, true);
    }

    public final void LJJIJLIJ(long j, String giftPopupType, int i, int i2, int i3, int i4, boolean z2, String searchWord, String searchId, C1651860syj iconModel) {
        String str;
        String str2;
        String str3;
        String str4;
        int iIntValue;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        int iIntValue2;
        int i5;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl12;
        Integer value2;
        int i6 = i3;
        int i7 = i4;
        Intrinsics.checkNotNullParameter(giftPopupType, "giftPopupType");
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        String strChangeMode2String = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ());
        if (i6 == -1) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyDl12 = giftContextLIZIZ.dl1()) != null && (value2 = interfaceC1162704ZyDl12.getValue()) != null) {
                iIntValue2 = value2.intValue();
            } else {
                iIntValue2 = 0;
            }
            int i8 = iIntValue2 + 1;
            if (C1645680sol.LIZIZ()) {
                i5 = (i8 - 1) / 4;
            } else {
                i5 = ((i8 - 1) % 8) / 4;
            }
            i6 = i5 + 1;
        }
        if (i7 == -1) {
            GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ2 != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ2.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            i7 = (((iIntValue + 1) - 1) % 4) + 1;
            if (C1645650soi.LJIIIZ()) {
                i7 = 5 - i7;
            }
        }
        Pair[] pairArr = new Pair[17];
        pairArr[0] = TuplesKt.to("gift_id", String.valueOf(j));
        pairArr[1] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        pairArr[2] = TuplesKt.to("tab_location", String.valueOf(i2 + 1));
        pairArr[3] = TuplesKt.to("gift_row_location", String.valueOf(i6));
        pairArr[4] = TuplesKt.to("gift_column_location", String.valueOf(i7));
        pairArr[5] = TuplesKt.to("gift_popup_type", giftPopupType);
        strChangeMode2String.toString();
        pairArr[6] = TuplesKt.to("send_gift_scene", strChangeMode2String);
        pairArr[7] = TuplesKt.to("gift_panel_session_id", this.y);
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[8] = TuplesKt.to("is_search_result", str);
        pairArr[9] = TuplesKt.to("search_word", searchWord);
        pairArr[10] = TuplesKt.to("gift_panel_search_id", searchId);
        String str5 = this.n.f6480m;
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        pairArr[11] = TuplesKt.to("room_live_scene", str5);
        C1645720sop c1645720sop = iconModel.LJJIFFI;
        if (c1645720sop == null || (str2 = c1645720sop.LIZIZ) == null) {
            str2 = "";
        }
        pairArr[12] = TuplesKt.to("strategy_scene", str2);
        C1645720sop c1645720sop2 = iconModel.LJJIFFI;
        if (c1645720sop2 != null && (str4 = c1645720sop2.LIZ) != null) {
            str6 = str4;
        }
        pairArr[13] = TuplesKt.to("strategy_slice_id", str6);
        C1645720sop c1645720sop3 = iconModel.LJJIFFI;
        if (c1645720sop3 == null || (str3 = c1645720sop3.LIZJ) == null) {
            str3 = "not_strategy";
        }
        pairArr[14] = TuplesKt.to("strategy_insert_status", str3);
        pairArr[15] = TuplesKt.to("to_user_id", this.h.h.getIdString());
        pairArr[16] = TuplesKt.to("to_user_type", LJJLIIIJILLIZJL(this.h.h, this.i.LJJIIJ(this.h.h)));
        LJJLI("livesdk_gift_long_click", MapsKt__MapsKt.mutableMapOf(pairArr), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(com.bytedance.ies.sdk.widgets.DataCenter r23, com.bytedance.android.livesdkapi.depend.model.live.IRoom r24, java.lang.String r25, int r26, boolean r27, long r28, int r30, boolean r31, java.util.Map<java.lang.String, java.lang.String> r32, int r33) {
        /*
            Method dump skipped, instructions count: 1190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645770sou.LJJIJL(com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdkapi.depend.model.live.IRoom, java.lang.String, int, boolean, long, int, boolean, java.util.Map, int):void");
    }

    public final void LJJIIZI(long j, int i, boolean z2, int i2, long j2, List<Integer> customizeItem, String clickType, boolean z3, int i3, Map<String, String> map, String cardName, String str) {
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(customizeItem, "customizeItem");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        IRoom iRoomK6 = this.g.k6();
        linkedHashMap.put("anchor_id", iRoomK6.getAnchorId());
        linkedHashMap.put("room_id", String.valueOf(iRoomK6.getRoomId()));
        linkedHashMap.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        linkedHashMap.put("gift_id", String.valueOf(j));
        linkedHashMap.put("price", String.valueOf(i));
        if (z2) {
            str2 = "recommend";
        } else {
            str2 = "lately_setting";
        }
        linkedHashMap.put("card_type", str2);
        linkedHashMap.put("card_location", String.valueOf(i2 + 1));
        linkedHashMap.put("customize_item", GsonProtectorUtils.toJson(GsonHelper.get(), customizeItem));
        linkedHashMap.put("customize_price", String.valueOf(j2));
        linkedHashMap.put("click_type", clickType);
        linkedHashMap.put("chosen_type", String.valueOf(i3));
        if (z3) {
            str3 = "2";
        } else {
            str3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("click_method", str3);
        linkedHashMap.put("card_name", cardName);
        if (str != null && str.length() != 0) {
            str4 = "countdown";
        } else {
            str4 = "null";
        }
        linkedHashMap.put("tag_type", str4);
        LJIILIIL(linkedHashMap);
        LJJLI("customize_gift_buff_click", linkedHashMap, true);
    }

    public C1645770sou(Bundle bundle, DataCenter dataCenter, GiftLogService giftLogService, InterfaceC1642330sjM roomDataService, C1649250suW receiverService, GiftReceiverRepoService receiverRepoService, C1647370srU allMicService, PropListService propListService, GiftDataStorageService dataStorageService, C1635830sYs panelLogAggregationService, GiftListSortDataStore giftPanelSortDataStore, GroupLiveReceiverService groupLiveReceiverService, C1643550slK giftListSortService, GiftStickerSortService giftStickerSortService) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(giftLogService, "giftLogService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(propListService, "propListService");
        Intrinsics.checkNotNullParameter(dataStorageService, "dataStorageService");
        Intrinsics.checkNotNullParameter(panelLogAggregationService, "panelLogAggregationService");
        Intrinsics.checkNotNullParameter(giftPanelSortDataStore, "giftPanelSortDataStore");
        Intrinsics.checkNotNullParameter(groupLiveReceiverService, "groupLiveReceiverService");
        Intrinsics.checkNotNullParameter(giftListSortService, "giftListSortService");
        Intrinsics.checkNotNullParameter(giftStickerSortService, "giftStickerSortService");
        this.d = bundle;
        this.e = dataCenter;
        this.f = giftLogService;
        this.g = roomDataService;
        this.h = receiverService;
        this.i = receiverRepoService;
        this.j = allMicService;
        this.k = propListService;
        this.l = dataStorageService;
        this.f3532m = panelLogAggregationService;
        this.n = giftPanelSortDataStore;
        this.o = groupLiveReceiverService;
        this.p = giftListSortService;
        this.q = giftStickerSortService;
        this.r = roomDataService.k6();
        this.s = new int[]{0, 1, 5, 2, 6, 3, 7, 4, 8};
        StringBuilder sb = StringBuilderCache.get();
        sb.append(roomDataService.m51().getIdString());
        sb.append(C946800adX.LIZIZ());
        this.y = StringBuilderCache.release(sb);
    }

    public final void LJJIZ(C1651860syj c1651860syj, int i, IBaseUser iBaseUser, boolean z2, int i2, int i3, int i4, String str, boolean z3, IGiftExposureAnimInfo iGiftExposureAnimInfo, int i5, int i6, String str2, GiftTopViewState.Mode currentTopViewMode, boolean z4, String searchWord, String searchId) {
        int i7 = i5;
        String str3 = str;
        int i8 = i6;
        Intrinsics.checkNotNullParameter(currentTopViewMode, "currentTopViewMode");
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        if (c1651860syj != null) {
            if (i7 == -1) {
                i7 = (i / 4) + 1;
            }
            if (i8 == -1) {
                i8 = (i % 4) + 1;
            }
            if (C1645650soi.LJIIIZ()) {
                i8 = 5 - i8;
            }
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("gift_row_location", String.valueOf(i7)), TuplesKt.to("gift_column_location", String.valueOf(i8)));
            mapMutableMapOf.put("anchor_id", this.r.getAnchorId());
            mapMutableMapOf.put("room_id", String.valueOf(this.r.getId()));
            mapMutableMapOf.put("gift_tab_from", String.valueOf(i2));
            mapMutableMapOf.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i2));
            if (z3) {
                mapMutableMapOf.put("show_type", "series");
                if (str3 == null) {
                    str3 = "";
                }
                mapMutableMapOf.put("series_name", str3);
            } else {
                mapMutableMapOf.put("show_type", "click");
            }
            IRoom iRoom = this.r;
            GiftPanelIconSource giftPanelIconSource = c1651860syj.LJIILLIIL;
            C1652330szU c1652330szU = c1651860syj.LJIJI;
            LJJLIIIIJ(iRoom, c1651860syj, i, iBaseUser, z2, mapMutableMapOf, i2, i3, i4, giftPanelIconSource, c1652330szU.LIZ, c1652330szU.LIZIZ, iGiftExposureAnimInfo, str2, currentTopViewMode, c1651860syj.LJIJJLI, z4, searchWord, searchId, c1651860syj.LJJIFFI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b4 A[PHI: r1
      0x02b4: PHI (r1v8 java.lang.Long) = (r1v7 java.lang.Long), (r1v73 java.lang.Long) binds: [B:31:0x0146, B:33:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v164 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v0, types: [X.0sou] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJI(X.C1651860syj r22, int r23, int r24, int r25, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r26, com.bytedance.android.live.base.model.user.IBaseUser r27, boolean r28, java.lang.String r29, java.util.Map r30, int r31, int r32, int r33, java.lang.String r34, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState.Mode r35, boolean r36, java.lang.String r37, java.lang.String r38) {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645770sou.LJJJI(X.0syj, int, int, int, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo, com.bytedance.android.live.base.model.user.IBaseUser, boolean, java.lang.String, java.util.Map, int, int, int, java.lang.String, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState$Mode, boolean, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0331 A[PHI: r3
      0x0331: PHI (r3v8 java.lang.Long) = (r3v7 java.lang.Long), (r3v12 java.lang.Long) binds: [B:49:0x015f, B:51:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r26, X.C1651860syj r27, int r28, com.bytedance.android.live.base.model.user.IBaseUser r29, boolean r30, java.util.Map<java.lang.String, java.lang.String> r31, int r32, int r33, int r34, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource r35, java.lang.String r36, java.util.List<? extends com.bytedance.android.livesdk.gift.model.PluginInfo> r37, com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo r38, java.lang.String r39, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState.Mode r40, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType r41, boolean r42, java.lang.String r43, java.lang.String r44, X.C1645720sop r45) {
        /*
            Method dump skipped, instructions count: 1361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645770sou.LJJLIIIIJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.0syj, int, com.bytedance.android.live.base.model.user.IBaseUser, boolean, java.util.Map, int, int, int, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource, java.lang.String, java.util.List, com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo, java.lang.String, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState$Mode, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType, boolean, java.lang.String, java.lang.String, X.0sop):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:321:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e2 A[PHI: r13
      0x01e2: PHI (r13v8 android.os.Bundle) = (r13v2 android.os.Bundle), (r13v9 android.os.Bundle) binds: [B:76:0x01e0, B:70:0x01cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e6 A[PHI: r13
      0x01e6: PHI (r13v7 android.os.Bundle) = (r13v2 android.os.Bundle), (r13v8 android.os.Bundle) binds: [B:76:0x01e0, B:78:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f4 A[PHI: r2 r13
      0x01f4: PHI (r2v44 java.util.Map) = (r2v133 java.util.Map), (r2v134 java.util.Map) binds: [B:80:0x01f2, B:78:0x01e4] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r13v5 android.os.Bundle) = (r13v7 android.os.Bundle), (r13v8 android.os.Bundle) binds: [B:80:0x01f2, B:78:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJIL(X.C1645770sou r24, long r25, com.bytedance.android.livesdk.gift.model.IGift r27, boolean r28, int r29, boolean r30, int r31, int r32, int r33, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource r34, java.lang.String r35, java.util.List r36, boolean r37, java.lang.String r38, java.lang.String r39, boolean r40, int r41, int r42, java.lang.Integer r43, int r44, boolean r45, java.lang.String r46, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState.Mode r47, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType r48, boolean r49, java.lang.String r50, java.lang.String r51, X.C1645720sop r52, X.C1645790sow r53, int r54) {
        /*
            Method dump skipped, instructions count: 1433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645770sou.LJJJIL(X.0sou, long, com.bytedance.android.livesdk.gift.model.IGift, boolean, int, boolean, int, int, int, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource, java.lang.String, java.util.List, boolean, java.lang.String, java.lang.String, boolean, int, int, java.lang.Integer, int, boolean, java.lang.String, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState$Mode, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType, boolean, java.lang.String, java.lang.String, X.0sop, X.0sow, int):void");
    }
}
