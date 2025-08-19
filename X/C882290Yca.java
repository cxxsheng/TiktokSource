package X;

import com.bytedance.ies.abmock.ABManager;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMixBulletActiveCardListConfig;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Yca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882290Yca {
    public static boolean LIZ(SearchDynamicPatch searchDynamicPatch) {
        String schema;
        if (searchDynamicPatch == null || (schema = searchDynamicPatch.getSchema()) == null) {
            schema = "";
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "douyin_soda_songlist", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "songlist_player", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(SearchDynamicPatch searchDynamicPatch) {
        List<String> list;
        List<String> list2;
        if (searchDynamicPatch == null) {
            return false;
        }
        List<String> list3 = SearchMixBulletActiveCardListConfig.LIZ;
        if (SearchAbPreloadExp.LIZIZ) {
            list = (List) SearchMixBulletActiveCardListConfig.LIZIZ.getValue();
        } else {
            ABManager aBManager = ABManager.getInstance();
            list = SearchMixBulletActiveCardListConfig.LIZ;
            List list4 = (List) aBManager.getValueSafely(true, "search_mix_bullet_vh_active_list", 31744, List.class, list);
            if (list4 != null && (list2 = CollectionsKt___CollectionsKt.toList(list4)) != null) {
                list = list2;
            }
        }
        return CollectionsKt___CollectionsKt.contains(list, searchDynamicPatch.getCardTypeName());
    }

    public static boolean LIZJ(C0YD0 searchLynxData) {
        Object next;
        SearchAggregateCommodity searchAggregateCommodity;
        String cardTypeName;
        String cardTypeName2;
        String cardTypeName3;
        List<?> items;
        List<JsonElement> awemeListElement;
        List<JsonElement> awemeListElement2;
        List<?> items2;
        Intrinsics.checkNotNullParameter(searchLynxData, "searchLynxData");
        AbstractC1023460cdB<?, ?> abstractC1023460cdB = searchLynxData.LJIIJ;
        String cardTypeName4 = null;
        if (abstractC1023460cdB != null && (items2 = abstractC1023460cdB.getItems()) != null) {
            Iterator<T> it = items2.iterator();
            while (it.hasNext()) {
                next = it.next();
                if ((next instanceof SearchAggregateCommodity) && Intrinsics.areEqual(((SearchAggregateCommodity) next).getDynamicPatch(), searchLynxData.LIZ)) {
                    break;
                }
            }
            next = null;
        } else {
            next = null;
        }
        if (C333401Az.LIZ()) {
            AbstractC1023460cdB<?, ?> abstractC1023460cdB2 = searchLynxData.LJIIJ;
            if (abstractC1023460cdB2 != null && (items = abstractC1023460cdB2.getItems()) != null) {
                Iterator<T> it2 = items.iterator();
                while (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof SearchAggregateCommodity) {
                        SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) next;
                        if (Intrinsics.areEqual(searchAggregateCommodity2.getDynamicPatch(), searchLynxData.LIZ)) {
                            break;
                        }
                        SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity2.getDynamicPatch();
                        if (dynamicPatch != null) {
                            awemeListElement = dynamicPatch.getAwemeListElement();
                        } else {
                            awemeListElement = null;
                        }
                        DynamicPatch dynamicPatch2 = searchLynxData.LIZ;
                        if (dynamicPatch2 != null) {
                            awemeListElement2 = dynamicPatch2.getAwemeListElement();
                        } else {
                            awemeListElement2 = null;
                        }
                        if (Intrinsics.areEqual(awemeListElement, awemeListElement2)) {
                            break;
                        }
                    }
                }
                next = null;
            } else {
                next = null;
            }
        }
        if ((next instanceof SearchAggregateCommodity) && (searchAggregateCommodity = (SearchAggregateCommodity) next) != null && Intrinsics.areEqual(searchAggregateCommodity.getNeedPlayFinish(), Boolean.TRUE)) {
            SearchCommodityDynamicPatch dynamicPatch3 = searchAggregateCommodity.getDynamicPatch();
            if (dynamicPatch3 != null) {
                cardTypeName = dynamicPatch3.getCardTypeName();
            } else {
                cardTypeName = null;
            }
            if (!Intrinsics.areEqual(cardTypeName, "kiwi_hotspot")) {
                SearchCommodityDynamicPatch dynamicPatch4 = searchAggregateCommodity.getDynamicPatch();
                if (dynamicPatch4 != null) {
                    cardTypeName2 = dynamicPatch4.getCardTypeName();
                } else {
                    cardTypeName2 = null;
                }
                if (!Intrinsics.areEqual(cardTypeName2, "commodity_brand_ad_ecom_v2")) {
                    SearchCommodityDynamicPatch dynamicPatch5 = searchAggregateCommodity.getDynamicPatch();
                    if (dynamicPatch5 != null) {
                        cardTypeName3 = dynamicPatch5.getCardTypeName();
                    } else {
                        cardTypeName3 = null;
                    }
                    if (!Intrinsics.areEqual(cardTypeName3, "ecom_live_tab_single")) {
                        SearchCommodityDynamicPatch dynamicPatch6 = searchAggregateCommodity.getDynamicPatch();
                        if (dynamicPatch6 != null) {
                            cardTypeName4 = dynamicPatch6.getCardTypeName();
                        }
                        if (!Intrinsics.areEqual(cardTypeName4, "ecom_shop_tab_single")) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
