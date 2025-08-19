package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XGF, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGF {
    public final List<String> LIZ;
    public C0XGE LIZIZ;
    public Map<String, List<View>> LIZJ;
    public Map<String, List<BaseSideBarCellComponent>> LIZLLL;
    public String LJ;
    public boolean LJFF;

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0XGE] */
    public final void LIZLLL() {
        String strCurrentShowTab;
        C1BN0 mPFTabChangeAbility;
        if (this.LJFF) {
            return;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new InterfaceC1234520i7b() { // from class: X.0XGE
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    List<BaseSideBarCellComponent> list;
                    List list2;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    C0XGF c0xgf = this.a;
                    c0xgf.getClass();
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("changeUiVisible, currentTabId: ");
                    sb.append(c0xgf.LJ);
                    sb.append(", tabId: ");
                    sb.append(tabId);
                    c1bqx.LIZLLL("DiffModuleUiManager", StringBuilderCache.release(sb));
                    if (!Intrinsics.areEqual(c0xgf.LJ, tabId)) {
                        Map<String, List<View>> map = c0xgf.LIZJ;
                        if (map != null) {
                            List list3 = (List) ((LinkedHashMap) map).get(c0xgf.LJ);
                            if (list3 != null) {
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    ((View) it.next()).setVisibility(8);
                                }
                            }
                        }
                        Map<String, List<View>> map2 = c0xgf.LIZJ;
                        if (map2 != null && (list2 = (List) ((LinkedHashMap) map2).get(tabId)) != null) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                ((View) it2.next()).setVisibility(0);
                            }
                        }
                        Map<String, List<BaseSideBarCellComponent>> map3 = c0xgf.LIZLLL;
                        List<BaseSideBarCellComponent> list4 = null;
                        if (map3 != null) {
                            list = (List) ((LinkedHashMap) map3).get(c0xgf.LJ);
                        } else {
                            list = null;
                        }
                        Map<String, List<BaseSideBarCellComponent>> map4 = c0xgf.LIZLLL;
                        if (map4 != null) {
                            list4 = (List) ((LinkedHashMap) map4).get(tabId);
                        }
                        if (list != null) {
                            for (BaseSideBarCellComponent baseSideBarCellComponent : list) {
                                if (list4 != null && list4.contains(baseSideBarCellComponent)) {
                                    baseSideBarCellComponent.LJJIZ(ILiteComponentLifeCycle.ModuleVisibleChangeType.REFRESH, tabId);
                                } else {
                                    baseSideBarCellComponent.LJJIZ(ILiteComponentLifeCycle.ModuleVisibleChangeType.Hide, tabId);
                                }
                            }
                        }
                        if (list4 != null) {
                            for (BaseSideBarCellComponent baseSideBarCellComponent2 : list4) {
                                if (list == null || !list.contains(baseSideBarCellComponent2)) {
                                    baseSideBarCellComponent2.LJJIZ(ILiteComponentLifeCycle.ModuleVisibleChangeType.Show, tabId);
                                }
                            }
                        }
                    }
                    this.a.LJ = tabId;
                }
            };
        }
        C0XGE c0xge = this.LIZIZ;
        if (c0xge != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.yV(c0xge, "root");
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        this.LJ = strCurrentShowTab;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, currentTabId: ");
        sb.append(this.LJ);
        c1bqx.LIZLLL("DiffModuleUiManager", StringBuilderCache.release(sb));
        this.LJFF = true;
    }

    public final void LJ() {
        List<BaseSideBarCellComponent> list;
        Map<String, List<BaseSideBarCellComponent>> map = this.LIZLLL;
        if (map != null) {
            list = map.get(this.LJ);
        } else {
            list = null;
        }
        Map<String, List<BaseSideBarCellComponent>> map2 = this.LIZLLL;
        if (map2 != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Map.Entry<String, List<BaseSideBarCellComponent>> entry : map2.entrySet()) {
                String key = entry.getKey();
                List<BaseSideBarCellComponent> value = entry.getValue();
                if (!Intrinsics.areEqual(key, this.LJ)) {
                    for (Object obj : value) {
                        if (list == null || !list.contains(obj)) {
                            linkedHashSet.add(obj);
                        }
                    }
                }
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((BaseSideBarCellComponent) it.next()).LJJIZ(ILiteComponentLifeCycle.ModuleVisibleChangeType.Hide, this.LJ);
            }
        }
    }

    public C0XGF(List<String> supportSideBarTabs) {
        Intrinsics.checkNotNullParameter(supportSideBarTabs, "supportSideBarTabs");
        this.LIZ = supportSideBarTabs;
        this.LJ = "";
    }

    public final void LIZIZ(BaseSideBarCellComponent component, List tabIds) {
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        Intrinsics.checkNotNullParameter(component, "component");
        LIZ(component, tabIds);
        Map<String, List<BaseSideBarCellComponent>> map = this.LIZLLL;
        if (map != null) {
            List list = (List) ((LinkedHashMap) map).get(this.LJ);
            if (list != null && list.contains(component)) {
                component.LJJIZ(ILiteComponentLifeCycle.ModuleVisibleChangeType.Show, this.LJ);
                return;
            }
        }
        component.LJJIZ(ILiteComponentLifeCycle.ModuleVisibleChangeType.Hide, this.LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(BaseSideBarCellComponent component, List tabIds) {
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        Intrinsics.checkNotNullParameter(component, "component");
        LIZLLL();
        if (this.LIZLLL == null) {
            this.LIZLLL = new LinkedHashMap();
        }
        for (Object obj : tabIds) {
            Map<String, List<BaseSideBarCellComponent>> map = this.LIZLLL;
            if (map != 0) {
                List arrayList = (List) ((LinkedHashMap) map).get(obj);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(obj, arrayList);
                }
                if (!arrayList.contains(component)) {
                    arrayList.add(component);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(View view, List tabIds) {
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        Intrinsics.checkNotNullParameter(view, "view");
        LIZLLL();
        if (this.LIZJ == null) {
            this.LIZJ = new LinkedHashMap();
        }
        for (Object obj : tabIds) {
            Map<String, List<View>> map = this.LIZJ;
            if (map != 0) {
                List arrayList = (List) ((LinkedHashMap) map).get(obj);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(obj, arrayList);
                }
                if (!arrayList.contains(view)) {
                    arrayList.add(view);
                }
            }
        }
        if (!tabIds.contains(this.LJ)) {
            view.setVisibility(8);
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addModuleView, currentTabId: ");
        sb.append(this.LJ);
        sb.append(", view: ");
        sb.append(view);
        sb.append(", tag: ");
        sb.append(view.getTag());
        sb.append(", tabIds: ");
        sb.append(tabIds);
        c1bqx.LIZLLL("DiffModuleUiManager", StringBuilderCache.release(sb));
    }
}
