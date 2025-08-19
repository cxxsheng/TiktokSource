package X;

import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIActivity;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECCombination;
import com.bytedance.android.ec.model.response.StandardEventTrack;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.largemode.ECLiveLargeModeConfigHelper;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OM5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OM5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final Runnable runnable) {
        if (C0OXB.LJIIJJI) {
            ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0DYz
                public CallbackRunnable _d_p;

                @Override // com.bytedance.android.ec.opt.asynctask.Task
                public final IReady policy() {
                    return Policy.Companion.get().timeliness().highFreq("django_live_event");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    runnable.run();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Django: Task: event async: ");
                    sb.append(str);
                    System.out.println((Object) StringBuilderCache.release(sb));
                }
            });
        } else {
            runnable.run();
        }
    }

    public static boolean LIZIZ(C0OV6 c0ov6, String str) {
        ECRoomState eCRoomStateLJJJJZ;
        if (!C2344151Gig.LIZJ(c0ov6, str).LJJI() || (eCRoomStateLJJJJZ = C2344151Gig.LIZJ(c0ov6, str).LJJJJZ()) == null || eCRoomStateLJJJJZ.isPortrait()) {
            return true;
        }
        return false;
    }

    public static Map LIZJ(C0OV6 c0ov6, String str) {
        Map<String, String> reportParams;
        ECRoomState eCRoomStateLJJJJZ = C2344151Gig.LIZJ(c0ov6, str).LJJJJZ();
        if (eCRoomStateLJJJJZ == null || (reportParams = eCRoomStateLJJJJZ.getReportParams()) == null) {
            return new HashMap();
        }
        return reportParams;
    }

    public static void LJ(final String apiPath, final String roomId, String str, final boolean z) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        final C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(roomId, str);
        LIZ("ECApiRequestSuccessEvent", new Runnable() { // from class: X.0OM8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final String str2 = apiPath;
                final String str3 = roomId;
                final C0OV6 c0ov6 = c0ov6LIZLLL;
                ECEventV3 eCEventV3 = new ECEventV3(str2, str3, c0ov6) { // from class: X.0OM9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c0ov6, "livesdk_api_request_success_event");
                        Intrinsics.checkNotNullParameter(str2, "apiPath");
                        Intrinsics.checkNotNullParameter(str3, "roomId");
                        Intrinsics.checkNotNullParameter(c0ov6, "controller");
                        LIZLLL("api_path", str2);
                        LIZLLL("room_id", str3);
                    }
                };
                eCEventV3.LIZIZ(z ? 1 : 0, "has_promotion");
                eCEventV3.LJII();
            }
        });
    }

    public static void LJFF(final ILiveRoomInfo iLiveRoomInfo, final ECUIPromotion uiPromotion, final C0OV6 c0ov6, final Map map) {
        String strRoomId;
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        if (iLiveRoomInfo != null) {
            strRoomId = iLiveRoomInfo.roomId();
        } else {
            strRoomId = null;
        }
        final C0OV6 c0ov6LIZJ = C2344151Gig.LIZJ(c0ov6, strRoomId);
        LIZ("ECHotAtmosphereShowEvent", new Runnable() { // from class: X.0OM6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strBroadcastId;
                int iIntValue;
                ECRoomState eCRoomStateLJJJJZ;
                Integer numValueOf;
                final C0OV6 c0ov62 = c0ov6LIZJ;
                AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(c0ov62) { // from class: X.0OMA
                };
                ILiveRoomInfo iLiveRoomInfo2 = iLiveRoomInfo;
                String strRoomId2 = null;
                if (iLiveRoomInfo2 != null) {
                    strRoomId2 = iLiveRoomInfo2.roomId();
                }
                String str = "";
                if (strRoomId2 == null) {
                    strRoomId2 = "";
                }
                abstractC621950OKw.LIZLLL("room_id", strRoomId2);
                ILiveRoomInfo iLiveRoomInfo3 = iLiveRoomInfo;
                if (iLiveRoomInfo3 == null || (strBroadcastId = iLiveRoomInfo3.broadcastId()) == null) {
                    strBroadcastId = "";
                }
                abstractC621950OKw.LIZLLL("anchor_id", strBroadcastId);
                abstractC621950OKw.LIZLLL("ecom_entrance_form", "live_popup_card");
                abstractC621950OKw.LIZIZ(uiPromotion.getHotAtmosphereSaleNum(), "hot_sale_num");
                String hotSaleTypeStr = uiPromotion.getHotSaleTypeStr();
                if (hotSaleTypeStr == null) {
                    hotSaleTypeStr = "";
                }
                abstractC621950OKw.LIZLLL("hot_sale_type", hotSaleTypeStr);
                String productId = uiPromotion.getProductId();
                if (productId != null) {
                    str = productId;
                }
                abstractC621950OKw.LIZLLL("product_id", str);
                C0OV6 c0ov63 = c0ov6;
                if (c0ov63 != null && (eCRoomStateLJJJJZ = c0ov63.LJJJJZ()) != null && (numValueOf = Integer.valueOf(eCRoomStateLJJJJZ.getInstantType())) != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                abstractC621950OKw.LIZIZ(iIntValue, "instant_type");
                abstractC621950OKw.LJIIIZ(map);
                abstractC621950OKw.LJII();
            }
        });
    }

    public static C0OM7 LIZLLL(ECUIPromotion eCUIPromotion, ILiveRoomInfo iLiveRoomInfo, boolean z, int i, Map map, String str, Map map2, C0OV6 c0ov6, String str2, String str3, String str4) {
        String str5;
        String str6;
        String combinationId;
        String str7;
        C0OM7 c0om7 = new C0OM7(i, c0ov6);
        c0om7.LJIIL(eCUIPromotion.getEventParams());
        c0om7.LJIIL(eCUIPromotion.getExtraEventParams());
        c0om7.LIZLLL("anchor_id", iLiveRoomInfo.broadcastId());
        c0om7.LIZLLL("room_id", iLiveRoomInfo.roomId());
        c0om7.LIZLLL("commodity_id", eCUIPromotion.getPromotionId());
        c0om7.LIZIZ(eCUIPromotion.getStatus(), "ecom_goods_status");
        c0om7.LIZLLL("product_id", eCUIPromotion.getProductId());
        c0om7.LIZLLL("commodity_type", eCUIPromotion.getEventItemType());
        c0om7.LIZLLL("ecom_entrance_form", str4);
        c0om7.LIZLLL("product_label", eCUIPromotion.getEventLabel());
        ECUIActivity activity = eCUIPromotion.getActivity();
        if (activity != null) {
            c0om7.LIZJ(activity.getActivityId(), "ecom_tag_activity_id");
            c0om7.LIZJ(activity.getActivityType(), "ecom_tag_activity_type");
        }
        if (C0OIK.LIZ(eCUIPromotion)) {
            str5 = "seckill";
        } else {
            str5 = "nonactivity";
        }
        c0om7.LIZLLL("product_activity_type", str5);
        c0om7.LIZLLL("is_groupbuying", eCUIPromotion.getIsGroupBuying());
        String str8 = "0";
        if (!eCUIPromotion.isDiscountPrice()) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        c0om7.LIZLLL("avl_discount", str6);
        c0om7.LIZLLL("label_name", eCUIPromotion.getTrackLabelName());
        c0om7.LIZIZ(z ? 1 : 0, "has_flash_notice");
        c0om7.LIZLLL("inventory_status", eCUIPromotion.getInventoryStatus());
        c0om7.LIZLLL("label_name_live", eCUIPromotion.getLabelNameLive());
        Integer campainExtraType = eCUIPromotion.getCampainExtraType();
        if (campainExtraType != null) {
            c0om7.LIZIZ(campainExtraType.intValue(), "campaign_extra_type");
        }
        boolean zIsShowCombination = eCUIPromotion.isShowCombination();
        ECCombination combination = eCUIPromotion.getCombination();
        String trackParamsJSONStr = null;
        if (combination != null) {
            combinationId = combination.getCombinationId();
        } else {
            combinationId = null;
        }
        if (!c0om7.LIZJ.LJI("is_exist_matching_button").booleanValue()) {
            if (!zIsShowCombination) {
                str7 = "0";
            } else {
                str7 = ProfileManager.VERSION;
            }
            c0om7.LIZLLL("is_exist_matching_button", str7);
        }
        if (zIsShowCombination && combinationId != null) {
            c0om7.LIZLLL("combination_id", combinationId);
        }
        String realPrice = eCUIPromotion.getRealPrice();
        String costPrice = eCUIPromotion.getCostPrice();
        String logid = eCUIPromotion.getLogid();
        if (realPrice != null) {
            c0om7.LIZLLL("real_price", realPrice);
        }
        if (costPrice != null) {
            c0om7.LIZLLL("cost_price", costPrice);
        }
        if (logid != null) {
            c0om7.LIZLLL("logid", logid);
        }
        String fontScale = (String) ECLiveLargeModeConfigHelper.LIZ.getValue();
        Intrinsics.checkNotNullParameter(fontScale, "fontScale");
        c0om7.LIZLLL("ec_live_font_scale", fontScale);
        if (str3 != null) {
            c0om7.LIZLLL("bst_group_type", str3);
        }
        if (LoaderUtils.INSTANCE.isNotNullOrEmpty("bst_tag")) {
            c0om7.LIZLLL("bst_tag", "bst_tag");
        }
        if (EComABUtils.isRitTagBuryingOptEnable()) {
            Pair pairLIZ = C0OP1.LIZ(eCUIPromotion);
            List list = (List) pairLIZ.getFirst();
            List list2 = (List) pairLIZ.getSecond();
            if (!list.isEmpty()) {
                c0om7.LIZLLL("tag_code_list", list.toString());
            }
            if (!list2.isEmpty()) {
                c0om7.LIZLLL("live_tag_list", list2.toString());
            }
        }
        if (iLiveRoomInfo instanceof InterfaceC624370OUe) {
            if (str2 != null) {
                c0om7.LIZLLL("screen_type", str2);
            }
            c0om7.LJIIJJI(map2);
            c0om7.LIZLLL("duration", ((InterfaceC624370OUe) iLiveRoomInfo).LIZIZ());
        }
        c0om7.LJIIJ(str);
        if (eCUIPromotion.isPreSale()) {
            str8 = ProfileManager.VERSION;
        }
        c0om7.LIZJ.LIZJ("upfront_presell", str8);
        c0om7.LJIIIZ(map);
        StandardEventTrack standardEventTrack = eCUIPromotion.getStandardEventTrack();
        if (standardEventTrack != null) {
            trackParamsJSONStr = standardEventTrack.getTrackParamsJSONStr();
        }
        c0om7.LIZLLL("standard_track_param", trackParamsJSONStr);
        return c0om7;
    }
}
