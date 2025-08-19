package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.C0AGV;
import X.C0AGW;
import X.C0E5W;
import X.C0Q6P;
import X.C1641900sif;
import X.C1641980sin;
import X.C1643770slg;
import X.C1645770sou;
import X.C1646420spx;
import X.C1646440spz;
import X.C1646760sqV;
import X.C1647370srU;
import X.C1649250suW;
import X.C1651550syE;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC1642330sjM;
import X.InterfaceC21107317c4;
import X.InterfaceC21118517ds;
import android.net.Uri;
import com.bytedance.android.annie.api.schema.FallbackUtil;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.model.IGiftSceneConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBannerContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowBannerData;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIBannerViewModel extends AbstractC21113517d4<GiftTopViewState, GiftTopBannerContainerViewState, GiftAction> implements InterfaceC21107317c4<GiftTopBannerContainerViewState, GiftAction> {
    public final C1649250suW A;
    public final Set<BaseMVIDataStore<?>> B;
    public final GiftDialogStateDataStore u;
    public final GiftExtraRepo v;
    public final InterfaceC1642330sjM w;
    public final GiftListSortDataStore x;
    public final C1643770slg y;
    public final C1647370srU z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.B;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopBannerContainerViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(95);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTopBannerContainerViewState state = (GiftTopBannerContainerViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.v.LJIJ(), new ALambdaS608S0200000_32(this, state, 29));
        c21109317cO.LIZLLL(this.u.LJIIIZ(), this.u.LJIILJJIL(), new ALambdaS642S0200000_32(this, state, 10));
    }

    public final void LJJIJIL(C1651970syu c1651970syu, GiftTopBannerContainerViewState giftTopBannerContainerViewState, IGift iGift) {
        String bannerGiftInfo;
        IGiftMarketingInfo giftMarketingInfo;
        IGiftMarketingInfo giftMarketingInfo2;
        String secUid;
        String idString;
        String strValueOf;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        String bannerGiftInfo2;
        List<String> listLIZIZ;
        IBaseUser iBaseUser;
        IGiftSceneConfig iGiftSceneConfigLJIIIZ;
        IGiftMarketingInfo giftMarketingInfo3;
        List<Long> relatedGiftIds;
        if (!C1646760sqV.LIZLLL() || iGift == null) {
            return;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = this.v.LJIIJ(iGift.getId());
        GiftExtraInfo giftExtraInfoLJIIJ2 = this.v.LJIIJ(iGift.getId());
        if (giftExtraInfoLJIIJ2 != null) {
            bannerGiftInfo = giftExtraInfoLJIIJ2.getBannerGiftInfo();
        } else {
            bannerGiftInfo = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (giftExtraInfoLJIIJ != null && (giftMarketingInfo3 = giftExtraInfoLJIIJ.getGiftMarketingInfo()) != null && C1651550syE.LJ(giftMarketingInfo3) && !this.z.LJIIIIZZ()) {
            giftMarketingInfo = giftExtraInfoLJIIJ.getGiftMarketingInfo();
            if (giftMarketingInfo != null && (relatedGiftIds = giftMarketingInfo.getRelatedGiftIds()) != null) {
                Iterator<T> it = relatedGiftIds.iterator();
                while (it.hasNext()) {
                    IGift iGiftFindGiftById = this.y.findGiftById(((Number) it.next()).longValue());
                    if (iGiftFindGiftById != null) {
                        linkedHashMap.put(Long.valueOf(iGiftFindGiftById.getId()), iGiftFindGiftById);
                    }
                }
            }
        } else {
            giftMarketingInfo = null;
        }
        if (CollectionsKt___CollectionsKt.contains(C1646440spz.LJIILJJIL(), this.x.k) && this.x.LJIIJ(iGift.getId()) && this.x.LJIIJJI() && (iGiftSceneConfigLJIIIZ = this.x.LJIIIZ()) != null) {
            giftMarketingInfo2 = iGiftSceneConfigLJIIIZ.getGiftMarketingInfo();
        } else {
            giftMarketingInfo2 = null;
        }
        if (bannerGiftInfo != null && bannerGiftInfo.length() != 0) {
            InterfaceC21118517ds<GiftTopBannerContainerViewState, ShowBannerData> showBanner = giftTopBannerContainerViewState.getShowBanner();
            String bannerScheme = iGift.getBannerScheme();
            GiftExtraInfo giftExtraInfoLJIIJ3 = this.v.LJIIJ(iGift.getId());
            IRoom iRoomK6 = this.w.k6();
            IBaseUser iBaseUserM51 = this.w.m51();
            Pair[] pairArr = new Pair[11];
            String strValueOf2 = String.valueOf(iRoomK6.getId());
            String str = "";
            if (strValueOf2 == null) {
                strValueOf2 = "";
            }
            pairArr[0] = TuplesKt.to("room_id", strValueOf2);
            String idString2 = iBaseUserM51.getIdString();
            if (idString2 == null) {
                idString2 = "";
            }
            pairArr[1] = TuplesKt.to("user_id", idString2);
            String secUid2 = iBaseUserM51.getSecUid();
            if (secUid2 == null) {
                secUid2 = "";
            }
            pairArr[2] = TuplesKt.to("sec_user_id", secUid2);
            String anchorId = iRoomK6.getAnchorId();
            if (anchorId == null) {
                anchorId = "";
            }
            pairArr[3] = TuplesKt.to("anchor_id", anchorId);
            IBaseUser owner = iRoomK6.getOwner();
            if (owner == null || (secUid = owner.getSecUid()) == null) {
                secUid = "";
            }
            pairArr[4] = TuplesKt.to("sec_anchor_id", secUid);
            String string = Long.valueOf(iGift.getId()).toString();
            if (string == null) {
                string = "";
            }
            pairArr[5] = TuplesKt.to("gift_id", string);
            String string2 = Long.valueOf(iGift.getReqExtraType()).toString();
            if (string2 != null) {
                str = string2;
            }
            pairArr[6] = TuplesKt.to("req_extra_type", str);
            C1649250suW c1649250suWLIZJ = C1641900sif.LIZJ();
            String str2 = "0";
            if (c1649250suWLIZJ == null || (iBaseUser = c1649250suWLIZJ.h) == null || (idString = iBaseUser.getIdString()) == null) {
                idString = "0";
            }
            pairArr[7] = TuplesKt.to("to_user_id", idString);
            C0AGW ownRoom = this.A.h.getOwnRoom();
            if (ownRoom == null || (listLIZIZ = ((C0AGV) ownRoom).LIZIZ()) == null || listLIZIZ.size() <= 0 || (strValueOf = listLIZIZ.get(0)) == null) {
                strValueOf = String.valueOf(C1641980sin.LJ(this.A.h));
            }
            pairArr[8] = TuplesKt.to("to_room_id", strValueOf);
            pairArr[9] = TuplesKt.to("enable_rev_container", String.valueOf(((Number) C0Q6P.LIZIZ.getValue(null, C0Q6P.LIZ[0])).intValue()));
            pairArr[10] = TuplesKt.to("source", "gift_bubble_banner");
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            this.x.LJIIIIZZ(iGift.getId());
            int iLJIILIIL = this.u.LJIILIIL();
            ReceiverType receiverType = this.A.i;
            String str3 = this.x.k;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (giftExtraInfoLJIIJ3 != null && (bannerGiftInfo2 = giftExtraInfoLJIIJ3.getBannerGiftInfo()) != null) {
                linkedHashMap2.put("banner_info", bannerGiftInfo2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("page_type", String.valueOf(iLJIILIIL));
            linkedHashMap3.put("banner_ui_type", ProfileManager.VERSION);
            linkedHashMap3.put("receiver_type", String.valueOf(receiverType.getValue()));
            if (C1646760sqV.LIZLLL()) {
                str2 = ProfileManager.VERSION;
            }
            linkedHashMap3.put("panel_new_architecture", str2);
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), iGift);
            json.toString();
            linkedHashMap3.put("default_location_gift", json);
            if (mapMapOf != null) {
                linkedHashMap3.putAll(mapMapOf);
            }
            String json2 = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            linkedHashMap3.put("related_gift_map", json2);
            if (giftMarketingInfo != null) {
                JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, giftMarketingInfo);
                if ((jsonTree instanceof JsonObject) && (jsonObject2 = (JsonObject) jsonTree) != null) {
                    linkedHashMap3.put("gift_marketing_info", UtilsKt.LJIIIIZZ(jsonObject2).toString());
                }
            }
            if (giftMarketingInfo2 != null) {
                JsonElement jsonTree2 = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, giftMarketingInfo2);
                if ((jsonTree2 instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree2) != null) {
                    linkedHashMap3.put("scene_marketing_info", UtilsKt.LJIIIIZZ(jsonObject).toString());
                }
            }
            if (str3 != null) {
                linkedHashMap3.put("gift_sort_scene", str3);
            }
            if (bannerScheme == null) {
                bannerScheme = (String) C1646420spx.LJJJJZI.getValue(null, C1646420spx.LIZ[51]);
            }
            String url = FallbackUtil.appendParamsToUrlAndFallbackUrl(bannerScheme, linkedHashMap3);
            Intrinsics.checkNotNullParameter(url, "url");
            Uri uriBuild = Uri.parse("sslocal://webcast_lynxview?hybrid_type=lynx&enable_canvas=1&enable_canvas_optmize=1").buildUpon().appendQueryParameter("url", url).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            ShowBannerData showBannerData = new ShowBannerData(true, linkedHashMap2, uriBuild);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(showBanner, showBannerData);
            return;
        }
        InterfaceC21118517ds<GiftTopBannerContainerViewState, ShowBannerData> showBanner2 = giftTopBannerContainerViewState.getShowBanner();
        ShowBannerData showBannerData2 = new ShowBannerData(false, null, null);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(showBanner2, showBannerData2);
    }

    public GiftMVIBannerViewModel(LocateGiftInfo locateGiftInfo, C1645770sou logService, GiftDialogStateDataStore giftDialogStateDataStore, GiftExtraRepo giftExtraRepo, InterfaceC1642330sjM roomDataService, GiftListSortDataStore listSortDataStore, C1643770slg listService, C1647370srU allMicService, C1649250suW receiverService) {
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(listService, "listService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.u = giftDialogStateDataStore;
        this.v = giftExtraRepo;
        this.w = roomDataService;
        this.x = listSortDataStore;
        this.y = listService;
        this.z = allMicService;
        this.A = receiverService;
        this.B = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftDialogStateDataStore, giftExtraRepo});
    }
}
