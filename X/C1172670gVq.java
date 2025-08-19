package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172670gVq extends ViewModel implements InterfaceC1172640gVn {
    public static final /* synthetic */ int e = 0;
    public final C1172630gVm a;
    public final HashMap<String, List<C1172690gVs>> b;
    public final HashMap<String, SearchResultParam> c;
    public final HashMap<String, InterfaceC900260ZDh> d;

    public C1172670gVq() {
        this(new C1172630gVm());
    }

    public C1172670gVq(C1172630gVm repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
        this.b = new HashMap<>();
        this.c = new HashMap<>();
        this.d = new HashMap<>();
    }

    public final void bl1(String tabName) {
        InterfaceC900260ZDh interfaceC900260ZDh;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[刷新垂搜页面参数] tab: ");
        sb.append(tabName);
        C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
        SearchResultParam searchResultParamAl1 = al1(tabName);
        if (searchResultParamAl1 != null && (interfaceC900260ZDh = this.d.get(tabName)) != null) {
            interfaceC900260ZDh.LIZ(searchResultParamAl1);
        }
    }

    public final SearchResultParam al1(String tabName) {
        SearchResultParam searchResultParamDeepCopy;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        SearchResultParam searchResultParam = this.a.LIZ;
        if (searchResultParam == null || (searchResultParamDeepCopy = searchResultParam.deepCopy()) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[从源参数获取垂搜的SearchResultParam] tabName: ");
        sb.append(tabName);
        sb.append(", param: ");
        sb.append(searchResultParamDeepCopy);
        C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
        List<C1172690gVs> list = this.b.get(tabName);
        if (list != null) {
            for (C1172690gVs c1172690gVs : list) {
                Map<String, InterfaceC1172610gVk> map = C1172550gVe.LIZ;
                InterfaceC1172610gVk interfaceC1172610gVkLIZ = C1172550gVe.LIZ(c1172690gVs.LIZ);
                if (interfaceC1172610gVkLIZ != null) {
                    interfaceC1172610gVkLIZ.LIZ(searchResultParamDeepCopy, c1172690gVs.LIZIZ);
                }
            }
        }
        return searchResultParamDeepCopy;
    }

    @Override // X.InterfaceC1172640gVn
    public final void vb1(C1172690gVs actionCombination) {
        Intrinsics.checkNotNullParameter(actionCombination, "actionCombination");
        Map<String, InterfaceC1172610gVk> map = C1172550gVe.LIZ;
        InterfaceC1172610gVk interfaceC1172610gVkLIZ = C1172550gVe.LIZ(actionCombination.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[源参数更新] actionName: ");
        sb.append(actionCombination.LIZ);
        sb.append(" value: ");
        sb.append(actionCombination.LIZIZ);
        C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
        Collection<SearchResultParam> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (SearchResultParam searchResultParam : collectionValues) {
            if (interfaceC1172610gVkLIZ != null) {
                Intrinsics.checkNotNull(searchResultParam);
                interfaceC1172610gVkLIZ.LIZ(searchResultParam, actionCombination.LIZIZ);
            }
        }
    }

    public final void Yk1(C1172680gVr c1172680gVr) {
        String str = c1172680gVr.LIZ;
        SearchResultParam searchResultParam = this.c.get(str);
        if (searchResultParam != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[添加Action] ");
            sb.append(str);
            sb.append(" 垂搜页面已存在，直接执行action");
            C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
            for (C1172690gVs c1172690gVs : c1172680gVr.LIZIZ) {
                Map<String, InterfaceC1172610gVk> map = C1172550gVe.LIZ;
                InterfaceC1172610gVk interfaceC1172610gVkLIZ = C1172550gVe.LIZ(c1172690gVs.LIZ);
                if (interfaceC1172610gVkLIZ != null) {
                    interfaceC1172610gVkLIZ.LIZ(searchResultParam, c1172690gVs.LIZIZ);
                }
            }
        }
        List<C1172690gVs> list = this.b.get(str);
        if (list != null) {
            for (C1172690gVs c1172690gVs2 : c1172680gVr.LIZIZ) {
                String str2 = c1172690gVs2.LIZ;
                Iterator<T> it = list.iterator();
                while (true) {
                    int i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((C1172690gVs) it.next()).LIZ, str2)) {
                        String str3 = c1172690gVs2.LIZ;
                        int i2 = -1;
                        for (Object obj : list) {
                            int i3 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (Intrinsics.areEqual(((C1172690gVs) obj).LIZ, str3)) {
                                i2 = i;
                            }
                            i = i3;
                        }
                        if (i2 > -1) {
                            list.remove(i2);
                        }
                    }
                }
            }
            list.addAll(c1172680gVr.LIZIZ);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c1172680gVr.LIZIZ);
        this.b.put(str, arrayList);
    }

    public final void Zk1(Object value, String tab, String actionName) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(value, "value");
        if (tab.length() != 0 && actionName.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[添加action] tab: ");
            sb.append(tab);
            sb.append(", actionName: ");
            sb.append(actionName);
            sb.append(", value: ");
            sb.append(value);
            C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
            C1172690gVs c1172690gVs = new C1172690gVs(actionName, value);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c1172690gVs);
            Yk1(new C1172680gVr(tab, arrayList));
        }
    }
}
