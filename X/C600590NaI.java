package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.repository.vo.AuthorReputationVO;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.api.StoreV3UIParam;
import com.bytedance.android.shopping.store.home.entity.ShopValueInfoItem;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600590NaI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ECStoreViewModel eCStoreViewModel, ECStoreViewModel eCStoreViewModel2, String str, Map map) {
        boolean z;
        boolean z2;
        boolean z3;
        Map<String, ShopValueInfoItem> map2;
        String strRelease;
        String strRelease2;
        String strRelease3;
        Double score;
        C602430NdG<C0NXQ> c602430NdG;
        C0NXQ value;
        C600620NaL c600620NaL;
        C600780Nab c600780Nab;
        C602430NdG<C0NXQ> c602430NdG2;
        C0NXQ value2;
        C600620NaL c600620NaL2;
        AuthorReputationVO authorReputationVO;
        ShopValueInfoItem shopValueInfoItem;
        ShopValueInfoItem shopValueInfoItem2;
        ShopValueInfoItem shopValueInfoItem3;
        C602430NdG<C0NXQ> c602430NdG3;
        C0NXQ value3;
        C600620NaL c600620NaL3;
        C602430NdG<C0NXQ> c602430NdG4;
        C0NXQ value4;
        Map<String, String> map3;
        C602430NdG<C0NXQ> c602430NdG5;
        C0NXQ value5;
        C602430NdG<C0NXQ> c602430NdG6;
        C0NXQ value6;
        C599710NXi c599710NXi;
        if (eCStoreViewModel2 != null && (c602430NdG6 = eCStoreViewModel2.f7288m) != null && (value6 = c602430NdG6.getValue()) != null && (c599710NXi = value6.LIZJ) != null && !c599710NXi.LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        Integer numLJ = null;
        if (eCStoreViewModel2 != null && (c602430NdG5 = eCStoreViewModel2.f7288m) != null && (value5 = c602430NdG5.getValue()) != null && value5.LIZLLL != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (eCStoreViewModel2 != null && (c602430NdG4 = eCStoreViewModel2.f7288m) != null && (value4 = c602430NdG4.getValue()) != null && (map3 = value4.LJIIL) != null && map3.get("is_flagship") != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (eCStoreViewModel2 != null && (c602430NdG3 = eCStoreViewModel2.f7288m) != null && (value3 = c602430NdG3.getValue()) != null && (c600620NaL3 = value3.LIZIZ) != null) {
            map2 = c600620NaL3.LJI;
        } else {
            map2 = null;
        }
        if (eCStoreViewModel != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[11];
            pairArr[0] = TuplesKt.to("enter_from", "store_page");
            pairArr[1] = TuplesKt.to("page_name", "store_page");
            pairArr[2] = TuplesKt.to("is_shop_bind_author", String.valueOf(z));
            String str2 = "";
            if (map2 != null && (shopValueInfoItem3 = map2.get("fans")) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(shopValueInfoItem3.getNumberText());
                String suffix = shopValueInfoItem3.getSuffix();
                if (suffix == null) {
                    suffix = "";
                }
                sb.append(suffix);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = null;
            }
            pairArr[3] = TuplesKt.to("fans_cnt", strRelease);
            if (map2 != null && (shopValueInfoItem2 = map2.get("sales")) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(shopValueInfoItem2.getNumberText());
                String suffix2 = shopValueInfoItem2.getSuffix();
                if (suffix2 == null) {
                    suffix2 = "";
                }
                sb2.append(suffix2);
                strRelease2 = StringBuilderCache.release(sb2);
            } else {
                strRelease2 = null;
            }
            pairArr[4] = TuplesKt.to("sale_cnt", strRelease2);
            if (map2 != null && (shopValueInfoItem = map2.get("works")) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(shopValueInfoItem.getNumberText());
                String suffix3 = shopValueInfoItem.getSuffix();
                if (suffix3 != null) {
                    str2 = suffix3;
                }
                sb3.append(str2);
                strRelease3 = StringBuilderCache.release(sb3);
            } else {
                strRelease3 = null;
            }
            pairArr[5] = TuplesKt.to("works_cnt", strRelease3);
            pairArr[6] = TuplesKt.to("is_flagship", String.valueOf(z3));
            if (eCStoreViewModel2 != null && (c602430NdG2 = eCStoreViewModel2.f7288m) != null && (value2 = c602430NdG2.getValue()) != null && (c600620NaL2 = value2.LIZIZ) != null && (authorReputationVO = c600620NaL2.LJ) != null) {
                score = authorReputationVO.getScore();
            } else {
                score = null;
            }
            pairArr[7] = TuplesKt.to("experience_score", String.valueOf(score));
            if (eCStoreViewModel2 != null && (c602430NdG = eCStoreViewModel2.f7288m) != null && (value = c602430NdG.getValue()) != null && (c600620NaL = value.LIZIZ) != null && (c600780Nab = c600620NaL.LJIIJ) != null) {
                numLJ = c600780Nab.LJ();
            }
            pairArr[8] = TuplesKt.to("shop_level", String.valueOf(numLJ));
            pairArr[9] = TuplesKt.to("is_shop_list", String.valueOf(z2));
            pairArr[10] = TuplesKt.to("click_area", str);
            eCStoreViewModel.doAnyEventAction("store_experience_score_click", map, pairArr);
        }
    }

    public static void LIZ(ECStoreViewModel eventReporter, View view, ECStoreViewModel storeViewModel, Context context, Map map) {
        String str;
        String storeDetailUrl;
        StoreV3UIParam storeV3UIParam;
        Intrinsics.checkNotNullParameter(eventReporter, "eventReporter");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        ECStoreParam eCStoreParam = storeViewModel.f;
        if (eCStoreParam != null && (storeV3UIParam = eCStoreParam.getStoreV3UIParam()) != null && Intrinsics.areEqual(storeV3UIParam.getHideDetailEntry(), Boolean.TRUE)) {
            return;
        }
        ECStoreParam eCStoreParam2 = storeViewModel.f;
        if (eCStoreParam2 != null && (storeDetailUrl = eCStoreParam2.getStoreDetailUrl()) != null) {
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strLIZ = C605970Niy.LIZ(null, pageFinderVia, storeDetailUrl, "a1.b6269.c5887.d3193");
            if (strLIZ == null) {
                return;
            } else {
                ECRouterService.INSTANCE.openSchema(context, strLIZ);
            }
        }
        if (view.getId() == R.id.g9h) {
            str = "105";
        } else {
            str = "";
        }
        LIZIZ(eventReporter, storeViewModel, str, map);
    }
}
