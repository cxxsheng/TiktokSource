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
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardWebCardExpandExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.search.FoldButtonStyleInfo;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.model.FusionCardData;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214790hbm {
    public static final C1214790hbm LIZ = new C1214790hbm();

    public static Integer LIZJ(View view) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag(R.id.xhd);
        if (!(tag instanceof Integer)) {
            return null;
        }
        return (Integer) tag;
    }

    public static boolean LJIIJJI(View view) {
        String string;
        Object tag;
        if (view != null && (tag = view.getTag(R.id.xhc)) != null) {
            string = tag.toString();
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, "top_one_card");
    }

    public static int LJ(HashMap topOneCardHeightMap) {
        Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
        int i = 0;
        if (topOneCardHeightMap.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : topOneCardHeightMap.entrySet()) {
            if (((C1214900hbx) entry.getValue()).LIZIZ != 2) {
                i += ((C1214900hbx) entry.getValue()).LIZ;
            }
        }
        return i;
    }

    public static Map LJI(RecyclerView.LayoutManager layoutManager) {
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

    public static boolean LJIIIIZZ(FeedStructModel model) {
        String asString;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(model, "model");
        RenderInfoItem renderInfoItem = model.getRenderInfoItem();
        if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("card_type_name")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        return Intrinsics.areEqual(asString, "ai_bottom_empty_card");
    }

    public static void LIZ(View view) {
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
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
            Integer numLIZJ = LIZJ(view);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getChildCount() > 0 && numLIZJ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                    layoutParams2.height = numLIZJ.intValue();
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

    public static String LIZLLL(C898510Z6o c898510Z6o) {
        Map<String, String> nextPage;
        JsonObject log;
        JsonElement jsonElement;
        String asString;
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        String asString2;
        BusinessConfig businessConfig;
        Map<String, String> nextPage2;
        String str;
        BusinessConfig businessConfig2;
        if (c898510Z6o != null && (businessConfig2 = c898510Z6o.c) != null) {
            nextPage = businessConfig2.getNextPage();
        } else {
            nextPage = null;
        }
        if (nextPage != null) {
            if (c898510Z6o == null || (businessConfig = c898510Z6o.c) == null || (nextPage2 = businessConfig.getNextPage()) == null || (str = nextPage2.get("search_id")) == null) {
                return null;
            }
            return str;
        }
        if (c898510Z6o != null) {
            if (c898510Z6o.getBusinessConfigJson() != null) {
                if (c898510Z6o == null || (businessConfigJson = c898510Z6o.getBusinessConfigJson()) == null || (asJsonObject = businessConfigJson.getAsJsonObject("next_page")) == null || (jsonElement2 = asJsonObject.get("search_id")) == null || (asString2 = jsonElement2.getAsString()) == null) {
                    return null;
                }
                return asString2;
            }
            if (c898510Z6o != null && (log = c898510Z6o.getLog()) != null && (jsonElement = log.get("search_id")) != null && (asString = jsonElement.getAsString()) != null) {
                return asString;
            }
        }
        return null;
    }

    public static boolean LJIIJ(FeedStructModel feedStructModel) {
        Object data;
        String cardTypeName;
        Integer type;
        SearchMixFeed searchMixFeed;
        FusionCardData fusionCardData;
        if (feedStructModel == null) {
            return false;
        }
        for (FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent(); feedStructModelM1036getParent != null; feedStructModelM1036getParent = feedStructModelM1036getParent.m1036getParent()) {
            BusinessDataItem businessDataItem = feedStructModelM1036getParent.getBusinessDataItem();
            Object data2 = null;
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if ((data instanceof FusionCardData) && (fusionCardData = (FusionCardData) data) != null) {
                cardTypeName = fusionCardData.getCardTypeName();
            } else {
                cardTypeName = null;
            }
            if (Intrinsics.areEqual(cardTypeName, "foldable_place_holder")) {
                return true;
            }
            BusinessDataItem businessDataItem2 = feedStructModelM1036getParent.getBusinessDataItem();
            if (businessDataItem2 != null && (type = businessDataItem2.getType()) != null && type.intValue() == 996) {
                BusinessDataItem businessDataItem3 = feedStructModelM1036getParent.getBusinessDataItem();
                if (businessDataItem3 != null) {
                    data2 = businessDataItem3.getData();
                }
                if ((data2 instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data2) != null && searchMixFeed.foldableData != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJIIL(ViewGroup child) {
        Intrinsics.checkNotNullParameter(child, "child");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(child, layoutParams);
        }
        if (child.getChildCount() > 0) {
            boolean z = false;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(child, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                boolean z2 = true;
                if (((Boolean) SearchTopOneCardWebCardExpandExp.LIZ.getValue()).booleanValue()) {
                    if (LIZJ(child) != null) {
                        z = true;
                        child.setTag(R.id.xhd, "");
                    }
                    z2 = z;
                }
                if (layoutParams2 != null && z2) {
                    layoutParams2.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams2);
                }
            }
        }
    }

    public static boolean LJIIIZ(RecyclerView recyclerView, C1215060hcD c1215060hcD) {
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

    public static int LJFF(int i, HashMap topOneCardHeightMap) {
        int i2;
        Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
        if (i <= 0) {
            return 0;
        }
        int i3 = 0;
        int i4 = 0;
        do {
            C1214900hbx c1214900hbx = (C1214900hbx) topOneCardHeightMap.get(Integer.valueOf(i3));
            if (c1214900hbx != null) {
                i2 = c1214900hbx.LIZ;
            } else {
                i2 = 0;
            }
            i4 += i2;
            i3++;
        } while (i3 < i);
        return i4;
    }

    public static void LJIILIIL(HashMap topOneCardHeightMap, Map map, GeneralFeedContainerCore generalFeedContainerCore) {
        String string;
        int i;
        FeedStructModel feedStructModelLLZLL;
        Object tag;
        Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            C1214790hbm c1214790hbm = LIZ;
            View view = (View) entry.getValue();
            c1214790hbm.getClass();
            if (LJIIJJI(view)) {
                Object key = entry.getKey();
                int measuredHeight = ((View) entry.getValue()).getMeasuredHeight();
                View view2 = (View) entry.getValue();
                if (view2 != null && (tag = view2.getTag(R.id.xha)) != null) {
                    string = tag.toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "top_one_bottom_empty_card_tag")) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (generalFeedContainerCore != null) {
                    feedStructModelLLZLL = generalFeedContainerCore.LLZLL(((Number) entry.getKey()).intValue());
                } else {
                    feedStructModelLLZLL = null;
                }
                topOneCardHeightMap.put(key, new C1214900hbx(measuredHeight, i, feedStructModelLLZLL, null));
            }
        }
    }

    public static void LJII(FoldableData foldableData, FoldableData newFoldableData, int i, C1214890hbw c1214890hbw) {
        boolean zIsFold;
        boolean zIsScrollPause;
        int foldHeight;
        int iLIZ;
        int expandCount;
        int expandHeight;
        FoldButtonStyleInfo foldButtonStyleInfo;
        FoldableData foldableData2;
        FoldableData foldableData3;
        FoldableData foldableData4;
        String foldButtonExpandText;
        FoldableData foldableData5;
        FoldableData foldableData6;
        FoldableData foldableData7;
        String foldButtonText;
        FoldableData foldableData8;
        FoldableData foldableData9;
        FoldableData foldableData10;
        FoldableData foldableData11;
        Intrinsics.checkNotNullParameter(newFoldableData, "newFoldableData");
        String str = "展开更多";
        String str2 = "展开全部";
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
            String foldButtonText2 = foldableData.getFoldButtonText();
            if (foldButtonText2 != null) {
                str2 = foldButtonText2;
            }
            newFoldableData.setFoldButtonText(str2);
            newFoldableData.setScrollThreshold((int) C938603ev.LIZ(foldableData.getScrollThreshold()));
            newFoldableData.setExpandCount(foldableData.getExpandCount());
            String foldButtonExpandText2 = foldableData.getFoldButtonExpandText();
            if (foldButtonExpandText2 != null) {
                str = foldButtonExpandText2;
            }
            newFoldableData.setFoldButtonExpandText(str);
            newFoldableData.setExpandHeight((int) C938603ev.LIZ(foldableData.getExpandHeight()));
            newFoldableData.setFoldButtonStyleInfo(foldableData.getFoldButtonStyleInfo());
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
        if (c1214890hbw != null && (foldableData11 = c1214890hbw.LIZ) != null) {
            zIsFold = foldableData11.isFold();
        } else {
            zIsFold = false;
        }
        newFoldableData.setFold(zIsFold);
        if (c1214890hbw != null && (foldableData10 = c1214890hbw.LIZ) != null) {
            zIsScrollPause = foldableData10.isScrollPause();
        } else {
            zIsScrollPause = false;
        }
        newFoldableData.setScrollPause(zIsScrollPause);
        if (c1214890hbw != null && (foldableData9 = c1214890hbw.LIZ) != null) {
            foldHeight = foldableData9.getFoldHeight();
        } else {
            foldHeight = 0;
        }
        newFoldableData.setFoldHeight(foldHeight);
        if (c1214890hbw != null && (foldableData8 = c1214890hbw.LIZ) != null) {
            initHeight = foldableData8.getInitHeight();
        }
        newFoldableData.setInitHeight(initHeight);
        if (c1214890hbw != null && (foldableData7 = c1214890hbw.LIZ) != null && (foldButtonText = foldableData7.getFoldButtonText()) != null) {
            str2 = foldButtonText;
        }
        newFoldableData.setFoldButtonText(str2);
        if (c1214890hbw != null && (foldableData6 = c1214890hbw.LIZ) != null) {
            iLIZ = foldableData6.getScrollThreshold();
        } else {
            iLIZ = (int) C938603ev.LIZ(100);
        }
        newFoldableData.setScrollThreshold(iLIZ);
        if (c1214890hbw != null && (foldableData5 = c1214890hbw.LIZ) != null) {
            expandCount = foldableData5.getExpandCount();
        } else {
            expandCount = 2;
        }
        newFoldableData.setExpandCount(expandCount);
        if (c1214890hbw != null && (foldableData4 = c1214890hbw.LIZ) != null && (foldButtonExpandText = foldableData4.getFoldButtonExpandText()) != null) {
            str = foldButtonExpandText;
        }
        newFoldableData.setFoldButtonExpandText(str);
        if (c1214890hbw != null && (foldableData3 = c1214890hbw.LIZ) != null) {
            expandHeight = foldableData3.getExpandHeight();
        } else {
            expandHeight = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        newFoldableData.setExpandHeight((int) C938603ev.LIZ(expandHeight));
        if (c1214890hbw != null && (foldableData2 = c1214890hbw.LIZ) != null) {
            foldButtonStyleInfo = foldableData2.getFoldButtonStyleInfo();
        } else {
            foldButtonStyleInfo = null;
        }
        newFoldableData.setFoldButtonStyleInfo(foldButtonStyleInfo);
    }
}
