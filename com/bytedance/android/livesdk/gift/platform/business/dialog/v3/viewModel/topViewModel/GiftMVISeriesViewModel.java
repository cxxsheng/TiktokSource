package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.C0E5W;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1611370rvQ;
import X.C1641400shr;
import X.C1641980sin;
import X.C1643710sla;
import X.C1643870slq;
import X.C1645770sou;
import X.C1646760sqV;
import X.C1649250suW;
import X.C1649700svF;
import X.C1651970syu;
import X.C20924216nd;
import X.C20936016pX;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21109417cP;
import X.C21201217rD;
import X.C658270Pl8;
import X.InterfaceC1643410sl6;
import X.InterfaceC1643670slW;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC21107317c4;
import X.InterfaceC21118217dp;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SeriesGift;
import com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVISeriesUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopSeriesViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftExtra;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes27.dex */
public final class GiftMVISeriesViewModel extends AbstractC21113517d4<GiftTopViewState, GiftTopSeriesViewState, GiftAction> implements InterfaceC21107317c4<GiftTopSeriesViewState, GiftAction> {
    public final GiftListSortDataStore A;
    public final C1649250suW B;
    public final InterfaceC1643410sl6 C;
    public final Set<BaseMVIDataStore<?>> D;
    public final GiftMVISeriesUseCase u;
    public final GiftExtraRepo v;
    public final C1645770sou w;
    public final GiftDialogStateDataStore x;
    public final GiftListRepository y;
    public final InterfaceC1643670slW z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.D;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopSeriesViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(108);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        final GiftTopSeriesViewState state = (GiftTopSeriesViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.v.LJIJ(), new ALambdaS969S0100000_32(this, 42));
        InterfaceC21118217dp<GiftDialogStateDataStore, IGift> interfaceC21118217dpLJIIIZ = this.x.LJIIIZ();
        InterfaceC21118217dp<GiftDialogStateDataStore, Integer> interfaceC21118217dpLJIILJJIL = this.x.LJIILJJIL();
        GiftMVISeriesUseCase giftMVISeriesUseCase = this.u;
        c21109317cO.LIZJ(interfaceC21118217dpLJIIIZ, interfaceC21118217dpLJIILJJIL, (InterfaceC21118217dp) giftMVISeriesUseCase.f.getValue(giftMVISeriesUseCase, GiftMVISeriesUseCase.h[0]), new Function4<C1651970syu<GiftTopSeriesViewState>, C21109417cP<IGift>, C21109417cP<Integer>, C21109417cP<SeriesGiftsInfo>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVISeriesViewModel$reduce$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(C1651970syu<GiftTopSeriesViewState> c1651970syu, C21109417cP<IGift> c21109417cP, C21109417cP<Integer> c21109417cP2, C21109417cP<SeriesGiftsInfo> c21109417cP3) {
                boolean z;
                SeriesGiftsInfo seriesGiftsInfoLIZIZ;
                List<C1649700svF> list;
                String name;
                boolean z2;
                C1651970syu<GiftTopSeriesViewState> select = c1651970syu;
                C21109417cP<IGift> selectGift = c21109417cP;
                C21109417cP<Integer> selectPageType = c21109417cP2;
                C21109417cP<SeriesGiftsInfo> seriesGiftInfo = c21109417cP3;
                Intrinsics.checkNotNullParameter(select, "$this$select");
                Intrinsics.checkNotNullParameter(selectGift, "selectGift");
                Intrinsics.checkNotNullParameter(selectPageType, "selectPageType");
                Intrinsics.checkNotNullParameter(seriesGiftInfo, "seriesGiftInfo");
                IGift iGiftLIZIZ = selectGift.LIZIZ();
                if (iGiftLIZIZ != null && iGiftLIZIZ.getId() == selectGift.LIZ().getId()) {
                    z = true;
                } else {
                    z = false;
                }
                List<C1649700svF> list2 = null;
                if (!z) {
                    SeriesGiftsInfo seriesGiftsInfoLIZIZ2 = seriesGiftInfo.LIZIZ();
                    List<SeriesGift> seriesGiftList = seriesGiftInfo.LIZ().getSeriesGiftList();
                    if (seriesGiftList == null) {
                        seriesGiftList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C1643710sla c1643710sla = this.this$0.z.gu0().get(this.this$0.B.i);
                    if (c1643710sla != null) {
                        list = c1643710sla.LIZ;
                    } else {
                        list = null;
                    }
                    Map<Long, ? extends IGift> mapLIZ = C1643870slq.LIZ(seriesGiftList, list, this.this$0.y);
                    GiftMVISeriesViewModel giftMVISeriesViewModel = this.this$0;
                    long id = selectGift.LIZ().getId();
                    List<SeriesGift> seriesGiftList2 = seriesGiftInfo.LIZ().getSeriesGiftList();
                    if (seriesGiftList2 == null) {
                        seriesGiftList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (giftMVISeriesViewModel.LJJIJL(seriesGiftList2, id, mapLIZ)) {
                        String name2 = seriesGiftInfo.LIZ().getName();
                        if (seriesGiftsInfoLIZIZ2 != null) {
                            name = seriesGiftsInfoLIZIZ2.getName();
                        } else {
                            name = null;
                        }
                        if (!StringsKt__StringsJVMKt.equals$default(name2, name, false, 2, null)) {
                            C1645770sou c1645770sou = this.this$0.w;
                            String name3 = seriesGiftInfo.LIZ().getName();
                            String str = "";
                            if (name3 == null) {
                                name3 = "";
                            }
                            long id2 = selectGift.LIZ().getId();
                            c1645770sou.getClass();
                            C1148580fsz c1148580fsz = new C1148580fsz();
                            C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
                            String idStr = c1645770sou.r.getIdStr();
                            idStr.toString();
                            c1148680ft9.LIZ("room_id", idStr);
                            String anchorId = c1645770sou.r.getAnchorId();
                            if (anchorId != null) {
                                str = anchorId;
                            }
                            c1148680ft9.LIZ("anchor_id", str);
                            c1148680ft9.LIZ("user_id", C1645770sou.LJIILL());
                            c1148680ft9.LIZ("gift_id", String.valueOf(id2));
                            c1148680ft9.LIZ("series_name", name3);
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
                                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_series_gift_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                                z2 = true;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                            }
                        } else {
                            z2 = false;
                        }
                        Map<String, Object> mapLJJIJIL = this.this$0.LJJIJIL(selectGift.LIZ(), mapLIZ, seriesGiftInfo.LIZ(), z2, selectPageType.LIZ().intValue());
                        InterfaceC21118517ds<GiftTopSeriesViewState, Map<String, Object>> seriesGiftMap = state.getSeriesGiftMap();
                        select.getClass();
                        C1651970syu.LJIIIZ(seriesGiftMap, mapLJJIJIL);
                    }
                } else {
                    Integer numLIZIZ = selectPageType.LIZIZ();
                    int iIntValue = selectPageType.LIZ().intValue();
                    if (numLIZIZ == null || numLIZIZ.intValue() != iIntValue || (seriesGiftsInfoLIZIZ = seriesGiftInfo.LIZIZ()) == null || !seriesGiftsInfoLIZIZ.equals(seriesGiftInfo.LIZ())) {
                        List<SeriesGift> seriesGiftList3 = seriesGiftInfo.LIZ().getSeriesGiftList();
                        if (seriesGiftList3 == null) {
                            seriesGiftList3 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        C1643710sla c1643710sla2 = this.this$0.z.gu0().get(this.this$0.B.i);
                        if (c1643710sla2 != null) {
                            list2 = c1643710sla2.LIZ;
                        }
                        Map<Long, ? extends IGift> mapLIZ2 = C1643870slq.LIZ(seriesGiftList3, list2, this.this$0.y);
                        GiftMVISeriesViewModel giftMVISeriesViewModel2 = this.this$0;
                        long id3 = selectGift.LIZ().getId();
                        List<SeriesGift> seriesGiftList4 = seriesGiftInfo.LIZ().getSeriesGiftList();
                        if (seriesGiftList4 == null) {
                            seriesGiftList4 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (giftMVISeriesViewModel2.LJJIJL(seriesGiftList4, id3, mapLIZ2)) {
                            Map<String, Object> mapLJJIJIL2 = this.this$0.LJJIJIL(selectGift.LIZ(), mapLIZ2, seriesGiftInfo.LIZ(), false, selectPageType.LIZ().intValue());
                            InterfaceC21118517ds<GiftTopSeriesViewState, Map<String, Object>> seriesGiftMap2 = state.getSeriesGiftMap();
                            select.getClass();
                            C1651970syu.LJIIIZ(seriesGiftMap2, mapLJJIJIL2);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState state, InterfaceC289520BGh interfaceC289520BGh) {
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof RefreshGiftExtra) {
            this.x.LJIILL(((RefreshGiftExtra) action).getGiftIds());
        }
    }

    public final boolean LJJIJL(List list, long j, Map map) {
        if (j <= 0 || list.isEmpty() || map.isEmpty()) {
            return false;
        }
        boolean z = AssetsUtils.LIZIZ;
        boolean zLIZIZ = AssetsUtils.LIZIZ(C1641980sin.LJII());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IGift iGift = (IGift) ((LinkedHashMap) map).get(Long.valueOf(((SeriesGift) it.next()).getGiftId()));
            if (iGift == null) {
                return false;
            }
            if (!C1641980sin.LJIIIIZZ(iGift.getPrimaryEffectId()) && !this.C.getEnable() && !zLIZIZ) {
                return false;
            }
        }
        return true;
    }

    public final Map<String, Object> LJJIJIL(IGift iGift, Map<Long, ? extends IGift> map, SeriesGiftsInfo seriesGiftsInfo, boolean z, int i) {
        GsonMap gsonMapLJIIIIZZ;
        String bannerGiftInfo;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long id = iGift.getId();
        GiftExtraInfo giftExtraInfoLJIIJ = this.v.LJIIJ(id);
        linkedHashMap2.put("select_gift_id", Long.valueOf(id));
        Gson gson = C0E5W.LIZJ;
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(gson, map);
        GsonMap gsonMapLJIIIIZZ2 = null;
        if ((jsonTree instanceof JsonObject) && (jsonObject2 = (JsonObject) jsonTree) != null) {
            gsonMapLJIIIIZZ = UtilsKt.LJIIIIZZ(jsonObject2);
        } else {
            gsonMapLJIIIIZZ = null;
        }
        linkedHashMap2.put("gift_map", gsonMapLJIIIIZZ);
        JsonElement jsonTree2 = GsonProtectorUtils.toJsonTree(gson, seriesGiftsInfo);
        if ((jsonTree2 instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree2) != null) {
            gsonMapLJIIIIZZ2 = UtilsKt.LJIIIIZZ(jsonObject);
        }
        linkedHashMap2.put("series_gift_info", gsonMapLJIIIIZZ2);
        linkedHashMap2.put("is_first_render", Boolean.valueOf(z));
        linkedHashMap2.put("page_type", Integer.valueOf(i));
        linkedHashMap.put("panel_new_architecture", Integer.valueOf(C1646760sqV.LIZLLL() ? 1 : 0));
        linkedHashMap.put("dynamic_card_type", 1);
        linkedHashMap.put("dynamic_card_info", linkedHashMap2);
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), iGift);
        json.toString();
        linkedHashMap.put("default_location_gift", json);
        if (giftExtraInfoLJIIJ != null && (bannerGiftInfo = giftExtraInfoLJIIJ.getBannerGiftInfo()) != null) {
            linkedHashMap.put("banner_info", bannerGiftInfo);
        }
        String strLJIIIIZZ = this.A.LJIIIIZZ(id);
        if (strLJIIIIZZ != null) {
            linkedHashMap.put("gift_scene_marketing_info", strLJIIIIZZ);
        }
        return linkedHashMap;
    }

    public GiftMVISeriesViewModel(GiftMVISeriesUseCase seriesUseCase, GiftExtraRepo giftExtraRepo, C1641400shr giftPanelListTempRepo, C1645770sou giftPanelLogService, GiftDialogStateDataStore giftDialogStateDataStore, GiftListRepository giftListRepository, InterfaceC1643670slW giftListPanelRepository, GiftListSortDataStore listSortDataStore, C1649250suW receiverService) {
        Intrinsics.checkNotNullParameter(seriesUseCase, "seriesUseCase");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftPanelListTempRepo, "giftPanelListTempRepo");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(giftListPanelRepository, "giftListPanelRepository");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.u = seriesUseCase;
        this.v = giftExtraRepo;
        this.w = giftPanelLogService;
        this.x = giftDialogStateDataStore;
        this.y = giftListRepository;
        this.z = giftListPanelRepository;
        this.A = listSortDataStore;
        this.B = receiverService;
        this.C = C21201217rD.LJIIIIZZ();
        this.D = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{seriesUseCase, giftDialogStateDataStore, giftExtraRepo});
    }
}
