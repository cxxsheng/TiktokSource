package com.bytedance.android.livesdk.livecommerce.ab;

import X.C1358710lLu;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.model.LivePromotionListStreamOptConfig;
import com.bytedance.android.livesdk.livecommerce.room.utils.instant.InstantTypePreloadConfig;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.data.ExplainCardPopStrategyConfig;
import com.bytedance.android.livesdk.livecommerce.utils.ECLiveFpsOptConfig;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class ECLiveABUtils {
    public static final ECLiveABUtils INSTANCE = new ECLiveABUtils();
    public static final Lazy ENABLE_REQUEST_INTERACTION$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(99));
    public static final Lazy EC_LIVE_LIST_ACCESS_ENABLE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(76));
    public static final Lazy EC_LIVE_LIST_ACCESS_CHANNELS$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(75));
    public static final Lazy ENABLE_SHOW_SHOPPING_CART_ANIM$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(100));
    public static final Lazy LIST_CARD_IMAGE_HEIGHT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(104));
    public static final Lazy LIST_CARD_CONTENT_VERTICAL_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(103));
    public static final Lazy enableLiveFixBottomSelect$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(108));
    public static final Lazy enableLiveFixFunctionHandlerAttached$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(109));
    public static final Lazy enableLiveAnimControllerNotChangeThread$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(107));
    public static final Lazy ECOM_ENABLE_REPLAY_SUBTITLE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(247));
    public static final Lazy ECOM_ENABLE_REPLAY_INTERACTION$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(30));
    public static final Lazy EC_LIVE_ENTER_ROOM_RELATED_MATCH$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(68));
    public static final Lazy EC_LIVE_SKIN_LRU_CACHE_SIZE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(87));
    public static final Lazy EC_LIVE_ENABLE_LARGE_MODE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(66));
    public static final Lazy EC_LIVE_RELATED_INFO_MAX_LENGTH$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(84));
    public static final Lazy EC_LIVE_ENABLE_CARD_ADAPTATION$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(63));
    public static final Lazy EC_LIVE_ENABLE_CARD_POP_RECV_REFRESH$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(64));
    public static final Lazy EC_LIVE_CARD_HOT_ATMOSPHERE_EXTEND_TIME$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(60));
    public static final Lazy EC_LIVE_CARD_OBSCURED_EXTEND_TIME$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(61));
    public static final Lazy EC_LIVE_CARD_POPUP_STRATEGY$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(62));
    public static final Lazy EC_LIVE_LIST_STREAM_OPT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(79));
    public static final Lazy ENABLE_LIST_STREAM_MONITOR$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(97));
    public static final Lazy ENABLE_LIST_COMPLETE_DATA_FIX$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(96));
    public static final Lazy EC_LIVE_CARD_ADAPTATION_WHITE_LIST$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(59));
    public static final Lazy ECOM_LIVE_CART_CARD_LINKED_ANIM_V2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(33));
    public static final Lazy ENABLE_FIX_LIST_SCROLL_BOTTOM$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(93));
    public static final Lazy EC_LIVE_LIST_USE_PROMOTION_V2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(80));
    public static final Lazy ENABLE_CONVERTER_OPT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(91));
    public static final Lazy ENABLE_CONTROLLER_OPT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(90));
    public static final Lazy FIX_CONTROLLER_STATE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(101));
    public static final Lazy FIX_LIVE_ROOM_ENTRANCE_INFO$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(102));
    public static final Lazy ENABLE_KMP_POP_CARD$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(95));
    public static final Lazy EC_LIVE_POP_CARD_SLICE_TEMPLATE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(249));
    public static final Lazy ENABLE_LIVE_API_OPT_2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(98));
    public static final Lazy ECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(34));
    public static final Lazy LIST_FPS_OPT_CONFIG$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(105));
    public static final Lazy LIVE_CARD_SHOW_OPT_TYPE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(106));
    public static final Lazy ENABLE_INSTANT_ROOM_QUERY_RELATED_CARD$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(94));
    public static final Lazy INSTANT_ROOM_PRELOAD_CONFIG$delegate = LazyKt__LazyJVMKt.lazy((ECLiveABUtils$INSTANT_ROOM_PRELOAD_CONFIG$2) new Function0<Map<Integer, ? extends List<? extends String>>>() { // from class: com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils$INSTANT_ROOM_PRELOAD_CONFIG$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Integer, ? extends List<? extends String>> invoke() {
            boolean z;
            String instantRoomPreloadConfig = EComABUtils.getInstantRoomPreloadConfig();
            if (instantRoomPreloadConfig != null) {
                if (instantRoomPreloadConfig.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    instantRoomPreloadConfig = null;
                }
                if (instantRoomPreloadConfig != null) {
                    try {
                        List<InstantTypePreloadConfig> list = (List) new Gson().fromJson(instantRoomPreloadConfig, new TypeToken<List<? extends InstantTypePreloadConfig>>() { // from class: X.01Ul
                        }.getType());
                        if (list != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                            for (InstantTypePreloadConfig instantTypePreloadConfig : list) {
                                Integer numValueOf = Integer.valueOf(instantTypePreloadConfig.getInstantType());
                                List<String> channels = instantTypePreloadConfig.getChannels();
                                if (channels == null) {
                                    channels = CollectionsKt__CollectionsKt.emptyList();
                                }
                                Pair pair = TuplesKt.to(numValueOf, channels);
                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            }
                            return linkedHashMap;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.ut.ins4.ECLiveInstantPreloadManager$Companion", "getInstantRoomPreloadConfigMap", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
            }
            return null;
        }
    });
    public static final Lazy INSTANT_ROOM_FUNC_MAP$delegate = LazyKt__LazyJVMKt.lazy((ECLiveABUtils$INSTANT_ROOM_FUNC_MAP$2) new Function0<Map<String, ? extends List<? extends Integer>>>() { // from class: com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils$INSTANT_ROOM_FUNC_MAP$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends List<? extends Integer>> invoke() {
            Object objEmptyMap = MapsKt__MapsKt.emptyMap();
            try {
                Object objFromJson = new Gson().fromJson(EComABUtils.getInstantRoomFuncMap(), new TypeToken<Map<String, ? extends List<? extends Integer>>>() { // from class: X.01Re
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                objEmptyMap = objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ab.ECLiveABUtils$INSTANT_ROOM_FUNC_MAP$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            return (Map) objEmptyMap;
        }
    });
    public static final Lazy ECOM_LIVE_ACTIVITY_LABEL_STOCK$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(32));
    public static final Lazy ECOM_LIVE_ROUTE_NEW$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(47));
    public static final Lazy ECOM_LIVE_ROUTE_RULE_NORMAL$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(49));
    public static final Lazy ECOM_LIVE_ROUTE_RULE_HEAT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(48));
    public static final Lazy ECOM_LIVE_OTHER_TAB_SHOW_TOP_EXPLAIN_CARD$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(45));
    public static final Lazy ECOM_LIVE_EXPLAIN_BAR_SHOW_IN_ALL_TAB$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(38));
    public static final Lazy ECOM_LIVE_EXPLAIN_BAR_SHOW_UNDER_TOP_EXPLAIN$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(40));
    public static final Lazy ECOM_LIVE_EXPLAIN_BAR_SHOW_IN_OTHER_TAB$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(39));
    public static final Lazy ECOM_LIVE_OLD_EXPLAIN_BAR_SHOW_IN_OTHER_TAB$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(44));
    public static final Lazy ECOM_LIVE_ENABLE_EXPLAIN_BAR$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(35));
    public static final Lazy ECOM_LIVE_BLOCK_EXPLAIN_BAR_BY_INSTANT_TYPE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(248));
    public static final Lazy ECOM_LIVE_PROMOTION_LIST_HINT_HAR_OPT_CONFIG$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(46));
    public static final Lazy ECOM_LIVE_ENABLE_TOP_PROMOTION_APPEND_LISTLEVELSTATE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(37));
    public static final Lazy ECOM_LIVE_FIX_PROMOTION_LIST_UPDATE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(42));
    public static final Lazy ECOM_LIVE_FIX_RELATED_PROMOTION_LIST_UPDATE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(43));
    public static final Lazy ECOM_TRYON_CLICK_AREA$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(51));
    public static final Lazy ECOM_LIVE_FIX_PROMOTION_FOOTER_VIEW_BG_SIZE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(41));
    public static final Lazy ECOM_LIST_VIBE_V2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(31));
    public static final Lazy ECOM_DETAIL_SHOW_HOT_ATMOSPHERE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(28));
    public static final Lazy EC_LIVE_ANCHOR_FLASH_PANEL_EXPLAIN_URL$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(54));
    public static final Lazy EC_LIVE_USE_NEW_FLASH_DIALOG$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(89));
    public static final Lazy ECOM_PDP_PANEL_CLEAR_LIVE_PENDANT_TYPE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(50));
    public static final Lazy EC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(69));
    public static final Lazy EC_LIVE_ADD_CART_ANIMATION_OPT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(52));
    public static final Lazy EC_LIVE_ADD_CART_ANIMATION_RETAIL_OPT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(53));
    public static final Lazy EC_LIVE_LIST_CARD_TAG_SDK_CACHE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(77));
    public static final Lazy EC_LIVE_ENABLE_ENTER_ROOM_PRELOAD_RESOURCE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(65));
    public static final Lazy EC_LIVE_FIX_TAG_COUNTDOWN_GONE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(72));
    public static final Lazy EC_LIVE_FORBID_PREVIEW_CONTROLLER$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(73));
    public static final Lazy ENABLE_EC_LIVE_CONTROLLER_MONITOR$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(92));
    public static final Lazy ECOM_LIVE_ENABLE_RELATED_INFO_UPDATE_DEDUPLICATE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(36));
    public static final Lazy EC_LIVE_FIX_PROMOTION_CARD_LABEL$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(70));
    public static final Lazy ECOM_DISABLE_LEGACY_LOAD_COUPON_LOGIC$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(29));
    public static final Lazy EC_LIVE_FIX_RELATED_INFO$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(71));
    public static final Lazy EC_LIVE_LIST_HEADER_EXTRA_PADDING_ENABLE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(78));
    public static final Lazy EC_LIVE_OPT_EC_TAG_PERF$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(82));
    public static final Lazy EC_LIVE_OPT_EC_TAG_PRELOAD_NUM$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(83));
    public static final Lazy EC_LIVE_OPT_EC_TAG_GROUP_PRELOAD_NUM$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(81));
    public static final Lazy EC_LIVE_ENABLE_PROMOTION_TRACKER$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(67));
    public static final Lazy EC_LIVE_REPORT_PLATFORM_MAX_LENGTH$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(86));
    public static final Lazy EC_LIVE_ATMOSPHERE_OPT_SWITCH$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(56));
    public static final Lazy EC_LIVE_JUMPDISPATCHER_OOM_FIX$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(74));
    public static final Lazy EC_LIVE_ATMOSPHERE_UI_CONFIG$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(57));
    public static final Lazy EC_LIVE_USE_NEW_ANCHOR_FLASH_SALE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(88));
    public static final Lazy EC_LIVE_ANCHOR_FLASH_PURCHASE_PUBLISH_URL$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(55));
    public static final Lazy EC_LIVE_AUCTION_CARD_REPORT_PATH$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(58));
    public static final Lazy EC_LIVE_REPLACE_TOP_PROMOTION_OPT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(85));

    public final Boolean getECOM_DETAIL_SHOW_HOT_ATMOSPHERE() {
        return (Boolean) ECOM_DETAIL_SHOW_HOT_ATMOSPHERE$delegate.getValue();
    }

    public final boolean getECOM_DISABLE_LEGACY_LOAD_COUPON_LOGIC() {
        return ((Boolean) ECOM_DISABLE_LEGACY_LOAD_COUPON_LOGIC$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_ENABLE_REPLAY_INTERACTION() {
        return ((Boolean) ECOM_ENABLE_REPLAY_INTERACTION$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_ENABLE_REPLAY_SUBTITLE() {
        return ((Boolean) ECOM_ENABLE_REPLAY_SUBTITLE$delegate.getValue()).booleanValue();
    }

    public final Boolean getECOM_LIST_VIBE_V2() {
        return (Boolean) ECOM_LIST_VIBE_V2$delegate.getValue();
    }

    public final boolean getECOM_LIVE_ACTIVITY_LABEL_STOCK() {
        return ((Boolean) ECOM_LIVE_ACTIVITY_LABEL_STOCK$delegate.getValue()).booleanValue();
    }

    public final ArrayList<String> getECOM_LIVE_BLOCK_EXPLAIN_BAR_BY_INSTANT_TYPE() {
        Object value = ECOM_LIVE_BLOCK_EXPLAIN_BAR_BY_INSTANT_TYPE$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ArrayList) value;
    }

    public final boolean getECOM_LIVE_CART_CARD_LINKED_ANIM_V2() {
        return ((Boolean) ECOM_LIVE_CART_CARD_LINKED_ANIM_V2$delegate.getValue()).booleanValue();
    }

    public final int getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() {
        return ((Number) ECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING$delegate.getValue()).intValue();
    }

    public final boolean getECOM_LIVE_ENABLE_EXPLAIN_BAR() {
        return ((Boolean) ECOM_LIVE_ENABLE_EXPLAIN_BAR$delegate.getValue()).booleanValue();
    }

    public final Boolean getECOM_LIVE_ENABLE_RELATED_INFO_UPDATE_DEDUPLICATE() {
        return (Boolean) ECOM_LIVE_ENABLE_RELATED_INFO_UPDATE_DEDUPLICATE$delegate.getValue();
    }

    public final boolean getECOM_LIVE_ENABLE_TOP_PROMOTION_APPEND_LISTLEVELSTATE() {
        return ((Boolean) ECOM_LIVE_ENABLE_TOP_PROMOTION_APPEND_LISTLEVELSTATE$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_LIVE_EXPLAIN_BAR_SHOW_IN_ALL_TAB() {
        return ((Boolean) ECOM_LIVE_EXPLAIN_BAR_SHOW_IN_ALL_TAB$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_LIVE_EXPLAIN_BAR_SHOW_IN_OTHER_TAB() {
        return ((Boolean) ECOM_LIVE_EXPLAIN_BAR_SHOW_IN_OTHER_TAB$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_LIVE_EXPLAIN_BAR_SHOW_UNDER_TOP_EXPLAIN() {
        return ((Boolean) ECOM_LIVE_EXPLAIN_BAR_SHOW_UNDER_TOP_EXPLAIN$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_LIVE_FIX_PROMOTION_FOOTER_VIEW_BG_SIZE() {
        return ((Boolean) ECOM_LIVE_FIX_PROMOTION_FOOTER_VIEW_BG_SIZE$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_LIVE_FIX_PROMOTION_LIST_UPDATE() {
        return ((Boolean) ECOM_LIVE_FIX_PROMOTION_LIST_UPDATE$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_LIVE_FIX_RELATED_PROMOTION_LIST_UPDATE() {
        return ((Boolean) ECOM_LIVE_FIX_RELATED_PROMOTION_LIST_UPDATE$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_LIVE_OLD_EXPLAIN_BAR_SHOW_IN_OTHER_TAB() {
        return ((Boolean) ECOM_LIVE_OLD_EXPLAIN_BAR_SHOW_IN_OTHER_TAB$delegate.getValue()).booleanValue();
    }

    public final boolean getECOM_LIVE_OTHER_TAB_SHOW_TOP_EXPLAIN_CARD() {
        return ((Boolean) ECOM_LIVE_OTHER_TAB_SHOW_TOP_EXPLAIN_CARD$delegate.getValue()).booleanValue();
    }

    public final C1358710lLu getECOM_LIVE_PROMOTION_LIST_HINT_HAR_OPT_CONFIG() {
        Object value = ECOM_LIVE_PROMOTION_LIST_HINT_HAR_OPT_CONFIG$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1358710lLu) value;
    }

    public final boolean getECOM_LIVE_ROUTE_NEW() {
        return ((Boolean) ECOM_LIVE_ROUTE_NEW$delegate.getValue()).booleanValue();
    }

    public final Map<String, String> getECOM_LIVE_ROUTE_RULE_HEAT() {
        return (Map) ECOM_LIVE_ROUTE_RULE_HEAT$delegate.getValue();
    }

    public final Map<String, String> getECOM_LIVE_ROUTE_RULE_NORMAL() {
        return (Map) ECOM_LIVE_ROUTE_RULE_NORMAL$delegate.getValue();
    }

    public final Integer getECOM_PDP_PANEL_CLEAR_LIVE_PENDANT_TYPE() {
        return (Integer) ECOM_PDP_PANEL_CLEAR_LIVE_PENDANT_TYPE$delegate.getValue();
    }

    public final Boolean getECOM_TRYON_CLICK_AREA() {
        return (Boolean) ECOM_TRYON_CLICK_AREA$delegate.getValue();
    }

    public final Integer getEC_LIVE_ADD_CART_ANIMATION_OPT() {
        return (Integer) EC_LIVE_ADD_CART_ANIMATION_OPT$delegate.getValue();
    }

    public final Integer getEC_LIVE_ADD_CART_ANIMATION_RETAIL_OPT() {
        return (Integer) EC_LIVE_ADD_CART_ANIMATION_RETAIL_OPT$delegate.getValue();
    }

    public final String getEC_LIVE_ANCHOR_FLASH_PANEL_EXPLAIN_URL() {
        return (String) EC_LIVE_ANCHOR_FLASH_PANEL_EXPLAIN_URL$delegate.getValue();
    }

    public final String getEC_LIVE_ANCHOR_FLASH_PURCHASE_PUBLISH_URL() {
        return (String) EC_LIVE_ANCHOR_FLASH_PURCHASE_PUBLISH_URL$delegate.getValue();
    }

    public final boolean getEC_LIVE_ATMOSPHERE_OPT_SWITCH() {
        return ((Boolean) EC_LIVE_ATMOSPHERE_OPT_SWITCH$delegate.getValue()).booleanValue();
    }

    public final String getEC_LIVE_ATMOSPHERE_UI_CONFIG() {
        return (String) EC_LIVE_ATMOSPHERE_UI_CONFIG$delegate.getValue();
    }

    public final String getEC_LIVE_AUCTION_CARD_REPORT_PATH() {
        return (String) EC_LIVE_AUCTION_CARD_REPORT_PATH$delegate.getValue();
    }

    public final List<String> getEC_LIVE_CARD_ADAPTATION_WHITE_LIST() {
        return (List) EC_LIVE_CARD_ADAPTATION_WHITE_LIST$delegate.getValue();
    }

    public final long getEC_LIVE_CARD_HOT_ATMOSPHERE_EXTEND_TIME() {
        return ((Number) EC_LIVE_CARD_HOT_ATMOSPHERE_EXTEND_TIME$delegate.getValue()).longValue();
    }

    public final long getEC_LIVE_CARD_OBSCURED_EXTEND_TIME() {
        return ((Number) EC_LIVE_CARD_OBSCURED_EXTEND_TIME$delegate.getValue()).longValue();
    }

    public final ExplainCardPopStrategyConfig getEC_LIVE_CARD_POPUP_STRATEGY() {
        return (ExplainCardPopStrategyConfig) EC_LIVE_CARD_POPUP_STRATEGY$delegate.getValue();
    }

    public final int getEC_LIVE_ENABLE_CARD_ADAPTATION() {
        return ((Number) EC_LIVE_ENABLE_CARD_ADAPTATION$delegate.getValue()).intValue();
    }

    public final int getEC_LIVE_ENABLE_CARD_POP_RECV_REFRESH() {
        return ((Number) EC_LIVE_ENABLE_CARD_POP_RECV_REFRESH$delegate.getValue()).intValue();
    }

    public final boolean getEC_LIVE_ENABLE_ENTER_ROOM_PRELOAD_RESOURCE() {
        return ((Boolean) EC_LIVE_ENABLE_ENTER_ROOM_PRELOAD_RESOURCE$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_ENABLE_LARGE_MODE() {
        return ((Boolean) EC_LIVE_ENABLE_LARGE_MODE$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_ENABLE_PROMOTION_TRACKER() {
        return ((Boolean) EC_LIVE_ENABLE_PROMOTION_TRACKER$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_ENTER_ROOM_RELATED_MATCH() {
        return ((Boolean) EC_LIVE_ENTER_ROOM_RELATED_MATCH$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD() {
        return ((Boolean) EC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_FIX_PROMOTION_CARD_LABEL() {
        return ((Boolean) EC_LIVE_FIX_PROMOTION_CARD_LABEL$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_FIX_RELATED_INFO() {
        return ((Boolean) EC_LIVE_FIX_RELATED_INFO$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_FIX_TAG_COUNTDOWN_GONE() {
        return ((Boolean) EC_LIVE_FIX_TAG_COUNTDOWN_GONE$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_JUMPDISPATCHER_OOM_FIX() {
        return ((Boolean) EC_LIVE_JUMPDISPATCHER_OOM_FIX$delegate.getValue()).booleanValue();
    }

    public final List<String> getEC_LIVE_LIST_ACCESS_CHANNELS() {
        return (List) EC_LIVE_LIST_ACCESS_CHANNELS$delegate.getValue();
    }

    public final boolean getEC_LIVE_LIST_ACCESS_ENABLE() {
        return ((Boolean) EC_LIVE_LIST_ACCESS_ENABLE$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_LIST_CARD_TAG_SDK_CACHE() {
        return ((Boolean) EC_LIVE_LIST_CARD_TAG_SDK_CACHE$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_LIST_HEADER_EXTRA_PADDING_ENABLE() {
        return ((Boolean) EC_LIVE_LIST_HEADER_EXTRA_PADDING_ENABLE$delegate.getValue()).booleanValue();
    }

    public final LivePromotionListStreamOptConfig getEC_LIVE_LIST_STREAM_OPT() {
        return (LivePromotionListStreamOptConfig) EC_LIVE_LIST_STREAM_OPT$delegate.getValue();
    }

    public final boolean getEC_LIVE_LIST_USE_PROMOTION_V2() {
        return ((Boolean) EC_LIVE_LIST_USE_PROMOTION_V2$delegate.getValue()).booleanValue();
    }

    public final boolean getEC_LIVE_OPT_EC_TAG_PERF() {
        return ((Boolean) EC_LIVE_OPT_EC_TAG_PERF$delegate.getValue()).booleanValue();
    }

    public final List<String> getEC_LIVE_POP_CARD_SLICE_TEMPLATE() {
        Object value = EC_LIVE_POP_CARD_SLICE_TEMPLATE$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (List) value;
    }

    public final int getEC_LIVE_RELATED_INFO_MAX_LENGTH() {
        return ((Number) EC_LIVE_RELATED_INFO_MAX_LENGTH$delegate.getValue()).intValue();
    }

    public final Boolean getEC_LIVE_REPLACE_TOP_PROMOTION_OPT() {
        return (Boolean) EC_LIVE_REPLACE_TOP_PROMOTION_OPT$delegate.getValue();
    }

    public final Integer getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH() {
        return (Integer) EC_LIVE_REPORT_PLATFORM_MAX_LENGTH$delegate.getValue();
    }

    public final int getEC_LIVE_SKIN_LRU_CACHE_SIZE() {
        return ((Number) EC_LIVE_SKIN_LRU_CACHE_SIZE$delegate.getValue()).intValue();
    }

    public final Boolean getEC_LIVE_USE_NEW_ANCHOR_FLASH_SALE() {
        return (Boolean) EC_LIVE_USE_NEW_ANCHOR_FLASH_SALE$delegate.getValue();
    }

    public final Boolean getEC_LIVE_USE_NEW_FLASH_DIALOG() {
        return (Boolean) EC_LIVE_USE_NEW_FLASH_DIALOG$delegate.getValue();
    }

    public final boolean getENABLE_CONTROLLER_OPT() {
        return ((Boolean) ENABLE_CONTROLLER_OPT$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_CONVERTER_OPT() {
        return ((Boolean) ENABLE_CONVERTER_OPT$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_EC_LIVE_CONTROLLER_MONITOR() {
        return ((Boolean) ENABLE_EC_LIVE_CONTROLLER_MONITOR$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_FIX_LIST_SCROLL_BOTTOM() {
        return ((Boolean) ENABLE_FIX_LIST_SCROLL_BOTTOM$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_INSTANT_ROOM_QUERY_RELATED_CARD() {
        return ((Boolean) ENABLE_INSTANT_ROOM_QUERY_RELATED_CARD$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_LIST_COMPLETE_DATA_FIX() {
        return ((Boolean) ENABLE_LIST_COMPLETE_DATA_FIX$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_LIST_STREAM_MONITOR() {
        return ((Boolean) ENABLE_LIST_STREAM_MONITOR$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_LIVE_API_OPT_2() {
        return ((Boolean) ENABLE_LIVE_API_OPT_2$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_REQUEST_INTERACTION() {
        return ((Boolean) ENABLE_REQUEST_INTERACTION$delegate.getValue()).booleanValue();
    }

    public final boolean getENABLE_SHOW_SHOPPING_CART_ANIM() {
        return ((Boolean) ENABLE_SHOW_SHOPPING_CART_ANIM$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableLiveAnimControllerNotChangeThread() {
        return ((Boolean) enableLiveAnimControllerNotChangeThread$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableLiveFixBottomSelect() {
        return ((Boolean) enableLiveFixBottomSelect$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableLiveFixFunctionHandlerAttached() {
        return ((Boolean) enableLiveFixFunctionHandlerAttached$delegate.getValue()).booleanValue();
    }

    public final boolean getFIX_CONTROLLER_STATE() {
        return ((Boolean) FIX_CONTROLLER_STATE$delegate.getValue()).booleanValue();
    }

    public final Boolean getFIX_LIVE_ROOM_ENTRANCE_INFO() {
        return (Boolean) FIX_LIVE_ROOM_ENTRANCE_INFO$delegate.getValue();
    }

    public final Map<String, List<Integer>> getINSTANT_ROOM_FUNC_MAP() {
        return (Map) INSTANT_ROOM_FUNC_MAP$delegate.getValue();
    }

    public final Map<Integer, List<String>> getINSTANT_ROOM_PRELOAD_CONFIG() {
        return (Map) INSTANT_ROOM_PRELOAD_CONFIG$delegate.getValue();
    }

    public final int getLIST_CARD_CONTENT_VERTICAL_MARGIN() {
        return ((Number) LIST_CARD_CONTENT_VERTICAL_MARGIN$delegate.getValue()).intValue();
    }

    public final int getLIST_CARD_IMAGE_HEIGHT() {
        return ((Number) LIST_CARD_IMAGE_HEIGHT$delegate.getValue()).intValue();
    }

    public final ECLiveFpsOptConfig getLIST_FPS_OPT_CONFIG() {
        Object value = LIST_FPS_OPT_CONFIG$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ECLiveFpsOptConfig) value;
    }

    public final int getLIVE_CARD_SHOW_OPT_TYPE() {
        return ((Number) LIVE_CARD_SHOW_OPT_TYPE$delegate.getValue()).intValue();
    }

    public final boolean getEC_LIVE_FORBID_PREVIEW_CONTROLLER() {
        Object value = EC_LIVE_FORBID_PREVIEW_CONTROLLER$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    public final int getEC_LIVE_OPT_EC_TAG_GROUP_PRELOAD_NUM() {
        Object value = EC_LIVE_OPT_EC_TAG_GROUP_PRELOAD_NUM$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Number) value).intValue();
    }

    public final int getEC_LIVE_OPT_EC_TAG_PRELOAD_NUM() {
        Object value = EC_LIVE_OPT_EC_TAG_PRELOAD_NUM$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Number) value).intValue();
    }

    public final boolean getENABLE_KMP_POP_CARD() {
        Object value = ENABLE_KMP_POP_CARD$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }
}
