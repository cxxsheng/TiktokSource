package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardFirstChildFoldExp;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.model.FusionCardData;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214800hbn {
    public static final C1214800hbn LIZ = new C1214800hbn();

    public static Map LJ(RecyclerView.LayoutManager layoutManager) {
        Integer numValueOf;
        HashMap map = new HashMap();
        if (layoutManager == null) {
            return map;
        }
        int childCount = layoutManager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = layoutManager.getChildAt(i);
            if (childAt != null && (numValueOf = Integer.valueOf(layoutManager.getPosition(childAt))) != null) {
                numValueOf.intValue();
                map.put(numValueOf, childAt);
            }
        }
        return map;
    }

    public static void LJIIJ(ViewGroup child) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(child, "child");
        ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(child, layoutParams2);
        }
        if (child.getChildCount() > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(child, 0)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()) != null) {
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
        }
    }

    public static void LIZ(View view) {
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        Integer num = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        if (SearchTopOneCardFirstChildFoldExp.LIZ()) {
            if (view != null) {
                Object tag = view.getTag(R.id.xhd);
                if (tag instanceof Integer) {
                    num = (Integer) tag;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getChildCount() > 0 && num != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                    layoutParams2.height = num.intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, layoutParams2);
                    return;
                }
                return;
            }
            return;
        }
        if (!(view instanceof C887370Ykm)) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        if (viewGroup2.getChildCount() <= 0 || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
        layoutParams3.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams3);
    }

    public static void LIZIZ(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        if (SearchTopOneCardFirstChildFoldExp.LIZ()) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getChildCount() > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                    layoutParams.height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight() + ((int) C938603ev.LIZ(30));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, layoutParams);
                    return;
                }
                return;
            }
            return;
        }
        if (!(view instanceof C887370Ykm)) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        if (viewGroup2.getChildCount() <= 0 || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
        layoutParams2.height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams2);
    }

    public static boolean LJII(RecyclerView recyclerView, C1215060hcD c1215060hcD) {
        if (recyclerView != null && recyclerView.getItemDecorationCount() != 0) {
            int itemDecorationCount = recyclerView.getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                if (Intrinsics.areEqual(recyclerView.getItemDecorationAt(i), c1215060hcD)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LJI(View view, String str) {
        String string;
        Object tag;
        Object tag2;
        String string2 = null;
        if (view != null && (tag2 = view.getTag(R.id.xha)) != null) {
            string = tag2.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "top_one_bottom_empty_card_tag")) {
            if (view != null && (tag = view.getTag(R.id.xhb)) != null) {
                string2 = tag.toString();
            }
            if (Intrinsics.areEqual(string2, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIZ(View view, String str) {
        String string;
        Object tag;
        Object tag2;
        String string2 = null;
        if (view != null && (tag2 = view.getTag(R.id.xhc)) != null) {
            string = tag2.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "top_one_card")) {
            if (view != null && (tag = view.getTag(R.id.xhb)) != null) {
                string2 = tag.toString();
            }
            if (Intrinsics.areEqual(string2, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIIZZ(FeedStructModel feedStructModel, String str) {
        String asString;
        Object data;
        String cardTypeName;
        Integer type;
        Object data2;
        SearchMixFeed searchMixFeed;
        Object data3;
        String searchId;
        SearchMixFeed searchMixFeed2;
        FoldableData foldableData;
        Object data4;
        String searchId2;
        FusionCardData fusionCardData;
        FoldableData foldableData2;
        FusionCardData fusionCardData2;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        if (feedStructModel == null) {
            return false;
        }
        String[] strArr = C00CA.LIZ;
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        if (ArraysKt___ArraysKt.contains(strArr, asString)) {
            return false;
        }
        for (FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent(); feedStructModelM1036getParent != null; feedStructModelM1036getParent = feedStructModelM1036getParent.m1036getParent()) {
            BusinessDataItem businessDataItem = feedStructModelM1036getParent.getBusinessDataItem();
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if ((data instanceof FusionCardData) && (fusionCardData2 = (FusionCardData) data) != null) {
                cardTypeName = fusionCardData2.getCardTypeName();
            } else {
                cardTypeName = null;
            }
            if (Intrinsics.areEqual(cardTypeName, "foldable_place_holder")) {
                BusinessDataItem businessDataItem2 = feedStructModelM1036getParent.getBusinessDataItem();
                if (businessDataItem2 != null) {
                    data4 = businessDataItem2.getData();
                } else {
                    data4 = null;
                }
                if ((data4 instanceof FusionCardData) && (fusionCardData = (FusionCardData) data4) != null && (foldableData2 = fusionCardData.getFoldableData()) != null) {
                    searchId2 = foldableData2.getSearchId();
                } else {
                    searchId2 = null;
                }
                if (Intrinsics.areEqual(searchId2, str)) {
                    return true;
                }
            }
            BusinessDataItem businessDataItem3 = feedStructModelM1036getParent.getBusinessDataItem();
            if (businessDataItem3 != null && (type = businessDataItem3.getType()) != null && type.intValue() == 996) {
                BusinessDataItem businessDataItem4 = feedStructModelM1036getParent.getBusinessDataItem();
                if (businessDataItem4 != null) {
                    data2 = businessDataItem4.getData();
                } else {
                    data2 = null;
                }
                if ((data2 instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data2) != null && searchMixFeed.foldableData != null) {
                    BusinessDataItem businessDataItem5 = feedStructModelM1036getParent.getBusinessDataItem();
                    if (businessDataItem5 != null) {
                        data3 = businessDataItem5.getData();
                    } else {
                        data3 = null;
                    }
                    if ((data3 instanceof SearchMixFeed) && (searchMixFeed2 = (SearchMixFeed) data3) != null && (foldableData = searchMixFeed2.foldableData) != null) {
                        searchId = foldableData.getSearchId();
                    } else {
                        searchId = null;
                    }
                    if (Intrinsics.areEqual(searchId, str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static int LIZLLL(int i, String str, HashMap topOneCardHeightMap) {
        String str2;
        int i2;
        Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
        int i3 = 0;
        if (i > 0) {
            int i4 = 0;
            i3 = 0;
            do {
                C1214900hbx c1214900hbx = (C1214900hbx) topOneCardHeightMap.get(Integer.valueOf(i4));
                if (c1214900hbx != null) {
                    str2 = c1214900hbx.LIZLLL;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, str)) {
                    C1214900hbx c1214900hbx2 = (C1214900hbx) topOneCardHeightMap.get(Integer.valueOf(i4));
                    if (c1214900hbx2 != null) {
                        i2 = c1214900hbx2.LIZ;
                    } else {
                        i2 = 0;
                    }
                    i3 += i2;
                }
                i4++;
            } while (i4 < i);
        }
        return i3;
    }

    public static int LIZJ(String str, HashMap topOneCardHeightMap, boolean z) {
        Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
        int i = 0;
        if (topOneCardHeightMap.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : topOneCardHeightMap.entrySet()) {
            if (Intrinsics.areEqual(((C1214900hbx) entry.getValue()).LIZLLL, str) && (z || ((C1214900hbx) entry.getValue()).LIZIZ != 2)) {
                i += ((C1214900hbx) entry.getValue()).LIZ;
            }
        }
        return i;
    }

    public static void LJIIJJI(HashMap topOneCardHeightMap, Map map, GeneralFeedContainerCore generalFeedContainerCore, String str) {
        int i;
        FeedStructModel feedStructModelLLZLL;
        Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            C1214800hbn c1214800hbn = LIZ;
            View view = (View) entry.getValue();
            c1214800hbn.getClass();
            if (LJIIIZ(view, str)) {
                Object key = entry.getKey();
                int measuredHeight = ((View) entry.getValue()).getMeasuredHeight();
                if (LJI((View) entry.getValue(), str)) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (generalFeedContainerCore != null) {
                    feedStructModelLLZLL = generalFeedContainerCore.LLZLL(((Number) entry.getKey()).intValue());
                } else {
                    feedStructModelLLZLL = null;
                }
                topOneCardHeightMap.put(key, new C1214900hbx(measuredHeight, i, feedStructModelLLZLL, str));
            }
        }
    }

    public static void LJFF(FoldableData foldableData, FoldableData newFoldableData, int i, C1214890hbw c1214890hbw, String searchId) {
        boolean zIsFold;
        boolean zIsScrollPause;
        int foldHeight;
        int iLIZ;
        FoldableData foldableData2;
        FoldableData foldableData3;
        String foldButtonText;
        FoldableData foldableData4;
        FoldableData foldableData5;
        FoldableData foldableData6;
        FoldableData foldableData7;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(newFoldableData, "newFoldableData");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        String str = "展开全部";
        int initHeight = 0;
        if (foldableData != null) {
            int iLIZ2 = i - ((int) C938603ev.LIZ(80));
            if (iLIZ2 > 0) {
                initHeight = iLIZ2;
            }
            int iLIZ3 = (int) C938603ev.LIZ(foldableData.getFoldHeight());
            int iLIZ4 = (int) C938603ev.LIZ(foldableData.getInitHeight());
            newFoldableData.setFold(foldableData.isFold());
            newFoldableData.setScrollPause(foldableData.isScrollPause());
            if (iLIZ3 >= initHeight && initHeight > 0) {
                iLIZ3 = initHeight;
            }
            newFoldableData.setFoldHeight(iLIZ3);
            if (iLIZ4 >= initHeight && initHeight > 0) {
                iLIZ4 = initHeight;
            }
            newFoldableData.setInitHeight(iLIZ4);
            Integer reAnswerHeight = foldableData.getReAnswerHeight();
            Integer numValueOf2 = null;
            if (reAnswerHeight != null) {
                numValueOf = Integer.valueOf((int) C938603ev.LIZ(reAnswerHeight.intValue()));
            } else {
                numValueOf = null;
            }
            newFoldableData.setReAnswerHeight(numValueOf);
            Integer deepReAnswerHeight = foldableData.getDeepReAnswerHeight();
            if (deepReAnswerHeight != null) {
                numValueOf2 = Integer.valueOf((int) C938603ev.LIZ(deepReAnswerHeight.intValue()));
            }
            newFoldableData.setDeepReAnswerHeight(numValueOf2);
            String foldButtonText2 = foldableData.getFoldButtonText();
            if (foldButtonText2 != null) {
                str = foldButtonText2;
            }
            newFoldableData.setFoldButtonText(str);
            newFoldableData.setScrollThreshold((int) C938603ev.LIZ(foldableData.getScrollThreshold()));
            newFoldableData.setSearchId(searchId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTopOneData# it.foldHeight:");
            sb.append(Integer.valueOf((int) C938603ev.LIZ(foldableData.getFoldHeight())));
            sb.append(" it.foldButtonText:");
            sb.append(foldableData.getFoldButtonText());
            sb.append(" it.initHeight:");
            sb.append(C938603ev.LIZ(foldableData.getInitHeight()));
            sb.append(" scrollThreshold:");
            sb.append(foldableData.getScrollThreshold());
            sb.append(" isFold:");
            sb.append(foldableData.isFold());
            sb.append(" isScrollPause:");
            sb.append(foldableData.isScrollPause());
            sb.append(" topOneMaxHeight:");
            sb.append(initHeight);
            sb.append(' ');
            StringBuilderCache.release(sb);
            return;
        }
        if (c1214890hbw != null && (foldableData7 = c1214890hbw.LIZ) != null) {
            zIsFold = foldableData7.isFold();
        } else {
            zIsFold = false;
        }
        newFoldableData.setFold(zIsFold);
        if (c1214890hbw != null && (foldableData6 = c1214890hbw.LIZ) != null) {
            zIsScrollPause = foldableData6.isScrollPause();
        } else {
            zIsScrollPause = false;
        }
        newFoldableData.setScrollPause(zIsScrollPause);
        if (c1214890hbw != null && (foldableData5 = c1214890hbw.LIZ) != null) {
            foldHeight = foldableData5.getFoldHeight();
        } else {
            foldHeight = 0;
        }
        newFoldableData.setFoldHeight(foldHeight);
        if (c1214890hbw != null && (foldableData4 = c1214890hbw.LIZ) != null) {
            initHeight = foldableData4.getInitHeight();
        }
        newFoldableData.setInitHeight(initHeight);
        if (c1214890hbw != null && (foldableData3 = c1214890hbw.LIZ) != null && (foldButtonText = foldableData3.getFoldButtonText()) != null) {
            str = foldButtonText;
        }
        newFoldableData.setFoldButtonText(str);
        if (c1214890hbw != null && (foldableData2 = c1214890hbw.LIZ) != null) {
            iLIZ = foldableData2.getScrollThreshold();
        } else {
            iLIZ = (int) C938603ev.LIZ(100);
        }
        newFoldableData.setScrollThreshold(iLIZ);
        newFoldableData.setSearchId(searchId);
    }
}
