package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.IconRecommendendArea;
import com.ss.android.ugc.aweme.discover.model.LogInfo;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.search.common.utils.CommonSearchHelper;
import com.ss.android.ugc.aweme.search.mob.ClickComparePriceEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.ClickStoreEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.ComparePriceEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.ShowComparePriceEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YKD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YKD extends C0YL5 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YKD(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final ClickComparePriceEntranceMobEvent LJ(ShopInfo shopInfo) {
        String str;
        Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
        ClickComparePriceEntranceMobEvent clickComparePriceEntranceMobEvent = new ClickComparePriceEntranceMobEvent();
        LIZJ(clickComparePriceEntranceMobEvent);
        String enterShopLowestPrice = shopInfo.getEnterShopLowestPrice();
        if (enterShopLowestPrice != null && enterShopLowestPrice.length() != 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        clickComparePriceEntranceMobEvent.LJJI("entrance_style", str);
        Intrinsics.checkNotNull(clickComparePriceEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ComparePriceEntranceMobEvent");
        return clickComparePriceEntranceMobEvent;
    }

    public final ShowComparePriceEntranceMobEvent LJI(ShopInfo shopInfo) {
        String str;
        Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
        ShowComparePriceEntranceMobEvent showComparePriceEntranceMobEvent = new ShowComparePriceEntranceMobEvent();
        LIZJ(showComparePriceEntranceMobEvent);
        String enterShopLowestPrice = shopInfo.getEnterShopLowestPrice();
        if (enterShopLowestPrice != null && enterShopLowestPrice.length() != 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        showComparePriceEntranceMobEvent.LJJI("entrance_style", str);
        Intrinsics.checkNotNull(showComparePriceEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ComparePriceEntranceMobEvent");
        return showComparePriceEntranceMobEvent;
    }

    public final void LIZJ(ComparePriceEntranceMobEvent<?> comparePriceEntranceMobEvent) {
        String gid;
        String str;
        String strRelease;
        Commodity commodity;
        SearchAggregateCommodity searchAggregateCommodity = this.b;
        String str2 = "";
        if (searchAggregateCommodity == null || (commodity = searchAggregateCommodity.getCommodity()) == null || (gid = commodity.getGid()) == null) {
            gid = "";
        }
        boolean zLJFF = CommonSearchHelper.LJFF(LJJJIL().LJII);
        comparePriceEntranceMobEvent.LJJI("product_id", gid);
        Intrinsics.checkNotNull(comparePriceEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ComparePriceEntranceMobEvent");
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        if (zLJFF) {
            str = itemMobParamLJJJIL.LJJLIIIJJI;
        } else {
            str = itemMobParamLJJJIL.LJII;
        }
        comparePriceEntranceMobEvent.LJJI("entrance_source_page", str);
        Intrinsics.checkNotNull(comparePriceEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ComparePriceEntranceMobEvent");
        if (zLJFF) {
            strRelease = CommonSearchHelper.LIZIZ(LJJJIL().LJII);
        } else {
            String str3 = LJJJIL().LJII;
            String str4 = LJJJIL().LJJIIZI;
            if (str3 == null) {
                str3 = "";
            }
            if (str4 != null) {
                str2 = str4;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append('_');
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        }
        comparePriceEntranceMobEvent.LJJI("entrance_location", strRelease);
        Intrinsics.checkNotNull(comparePriceEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ComparePriceEntranceMobEvent");
    }

    public final void LIZLLL(StoreEntranceMobEvent<?> storeEntranceMobEvent) {
        String authorId;
        String followStatus;
        String str;
        Commodity commodity;
        ProductRecommendInfo recommendInfo;
        IconRecommendendArea iconRecommendendArea;
        LogInfo logInfo;
        SearchAggregateCommodity searchAggregateCommodity = this.b;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (recommendInfo = commodity.getRecommendInfo()) != null && (iconRecommendendArea = recommendInfo.getIconRecommendendArea()) != null && (logInfo = iconRecommendendArea.getLogInfo()) != null) {
            authorId = logInfo.getAuthorId();
            followStatus = logInfo.getFollowStatus();
        } else {
            authorId = null;
            followStatus = null;
        }
        boolean zLJFF = CommonSearchHelper.LJFF(LJJJIL().LJII);
        storeEntranceMobEvent.LJJJJIZL();
        storeEntranceMobEvent.LJJJJJL("window");
        storeEntranceMobEvent.LJJIFFI(authorId);
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        if (zLJFF) {
            str = itemMobParamLJJJIL.LJJLIIIJJI;
        } else {
            str = itemMobParamLJJJIL.LJII;
        }
        storeEntranceMobEvent.LJJJJJ(str);
        storeEntranceMobEvent.LJJJJI("mall_search_kol_product_card");
        if (zLJFF) {
            storeEntranceMobEvent.LJJI("store_group_type", CommonSearchHelper.LJ(LJJJIL().LJII));
        }
        storeEntranceMobEvent.LJJI("follow_status", followStatus);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.search.mob.ShowStoreEntranceMobEvent LJII(java.lang.Boolean r5, java.util.Map r6) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.search.mob.ShowStoreEntranceMobEvent r3 = new com.ss.android.ugc.aweme.search.mob.ShowStoreEntranceMobEvent
            r3.<init>()
            if (r6 == 0) goto L35
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L35
            java.util.Set r0 = r6.entrySet()
            if (r0 == 0) goto L67
            java.util.Iterator r2 = r0.iterator()
        L17:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.LJJI(r1, r0)
            goto L17
        L35:
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.LJJJIL()
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.LJJLJ
            if (r0 == 0) goto L65
            java.util.Set r0 = r0.entrySet()
            if (r0 == 0) goto L65
            java.util.Iterator r2 = r0.iterator()
        L47:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.LJJI(r1, r0)
            goto L47
        L65:
            if (r6 == 0) goto L95
        L67:
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L95
            java.util.Set r0 = r6.entrySet()
            if (r0 == 0) goto Lc5
            java.util.Iterator r2 = r0.iterator()
        L77:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc5
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.LJJI(r1, r0)
            goto L77
        L95:
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.LJJJIL()
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.LJJLJ
            if (r0 == 0) goto Lc5
            java.util.Set r0 = r0.entrySet()
            if (r0 == 0) goto Lc5
            java.util.Iterator r2 = r0.iterator()
        La7:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc5
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.LJJI(r1, r0)
            goto La7
        Lc5:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Ld0
            r4.LIZLLL(r3)
        Ld0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YKD.LJII(java.lang.Boolean, java.util.Map):com.ss.android.ugc.aweme.search.mob.ShowStoreEntranceMobEvent");
    }

    public final ClickStoreEntranceMobEvent LJFF(Boolean bool, Map map) {
        int jumpType;
        String shopId;
        String authorId;
        String str;
        String strLIZ;
        Commodity commodity;
        ProductRecommendInfo recommendInfo;
        ShopInfo shopInfo;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        ClickStoreEntranceMobEvent clickStoreEntranceMobEvent = new ClickStoreEntranceMobEvent();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LIZLLL(clickStoreEntranceMobEvent);
        } else {
            SearchAggregateCommodity searchAggregateCommodity = this.b;
            String str2 = null;
            if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (recommendInfo = commodity.getRecommendInfo()) != null && (shopInfo = recommendInfo.getShopInfo()) != null) {
                shopId = shopInfo.getShopId();
                authorId = shopInfo.getAuthorId();
                jumpType = shopInfo.getJumpType();
            } else {
                jumpType = 0;
                shopId = null;
                authorId = null;
            }
            boolean zLJFF = CommonSearchHelper.LJFF(LJJJIL().LJII);
            clickStoreEntranceMobEvent.LJJJJIZL();
            Integer numValueOf = Integer.valueOf(jumpType);
            if (numValueOf != null) {
                numValueOf.intValue();
                if (numValueOf.intValue() == 1) {
                    str2 = "window";
                } else {
                    str2 = "shop";
                }
            }
            clickStoreEntranceMobEvent.LJJJJJL(str2);
            clickStoreEntranceMobEvent.LJJI("shop_id", shopId);
            Intrinsics.checkNotNull(clickStoreEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
            clickStoreEntranceMobEvent.LJJIFFI(authorId);
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            if (zLJFF) {
                str = itemMobParamLJJJIL.LJJLIIIJJI;
            } else {
                str = itemMobParamLJJJIL.LJII;
            }
            clickStoreEntranceMobEvent.LJJJJJ(str);
            if (zLJFF) {
                strLIZ = CommonSearchHelper.LIZIZ(LJJJIL().LJII);
            } else {
                strLIZ = C875510YGc.LIZ(LJJJIL().LJII, LJJJIL().LJJIIZI);
            }
            clickStoreEntranceMobEvent.LJJJJI(strLIZ);
            if (zLJFF) {
                clickStoreEntranceMobEvent.LJJI("store_group_type", CommonSearchHelper.LJ(LJJJIL().LJII));
            }
        }
        if (map != null && !map.isEmpty()) {
            Set<Map.Entry> setEntrySet2 = map.entrySet();
            if (setEntrySet2 != null) {
                for (Map.Entry entry : setEntrySet2) {
                    clickStoreEntranceMobEvent.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        } else {
            Map<String, ? extends Object> map2 = LJJJIL().LJJLJ;
            if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    clickStoreEntranceMobEvent.LJJI((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                }
            }
        }
        return clickStoreEntranceMobEvent;
    }
}
