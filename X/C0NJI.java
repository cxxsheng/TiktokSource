package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListLynxItemConfigVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.window.shop.holder.WindowLynxHolder;
import com.bytedance.android.window.shop.product.presenter.lynxCard.ECLynxCardPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS24S0010000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NJI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJI {
    public static final int[] LIZ = {0, 0};

    public static final Object LIZJ(ECHybridListItemVO eCHybridListItemVO) {
        Intrinsics.checkNotNullParameter(eCHybridListItemVO, "<this>");
        Object itemData = eCHybridListItemVO.getItemData();
        if (itemData instanceof C606740NkD) {
            return ((C606740NkD) itemData).LIZ();
        }
        return itemData;
    }

    public static final List<C0NBV> LIZLLL(ECHybridRecyclerView eCHybridRecyclerView) {
        Intrinsics.checkNotNullParameter(eCHybridRecyclerView, "<this>");
        VirtualLayoutManager layoutManager = eCHybridRecyclerView.getLayoutManager();
        if (layoutManager == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= iFindFirstVisibleItemPosition) {
            ArrayList arrayList = new ArrayList();
            if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                while (true) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = eCHybridRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof C0NBV) && viewHolderFindViewHolderForAdapterPosition != null) {
                        arrayList.add(viewHolderFindViewHolderForAdapterPosition);
                    }
                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                        break;
                    }
                    iFindFirstVisibleItemPosition++;
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final boolean LJFF(ECHybridListVO eCHybridListVO) {
        ArrayList<ECHybridListSectionVO> sections;
        if (eCHybridListVO == null || (sections = eCHybridListVO.getSections()) == null || sections.isEmpty()) {
            return true;
        }
        ArrayList<ECHybridListSectionVO> sections2 = eCHybridListVO.getSections();
        if (sections2 != null) {
            if (sections2.isEmpty()) {
                return true;
            }
            Iterator<ECHybridListSectionVO> it = sections2.iterator();
            while (it.hasNext()) {
                ArrayList<ECHybridListItemVO> items = it.next().getItems();
                if (items == null || items.isEmpty()) {
                }
            }
            return true;
        }
        return false;
    }

    public static final List<ECLynxCard> LJ(ECShopRecyclerView eCShopRecyclerView) {
        WindowLynxHolder windowLynxHolder;
        ECLynxCard eCLynxCardW;
        Intrinsics.checkNotNullParameter(eCShopRecyclerView, "<this>");
        StaggeredGridLayoutManager layoutManager = eCShopRecyclerView.getLayoutManager();
        if (layoutManager == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int[] iArr = LIZ;
        int[] iArrFindFirstVisibleItemPositions = layoutManager.findFirstVisibleItemPositions(iArr);
        Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
        Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
        if (numMinOrNull != null) {
            int iIntValue = numMinOrNull.intValue();
            int[] iArrFindLastVisibleItemPositions = layoutManager.findLastVisibleItemPositions(iArr);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
            if (numMaxOrNull != null) {
                int iIntValue2 = numMaxOrNull.intValue();
                if (iIntValue >= 0 && iIntValue2 >= iIntValue) {
                    ArrayList arrayList = new ArrayList();
                    if (iIntValue <= iIntValue2) {
                        while (true) {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = eCShopRecyclerView.findViewHolderForAdapterPosition(iIntValue);
                            if ((viewHolderFindViewHolderForAdapterPosition instanceof WindowLynxHolder) && (windowLynxHolder = (WindowLynxHolder) viewHolderFindViewHolderForAdapterPosition) != null && (eCLynxCardW = ((ECLynxCardPresenter) windowLynxHolder.C.getValue()).W()) != null) {
                                arrayList.add(eCLynxCardW);
                            }
                            if (iIntValue == iIntValue2) {
                                break;
                            }
                            iIntValue++;
                        }
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final void LJIIIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.rightMargin = i;
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public static final ECHybridListVO LJI(ECHybridListVO eCHybridListVO, List<ECHybridListSectionVO> list) {
        Intrinsics.checkNotNullParameter(eCHybridListVO, "<this>");
        ECHybridListVO eCHybridListVO2 = new ECHybridListVO();
        ArrayList<ECHybridListSectionVO> arrayList = new ArrayList<>();
        if (list != null) {
            arrayList.addAll(list);
        }
        eCHybridListVO2.setSections(arrayList);
        eCHybridListVO2.setItemConfigs(eCHybridListVO.getItemConfigs());
        eCHybridListVO2.setListStyle(eCHybridListVO.getListStyle());
        return eCHybridListVO2;
    }

    public static final void LIZIZ(ECHybridListVO eCHybridListVO, WindowLayoutType layoutType) {
        C606810NkK c606810NkK;
        C606840NkN c606840NkN;
        Intrinsics.checkNotNullParameter(eCHybridListVO, "<this>");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        ArrayList<ECHybridListSectionVO> sections = eCHybridListVO.getSections();
        if (sections != null) {
            Iterator<ECHybridListSectionVO> it = sections.iterator();
            while (it.hasNext()) {
                ArrayList<ECHybridListItemVO> items = it.next().getItems();
                if (items != null) {
                    Iterator<ECHybridListItemVO> it2 = items.iterator();
                    while (it2.hasNext()) {
                        Object itemData = it2.next().getItemData();
                        if ((itemData instanceof C606810NkK) && (c606810NkK = (C606810NkK) itemData) != null && (c606840NkN = c606810NkK.j) != null) {
                            c606840NkN.k = layoutType;
                        }
                    }
                }
            }
        }
    }

    public static final ECHybridListSectionVO LJIIIIZZ(Double d, String str) {
        if (d != null && !Intrinsics.areEqual(d, 0.0d)) {
            ECHybridListItemVO eCHybridListItemVO = new ECHybridListItemVO();
            eCHybridListItemVO.setSpanSize(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_0");
            eCHybridListItemVO.setItemId(StringBuilderCache.release(sb));
            eCHybridListItemVO.setItemType(Integer.valueOf(C0NJ1.LIZ(998)));
            eCHybridListItemVO.setItemData(new C0NJZ(d.doubleValue()));
            ECHybridListSectionVO eCHybridListSectionVO = new ECHybridListSectionVO();
            eCHybridListSectionVO.setItems(CollectionsKt__CollectionsKt.arrayListOf(eCHybridListItemVO));
            eCHybridListSectionVO.setSectionId(str);
            eCHybridListSectionVO.setLayoutColumn(1);
            return eCHybridListSectionVO;
        }
        return null;
    }

    public static final void LIZ(ECHybridListVO eCHybridListVO, boolean z) {
        ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig;
        ECHybridListLynxItemConfigVO lynxConfig;
        int layoutColumn;
        String str;
        int layoutColumn2;
        Intrinsics.checkNotNullParameter(eCHybridListVO, "<this>");
        ArrayList<ECHybridListSectionVO> sections = eCHybridListVO.getSections();
        if (sections == null) {
            return;
        }
        Iterator<ECHybridListSectionVO> it = sections.iterator();
        while (it.hasNext()) {
            ECHybridListSectionVO next = it.next();
            ArrayList<ECHybridListItemVO> items = next.getItems();
            if (items != null) {
                Iterator<ECHybridListItemVO> it2 = items.iterator();
                while (it2.hasNext()) {
                    ECHybridListItemVO next2 = it2.next();
                    Integer itemType = next2.getItemType();
                    if (itemType != null) {
                        int iIntValue = itemType.intValue();
                        if (ECHybridListItemType.Companion.isLynxCard(iIntValue)) {
                            HashMap<String, ECHybridListVO.ECHybridListItemConfig> itemConfigs = eCHybridListVO.getItemConfigs();
                            if (itemConfigs != null && (eCHybridListItemConfig = itemConfigs.get(String.valueOf(iIntValue))) != null && (lynxConfig = eCHybridListItemConfig.getLynxConfig()) != null && lynxConfig.getFormModifiable()) {
                                if (z) {
                                    layoutColumn = next.getLayoutColumn();
                                } else {
                                    layoutColumn = next.getLayoutColumn() / 2;
                                }
                                next2.setSpanSize(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(layoutColumn, 1)));
                                Object itemData = next2.getItemData();
                                String strLIZ = null;
                                if ((itemData instanceof String) && (str = (String) itemData) != null) {
                                    strLIZ = C337620D5h.LIZ(str, new ALambdaS24S0010000_14(z, 1));
                                }
                                next2.setItemData(strLIZ);
                            }
                        } else {
                            Set<Integer> set = C595960NIx.LIZ;
                            Integer itemType2 = next2.getItemType();
                            if (itemType2 != null && C595960NIx.LIZIZ.contains(itemType2)) {
                                if (z) {
                                    layoutColumn2 = next.getLayoutColumn();
                                } else {
                                    layoutColumn2 = next.getLayoutColumn() / 2;
                                }
                                next2.setSpanSize(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(layoutColumn2, 1)));
                            }
                        }
                    }
                }
            }
        }
    }

    public static final ECHybridListItemVO LJII(String str, Double d, int i) {
        if (d != null && !Intrinsics.areEqual(d, 0.0d)) {
            ECHybridListItemVO eCHybridListItemVO = new ECHybridListItemVO();
            eCHybridListItemVO.setSpanSize(Integer.valueOf(i));
            eCHybridListItemVO.setItemId(str);
            eCHybridListItemVO.setItemType(Integer.valueOf(C0NJ1.LIZ(998)));
            eCHybridListItemVO.setItemData(new C0NJZ(d.doubleValue()));
            return eCHybridListItemVO;
        }
        return null;
    }

    public static final void LJIIJ(ECHybridListVO eCHybridListVO, WindowLayoutType layoutType, C606810NkK c606810NkK) {
        Map<String, ? extends Map<WindowLayoutType, ECHybridListStyleVO>> map;
        ArrayList<ECHybridListSectionVO> sections;
        ECHybridListSectionVO next;
        Intrinsics.checkNotNullParameter(eCHybridListVO, "<this>");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (c606810NkK == null || (map = c606810NkK.k) == null) {
            return;
        }
        for (Map.Entry<String, ? extends Map<WindowLayoutType, ECHybridListStyleVO>> entry : map.entrySet()) {
            String key = entry.getKey();
            ECHybridListStyleVO eCHybridListStyleVO = entry.getValue().get(layoutType);
            if (eCHybridListStyleVO != null && (sections = eCHybridListVO.getSections()) != null) {
                Iterator<ECHybridListSectionVO> it = sections.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(next.getSectionId(), key)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ECHybridListSectionVO eCHybridListSectionVO = next;
                if (eCHybridListSectionVO != null) {
                    eCHybridListSectionVO.setSectionStyle(eCHybridListStyleVO);
                }
            }
        }
    }
}
