package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0OIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621410OIu {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZLLL(final C622090OLk c622090OLk, final String str, final Map map, final boolean z) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            AsyncTaskKt.asyncEventWithoutLibra("list_tag_event", new Runnable() { // from class: X.0OIv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("livesdk_click_");
                        sb.append(str);
                        C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), BaseParamsKt.orEmpty(c622090OLk));
                        c622230OLy.LIZJ("click_area", "live_list");
                        c622230OLy.LIZLLL(map);
                        c622230OLy.LJII(null);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("livesdk_show_");
                    sb2.append(str);
                    C622230OLy c622230OLy2 = new C622230OLy(StringBuilderCache.release(sb2), BaseParamsKt.orEmpty(c622090OLk));
                    c622230OLy2.LIZJ("click_area", "live_list");
                    c622230OLy2.LIZLLL(map);
                    c622230OLy2.LJII(null);
                }
            });
        }
    }

    @JvmStatic
    public static final void LIZIZ(boolean z, Object page, Map<String, String> map, C0OIQ authorReputation, C622090OLk c622090OLk) {
        String str;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(authorReputation, "authorReputation");
        if (z) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b0715.c9204.d8210", Boolean.FALSE);
            btmItemBuilder.withBtmPage(page);
            String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
            C622230OLy c622230OLy = new C622230OLy("livesdk_influence_entrance_click", BaseParamsKt.orEmpty(c622090OLk));
            c622230OLy.LIZJ("btm_id", strCreateBtmId);
            c622230OLy.LJII(null);
            return;
        }
        C622230OLy c622230OLy2 = new C622230OLy("author_sell_score_show", BaseParamsKt.orEmpty(c622090OLk));
        c622230OLy2.LIZJ("subject", "user");
        if (map != null) {
            str = map.get("broadcast_id");
        } else {
            str = null;
        }
        c622230OLy2.LIZJ("author_id", str);
        c622230OLy2.LIZJ("score", String.valueOf(authorReputation.LIZIZ));
        c622230OLy2.LIZJ("page_name", "live");
        c622230OLy2.LJII(null);
    }

    @JvmStatic
    public static final void LIZ(int i, String trackName, Map<String, String> map, String str, Map<String, String> map2, C622090OLk c622090OLk) {
        String enterMethod;
        String enterFromMerge;
        Function0<Boolean> function0;
        String authorId;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(trackName, "trackName");
        Object obj = 0;
        LiveRoomParams liveRoomParams = null;
        String strTake = null;
        String strCreateBtmId = "";
        if (i != 14) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_click_");
            sb.append(trackName);
            C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), BaseParamsKt.orEmpty(c622090OLk));
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 8) {
                            if (i != 9) {
                                if (i != 12) {
                                    if (i == 6) {
                                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                                        str2 = "a1.b0715.c9204.d5954";
                                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b0715.c9204.d5954", Boolean.FALSE);
                                        if (map2 != null && (str7 = map2.get("btm_page_id")) != null) {
                                            obj = str7;
                                        }
                                        btmItemBuilder.withPageFinder(PageFinder.via(obj));
                                        strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                                    } else {
                                        str2 = "a1.b0715.c9204.d838700";
                                    }
                                } else {
                                    BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                                    str2 = "a1.b0715.c9204.d8081";
                                    BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b0715.c9204.d8081", Boolean.FALSE);
                                    if (map2 != null && (str6 = map2.get("btm_page_id")) != null) {
                                        obj = str6;
                                    }
                                    btmItemBuilder2.withPageFinder(PageFinder.via(obj));
                                    strCreateBtmId = btmSDK2.createBtmId(btmItemBuilder2.build());
                                    c622230OLy.LIZJ("click_area", "top");
                                }
                            } else {
                                c622230OLy.LIZJ("consultation_type", "anchor");
                                str2 = "a1.b0715.c9204.d22364";
                            }
                        } else {
                            str2 = "a1.b0715.c9204.d052621";
                        }
                    } else {
                        BtmSDK btmSDK3 = BtmSDK.INSTANCE;
                        str2 = "a1.b0715.c9204.d5770";
                        BtmItemBuilder btmItemBuilder3 = new BtmItemBuilder("a1.b0715.c9204.d5770", Boolean.FALSE);
                        if (map2 != null && (str5 = map2.get("btm_page_id")) != null) {
                            strCreateBtmId = str5;
                        }
                        btmItemBuilder3.withPageFinder(PageFinder.via(strCreateBtmId));
                        strCreateBtmId = btmSDK3.createBtmId(btmItemBuilder3.build());
                    }
                } else {
                    BtmSDK btmSDK4 = BtmSDK.INSTANCE;
                    str2 = "a1.b0715.c9204.d1198";
                    BtmItemBuilder btmItemBuilder4 = new BtmItemBuilder("a1.b0715.c9204.d1198", Boolean.FALSE);
                    if (map2 != null && (str4 = map2.get("btm_page_id")) != null) {
                        strCreateBtmId = str4;
                    }
                    btmItemBuilder4.withPageFinder(PageFinder.via(strCreateBtmId));
                    strCreateBtmId = btmSDK4.createBtmId(btmItemBuilder4.build());
                }
            } else {
                c622230OLy.LIZJ("consultation_type", "shop");
                BtmSDK btmSDK5 = BtmSDK.INSTANCE;
                str2 = "a1.b0715.c9204.d6819";
                BtmItemBuilder btmItemBuilder5 = new BtmItemBuilder("a1.b0715.c9204.d6819", Boolean.FALSE);
                if (map2 != null && (str3 = map2.get("btm_page_id")) != null) {
                    strCreateBtmId = str3;
                }
                btmItemBuilder5.withPageFinder(PageFinder.via(strCreateBtmId));
                btmItemBuilder5.setEnterPageTimes(2);
                strCreateBtmId = btmSDK5.createBtmId(btmItemBuilder5.build());
            }
            if (StringUtilsKt.takeIfNotEmpty(strCreateBtmId) != null) {
                c622230OLy.LIZJ("btm_id", strCreateBtmId);
            }
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (eCLiveABUtils.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
                if (str != null) {
                    Integer ec_live_report_platform_max_length = eCLiveABUtils.getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH();
                    Intrinsics.checkNotNullExpressionValue(ec_live_report_platform_max_length, "<get-EC_LIVE_REPORT_PLATFORM_MAX_LENGTH>(...)");
                    strTake = StringsKt___StringsKt.take(str, ec_live_report_platform_max_length.intValue());
                }
                c622230OLy.LIZJ("schema", strTake);
            }
            c622230OLy.LIZ(0, "list_top_display_status");
            c622230OLy.LIZLLL(map);
            c622230OLy.LJII(str2);
            return;
        }
        if (c622090OLk != null) {
            liveRoomParams = (LiveRoomParams) c622090OLk.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        }
        C622230OLy c622230OLy2 = new C622230OLy("search_box_click", BaseParamsKt.orEmpty(c622090OLk));
        c622230OLy2.LIZJ("enter_from", "search_live_product");
        if (liveRoomParams == null || (enterMethod = liveRoomParams.getEnterMethod()) == null) {
            enterMethod = "";
        }
        c622230OLy2.LIZJ("enter_from_method", enterMethod);
        if (liveRoomParams == null || (enterFromMerge = liveRoomParams.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        c622230OLy2.LIZJ("enter_from_second", enterFromMerge);
        if (liveRoomParams != null && (authorId = liveRoomParams.getAuthorId()) != null) {
            strCreateBtmId = authorId;
        }
        c622230OLy2.LIZJ("author_id", strCreateBtmId);
        c622230OLy2.LIZJ("is_search_button", ProfileManager.VERSION);
        c622230OLy2.LIZJ("page_name", "live_product_detail");
        c622230OLy2.LIZJ("group_id", C622130OLo.LJIIJJI("room_id"));
        c622230OLy2.LIZJ("search_entrance_style", "icon");
        c622230OLy2.LIZJ("click_area", "button");
        c622230OLy2.LIZ(0, "list_top_display_status");
        if (c622090OLk != null && (function0 = c622090OLk.g) != null) {
            Boolean boolValueOf = Boolean.valueOf(function0.invoke().booleanValue());
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                c622230OLy2.LIZJ("page_name", "live_instant_store");
            }
        }
        c622230OLy2.LJII("a1.b0715.c9204.d70073");
    }

    @JvmStatic
    public static final void LIZJ(final C622090OLk c622090OLk, final String anchorId, final String btmId, final String type, final String area, final String entranceLocation, final String str, final Map map, final boolean z) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(entranceLocation, "entranceLocation");
        AsyncTaskKt.asyncEventWithoutLibra("list_shop_info_event", new Runnable() { // from class: X.0OLm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveRoomParams liveRoomParams;
                String str2;
                String enterMethod;
                String enterFromMerge;
                String roomId;
                Function0<LivePromotionPageRoomInfo> function0;
                LivePromotionPageRoomInfo livePromotionPageRoomInfoInvoke;
                C622090OLk c622090OLk2 = c622090OLk;
                String strTake = null;
                if (c622090OLk2 != null) {
                    liveRoomParams = (LiveRoomParams) c622090OLk2.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                } else {
                    liveRoomParams = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_");
                if (z) {
                    str2 = "click";
                } else {
                    str2 = "show";
                }
                sb.append(str2);
                sb.append("_store_entrance");
                C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), BaseParamsKt.orEmpty(c622090OLk));
                c622230OLy.LIZJ("author_id", anchorId);
                c622230OLy.LIZJ("store_group_type", "live");
                if (liveRoomParams != null) {
                    enterMethod = liveRoomParams.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                c622230OLy.LIZJ("store_source_method", enterMethod);
                if (liveRoomParams != null) {
                    enterFromMerge = liveRoomParams.getEnterFromMerge();
                } else {
                    enterFromMerge = null;
                }
                c622230OLy.LIZJ("store_source_page", enterFromMerge);
                c622230OLy.LIZJ("entrance_location", entranceLocation);
                c622230OLy.LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI");
                c622230OLy.LIZJ("store_type", type);
                if (liveRoomParams != null) {
                    roomId = liveRoomParams.getRoomId();
                } else {
                    roomId = null;
                }
                c622230OLy.LIZJ("pre_room_id", roomId);
                c622230OLy.LIZJ("btm_id", btmId);
                boolean z2 = z;
                String str3 = area;
                String str4 = str;
                Map<String, String> map2 = map;
                C622090OLk c622090OLk3 = c622090OLk;
                if (z2) {
                    c622230OLy.LIZJ("list_click_area", str3);
                    c622230OLy.LIZ(0, "list_top_display_status");
                    ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
                    if (eCLiveABUtils.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
                        if (str4 != null) {
                            Integer ec_live_report_platform_max_length = eCLiveABUtils.getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH();
                            Intrinsics.checkNotNullExpressionValue(ec_live_report_platform_max_length, "<get-EC_LIVE_REPORT_PLATFORM_MAX_LENGTH>(...)");
                            strTake = StringsKt___StringsKt.take(str4, ec_live_report_platform_max_length.intValue());
                        }
                        c622230OLy.LIZJ("schema", strTake);
                    }
                } else {
                    c622230OLy.LIZJ("list_show_area", str3);
                }
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        c622230OLy.LIZJ(entry.getKey(), entry.getValue());
                    }
                }
                if (c622090OLk3 != null && (function0 = c622090OLk3.d) != null && (livePromotionPageRoomInfoInvoke = function0.invoke()) != null) {
                    c622230OLy.LIZJ("room_type", String.valueOf(livePromotionPageRoomInfoInvoke.getRoomType()));
                    c622230OLy.LIZJ("instant_room_type", String.valueOf(livePromotionPageRoomInfoInvoke.getInstantRoomType()));
                    String storeId = livePromotionPageRoomInfoInvoke.getStoreId();
                    if (storeId != null) {
                        c622230OLy.LIZJ("store_id", storeId);
                    }
                    String receiveAddressId = livePromotionPageRoomInfoInvoke.getReceiveAddressId();
                    if (receiveAddressId != null) {
                        c622230OLy.LIZJ("receive_address_id", receiveAddressId);
                    }
                    String addressType = livePromotionPageRoomInfoInvoke.getAddressType();
                    if (addressType != null) {
                        c622230OLy.LIZJ("address_type", addressType);
                    }
                    String addressStrategy = livePromotionPageRoomInfoInvoke.getAddressStrategy();
                    if (addressStrategy != null) {
                        c622230OLy.LIZJ("address_strategy_type", addressStrategy);
                    }
                }
                c622230OLy.LJII(btmId);
            }
        });
    }
}
