package X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedApiCacheConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedImagePrefetchConfig;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0DzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361400DzT {
    public static void LIZIZ(Context context) {
        IECMallFeedService iECMallFeedServiceLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (GULShowManager.LIZJ.getValue().booleanValue() && (iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ()) != null) {
            iECMallFeedServiceLIZJ.preload(context, "product_detail");
        }
    }

    @JvmStatic
    public static IECMallFeedComponent LIZ(final AnchorV4VM anchorV4VM, final Context context, String str) {
        String gulCacheId;
        ECMallFeedApiCacheConfig eCMallFeedApiCacheConfig;
        ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Number number;
        Number number2;
        Number number3;
        Integer numValueOf;
        Long lValueOf;
        Number number4;
        Number number5;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        CommonMeta commonMetaBl1 = anchorV4VM.bl1();
        if (commonMetaBl1 == null || (gulCacheId = commonMetaBl1.getGulCacheId()) == null || !(!StringsKt__StringsKt.isBlank(gulCacheId))) {
            gulCacheId = null;
        }
        IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
        if (iECMallFeedServiceLIZJ == null) {
            return null;
        }
        Integer numValueOf2 = Integer.valueOf(GULShowManager.LJFF.getValue().intValue());
        if (gulCacheId != null && GULShowManager.LIZLLL.getValue().booleanValue()) {
            Lazy<HashMap<String, Object>> lazy = GULShowManager.LJI;
            Object obj = lazy.getValue().get("capacity");
            if ((obj instanceof Number) && (number5 = (Number) obj) != null) {
                numValueOf = Integer.valueOf(number5.intValue());
            } else {
                numValueOf = null;
            }
            Object obj2 = lazy.getValue().get("valid_period");
            if ((obj2 instanceof Number) && (number4 = (Number) obj2) != null) {
                lValueOf = Long.valueOf(number4.longValue());
            } else {
                lValueOf = null;
            }
            eCMallFeedApiCacheConfig = new ECMallFeedApiCacheConfig(gulCacheId, numValueOf, lValueOf);
        } else {
            eCMallFeedApiCacheConfig = null;
        }
        if (GULShowManager.LJ.getValue().booleanValue()) {
            Lazy<HashMap<String, Object>> lazy2 = GULShowManager.LJII;
            Object obj3 = lazy2.getValue().get("image_prefetch_first_screen_enable");
            if (!(obj3 instanceof Boolean)) {
                obj3 = null;
            }
            Boolean bool = Boolean.TRUE;
            boolean zAreEqual = Intrinsics.areEqual(obj3, bool);
            Object obj4 = lazy2.getValue().get("image_prefetch_first_screen_count");
            if ((obj4 instanceof Number) && (number3 = (Number) obj4) != null) {
                iIntValue = number3.intValue();
            } else {
                iIntValue = 0;
            }
            Object obj5 = lazy2.getValue().get("image_prefetch_load_more_enable");
            if (!(obj5 instanceof Boolean)) {
                obj5 = null;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(obj5, bool);
            Object obj6 = lazy2.getValue().get("image_prefetch_load_more_count");
            if ((obj6 instanceof Number) && (number2 = (Number) obj6) != null) {
                iIntValue2 = number2.intValue();
            } else {
                iIntValue2 = 0;
            }
            Object obj7 = lazy2.getValue().get("image_prefetch_load_more_immediate");
            if ((obj7 instanceof Number) && (number = (Number) obj7) != null) {
                iIntValue3 = number.intValue();
            } else {
                iIntValue3 = 0;
            }
            eCMallFeedImagePrefetchConfig = new ECMallFeedImagePrefetchConfig(zAreEqual, iIntValue, zAreEqual2, iIntValue2, iIntValue3);
        } else {
            eCMallFeedImagePrefetchConfig = null;
        }
        return iECMallFeedServiceLIZJ.createFeedComponent(context, new ECMallFeedConfig("product_detail", str, numValueOf2, eCMallFeedApiCacheConfig, eCMallFeedImagePrefetchConfig, null, null, null, null, 3648), new IECMallFeedContainerAbility() { // from class: X.0CxM
            public Map<String, Object> a = new LinkedHashMap();

            @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
            public final boolean By() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
            public final boolean isDarkMode() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
            public final /* bridge */ /* synthetic */ InterfaceC587300Mtx mB() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
            public final LifecycleOwner lifecycleOwner() {
                LifecycleOwner lifecycleOwner = anchorV4VM.C2;
                if (lifecycleOwner == null) {
                    ComponentCallbacks2 componentCallbacks2FindActivity = ECUIExtensionsKt.findActivity(context);
                    Intrinsics.checkNotNull(componentCallbacks2FindActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    return (LifecycleOwner) componentCallbacks2FindActivity;
                }
                return lifecycleOwner;
            }

            @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
            public final Map<String, Object> getGlobalProps() {
                String metaParam;
                String strOptString;
                String str2;
                String productId;
                String entranceInfo;
                String strOptString2;
                String metaParam2;
                Boolean boolValueOf;
                String authorId;
                String shopId;
                String groupId;
                String string;
                String productBizIdentifier;
                String entranceInfo2;
                JSONObject jSONObjectLJIJI;
                Object objOpt;
                String strOptString3;
                JSONObject jSONObjectLJIJI2;
                CommonMeta commonMetaBl12 = anchorV4VM.bl1();
                if (commonMetaBl12 != null) {
                    metaParam = commonMetaBl12.getMetaParam();
                } else {
                    metaParam = null;
                }
                JSONObject jSONObjectLJIJI3 = C337620D5h.LJIJI(C337620D5h.LJIIIZ(metaParam));
                if (jSONObjectLJIJI3 != null && (strOptString3 = jSONObjectLJIJI3.optString("entrance_info")) != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(strOptString3)) != null) {
                    strOptString = jSONObjectLJIJI2.optString("previous_page");
                } else {
                    strOptString = null;
                }
                boolean z = false;
                if (strOptString != null && StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "homepage_top_tab", false, 2, (Object) null)) {
                    str2 = null;
                } else {
                    str2 = "product_detail_coupon";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AnchorV4VM anchorV4VM2 = anchorV4VM;
                CommonMeta commonMetaBl13 = anchorV4VM2.bl1();
                if (commonMetaBl13 != null) {
                    productId = commonMetaBl13.getProductId();
                } else {
                    productId = null;
                }
                String str3 = "";
                if (productId == null) {
                    productId = "";
                }
                linkedHashMap.put("product_id", productId);
                linkedHashMap.put("count", 20);
                linkedHashMap.put("page_num", 1);
                linkedHashMap.put("page_name", "product_detail");
                CommonMeta commonMetaBl14 = anchorV4VM2.bl1();
                if (commonMetaBl14 != null) {
                    entranceInfo = commonMetaBl14.getEntranceInfo();
                } else {
                    entranceInfo = null;
                }
                JSONObject jSONObjectLJIJI4 = C337620D5h.LJIJI(entranceInfo);
                if (jSONObjectLJIJI4 != null) {
                    strOptString2 = jSONObjectLJIJI4.optString("previous_page");
                } else {
                    strOptString2 = null;
                }
                if (C337620D5h.LIZJ(strOptString2) && strOptString2 != null) {
                    linkedHashMap.put("enter_from", strOptString2);
                }
                CommonMeta commonMetaBl15 = anchorV4VM2.bl1();
                if (commonMetaBl15 != null) {
                    metaParam2 = commonMetaBl15.getMetaParam();
                } else {
                    metaParam2 = null;
                }
                linkedHashMap.put("meta_param", C337620D5h.LJIIIZ(metaParam2));
                linkedHashMap.put("internal_feed_ab", 0);
                CommonMeta commonMetaBl16 = anchorV4VM2.bl1();
                if (commonMetaBl16 != null) {
                    boolValueOf = Boolean.valueOf(commonMetaBl16.getProductIsInvalid());
                } else {
                    boolValueOf = null;
                }
                linkedHashMap.put("product_is_invalid", Boolean.valueOf(C337620D5h.LJIIIIZZ(boolValueOf)));
                CommonMeta commonMetaBl17 = anchorV4VM2.bl1();
                if (commonMetaBl17 == null || (authorId = commonMetaBl17.getAuthorId()) == null) {
                    authorId = "";
                }
                linkedHashMap.put("author_id", authorId);
                CommonMeta commonMetaBl18 = anchorV4VM2.bl1();
                if (commonMetaBl18 == null || (shopId = commonMetaBl18.getShopId()) == null) {
                    shopId = "";
                }
                linkedHashMap.put("shop_id", shopId);
                CommonMeta commonMetaBl19 = anchorV4VM2.bl1();
                if (commonMetaBl19 == null || (groupId = commonMetaBl19.getGroupId()) == null) {
                    groupId = "";
                }
                linkedHashMap.put("video_id", groupId);
                linkedHashMap.put("use_new_price", 1);
                CommonMeta commonMetaBl110 = anchorV4VM2.bl1();
                if (commonMetaBl110 != null && (entranceInfo2 = commonMetaBl110.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo2)) != null && (objOpt = jSONObjectLJIJI.opt("ecom_scene_id")) != null) {
                    string = objOpt.toString();
                } else {
                    string = null;
                }
                Lazy<Boolean> lazy3 = GULShowManager.LIZJ;
                if (string == null || string.length() == 0) {
                    z = true;
                }
                String strJoinToString$default = "1062";
                if (!z) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                    mutableList.remove("1062");
                    mutableList.add("1062");
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                linkedHashMap.put("ecom_scene_id", strJoinToString$default);
                if (str2 != null) {
                    linkedHashMap.put("force_insert_type_list", str2);
                }
                String str4 = anchorV4VM2.c;
                if (str4 != null) {
                    linkedHashMap.put("pdp_session_id", str4);
                }
                CommonMeta commonMetaBl111 = anchorV4VM2.bl1();
                if (commonMetaBl111 != null && commonMetaBl111.getProductBizIdentifier() != null) {
                    CommonMeta commonMetaBl112 = anchorV4VM2.bl1();
                    if (commonMetaBl112 != null && (productBizIdentifier = commonMetaBl112.getProductBizIdentifier()) != null) {
                        str3 = productBizIdentifier;
                    }
                    linkedHashMap.put("product_biz_identifier", str3);
                }
                linkedHashMap.putAll(this.a);
                return linkedHashMap;
            }

            @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
            public final Map Ft(int i, String apiKey) {
                Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                return null;
            }

            @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
            public final Map Xq(int i, String apiKey) {
                Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                return null;
            }

            @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
            public final void updateGlobalProps(Map<String, ? extends Object> map, Set<String> set) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(this.a);
                if (set != null) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        linkedHashMap.remove(it.next());
                    }
                }
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                this.a = linkedHashMap;
            }
        }, null);
    }
}
