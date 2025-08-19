package X;

import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.UpdateRenderInfo;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterItemDeleteMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterItemUpdateMobEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188050gue {
    public FilterViewModel LIZ;
    public InterfaceC1188150guo LIZIZ;
    public List<UpdateRenderInfo> LIZJ;
    public Map<String, BusinessItem> LIZLLL;
    public Map<String, StyleItem> LJ;
    public SelectInfo LJFF;
    public SearchFilterItemDeleteMobEvent LJI;
    public SearchFilterItemUpdateMobEvent LJII;
    public Boolean LJIIIIZZ;
    public Boolean LJIIIZ;
    public Integer LJIIJ;

    public final List<String> LIZJ() {
        List<RenderLine> renderInfo;
        int size;
        ArrayList arrayList = new ArrayList();
        SelectInfo selectInfo = this.LJFF;
        if (selectInfo != null && (renderInfo = selectInfo.getRenderInfo()) != null) {
            Iterator<T> it = renderInfo.iterator();
            while (it.hasNext()) {
                List<RenderItem> renderItemList = ((RenderLine) it.next()).getRenderItemList();
                if (renderItemList != null) {
                    size = renderItemList.size();
                } else {
                    size = 0;
                }
                arrayList.add(String.valueOf(size));
            }
        }
        return arrayList;
    }

    public final void LJI() {
        List<String> listLJII;
        List<RenderLine> renderInfo;
        List<RenderLine> renderInfo2;
        SelectStatusHelper selectStatusHelper;
        FilterViewModel filterViewModel = this.LIZ;
        if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null) {
            listLJII = selectStatusHelper.LJII();
        } else {
            listLJII = null;
        }
        SelectInfo selectInfo = this.LJFF;
        if (selectInfo != null && (renderInfo2 = selectInfo.getRenderInfo()) != null) {
            Iterator<RenderLine> it = renderInfo2.iterator();
            while (it.hasNext()) {
                List<RenderItem> renderItemList = it.next().getRenderItemList();
                if (renderItemList != null) {
                    for (RenderItem renderItem : renderItemList) {
                        if (renderItem.isDefaultSelect() != null) {
                            renderItem.setDefaultSelect(Boolean.FALSE);
                        }
                        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                        if (childrenComponent != null && !childrenComponent.isEmpty()) {
                            LIZIZ(renderItem);
                        }
                    }
                }
            }
        }
        if (listLJII != null) {
            for (String str : listLJII) {
                SelectInfo selectInfo2 = this.LJFF;
                if (selectInfo2 != null && (renderInfo = selectInfo2.getRenderInfo()) != null) {
                    Iterator<RenderLine> it2 = renderInfo.iterator();
                    while (it2.hasNext()) {
                        List<RenderItem> renderItemList2 = it2.next().getRenderItemList();
                        if (renderItemList2 != null) {
                            for (RenderItem renderItem2 : renderItemList2) {
                                if (Intrinsics.areEqual(str, renderItem2.getDataId())) {
                                    renderItem2.setDefaultSelect(Boolean.TRUE);
                                } else {
                                    LJ(str, renderItem2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LIZIZ(RenderItem renderItem) {
        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
        if (childrenComponent != null) {
            for (RenderItem renderItem2 : childrenComponent) {
                if (renderItem2.isDefaultSelect() != null) {
                    renderItem2.setDefaultSelect(Boolean.FALSE);
                }
                List<RenderItem> childrenComponent2 = renderItem2.getChildrenComponent();
                if (childrenComponent2 != null && !childrenComponent2.isEmpty()) {
                    LIZIZ(renderItem2);
                }
            }
        }
    }

    public final void LJFF(Set<RenderLine> set) {
        SelectStatusHelper selectStatusHelper;
        List<String> listLJII;
        Iterator<RenderLine> it = set.iterator();
        while (it.hasNext()) {
            List<RenderItem> renderItemList = it.next().getRenderItemList();
            if (renderItemList != null) {
                for (RenderItem renderItem : renderItemList) {
                    if (renderItem.isDefaultSelect() != null) {
                        renderItem.setDefaultSelect(Boolean.FALSE);
                    }
                }
            }
        }
        FilterViewModel filterViewModel = this.LIZ;
        if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null && (listLJII = selectStatusHelper.LJII()) != null) {
            for (String str : listLJII) {
                Iterator<RenderLine> it2 = set.iterator();
                while (it2.hasNext()) {
                    List<RenderItem> renderItemList2 = it2.next().getRenderItemList();
                    if (renderItemList2 != null) {
                        for (RenderItem renderItem2 : renderItemList2) {
                            if (Intrinsics.areEqual(str, renderItem2.getDataId())) {
                                renderItem2.setDefaultSelect(Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LJ(String str, RenderItem renderItem) {
        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
        if (childrenComponent != null) {
            for (RenderItem renderItem2 : childrenComponent) {
                if (Intrinsics.areEqual(str, renderItem2.getDataId())) {
                    renderItem2.setDefaultSelect(Boolean.TRUE);
                } else {
                    LJ(str, renderItem2);
                }
            }
        }
    }

    public final void LIZ(String str, List<RenderItem> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (RenderItem renderItem : list) {
            if (Intrinsics.areEqual(str, renderItem.getDataId())) {
                this.LJIIIZ = Boolean.TRUE;
            } else {
                LIZ(str, renderItem.getChildrenComponent());
            }
        }
    }

    public final void LIZLLL(String str, RenderItem renderItem, boolean z) {
        if (!z) {
            renderItem.setRenderView(null);
            renderItem.setDefaultSelect(Boolean.FALSE);
            renderItem.setCurrentStatus(null);
            renderItem.setStatusPath(null);
            renderItem.setParentRenderItem(null);
        }
        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
        if (childrenComponent != null) {
            List<RenderItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) childrenComponent);
            Iterator<RenderItem> it = mutableList.iterator();
            while (it.hasNext()) {
                RenderItem next = it.next();
                if (Intrinsics.areEqual(str, next.getDataId())) {
                    this.LJIIIIZZ = Boolean.TRUE;
                    it.remove();
                } else {
                    LIZLLL(str, next, z);
                }
            }
            if (mutableList.isEmpty()) {
                renderItem.setChildrenComponent(null);
            } else {
                renderItem.setChildrenComponent(mutableList);
            }
        }
    }
}
