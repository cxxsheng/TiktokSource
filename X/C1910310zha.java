package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_CONTAINER_UPDATE_CONTAINER_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_CONTAINER_UPDATE_TREE_NODE_NULL;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_CONTAINER_UPDATE_TYPE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_NODE_NOT_COMPONENT_TYPE;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_NODE_UPDATE_TREE_NODE_NULL;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_NODE_UPDATE_TYPE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_PROVIDER_NOT_REGISTER;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_REFRESH_CONTAINER_TYPE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_REFRESH_LAYOUT_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_REFRESH_NODES_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_REFRESH_TREE_MAP_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.view.VisibleState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS156S0400000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0zha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910310zha {
    public final DitoViewModel LIZ;
    public final List<InterfaceC1909760zgh> LIZIZ;
    public final Lazy LIZJ;
    public final boolean LIZLLL;

    public C1910310zha(DitoViewModel ditoViewModel) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.LIZ = ditoViewModel;
        this.LIZIZ = arrayList;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(125));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1909760zgh) it.next()).LIZ(this.LIZ);
        }
        Dito dito = Dito.LIZ;
        this.LIZLLL = Dito.LIZJ().getUseDitoNodeMerge();
    }

    public final List LJFF(C1910320zhb c1910320zhb, boolean z) {
        DitoNode ditoNode;
        DitoNode ditoNode2;
        ArrayList arrayList = new ArrayList();
        if ((z && (ditoNode2 = c1910320zhb.LIZ) != null && ditoNode2.isViewStubAndNotInflated(DitoExtUtilsKt.LJIIIZ(this.LIZ))) || c1910320zhb.LJ == VisibleState.GONE || (ditoNode = c1910320zhb.LIZ) == null) {
            return arrayList;
        }
        if (Intrinsics.areEqual(ditoNode.getType(), "component")) {
            arrayList.add(c1910320zhb);
        } else {
            Iterator<C1910320zhb> it = c1910320zhb.LIZLLL.iterator();
            while (it.hasNext()) {
                arrayList.addAll(LJFF(it.next(), z));
            }
        }
        return arrayList;
    }

    public static List LIZ(List oldModelList, List newModelList) {
        List list;
        String str;
        Intrinsics.checkNotNullParameter(oldModelList, "oldModelList");
        Intrinsics.checkNotNullParameter(newModelList, "newModelList");
        ArrayList arrayList = new ArrayList();
        if (oldModelList.size() > newModelList.size()) {
            str = "remove";
            list = newModelList;
        } else if (oldModelList.size() < newModelList.size()) {
            list = oldModelList;
            str = "loadMore";
        } else {
            list = oldModelList;
            str = "update";
        }
        int size = list.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            if (!Intrinsics.areEqual(oldModelList.get(i2), newModelList.get(i2))) {
                if (i == -1) {
                    i = i2;
                }
            } else if (i != -1) {
                DitoUpdateData ditoUpdateData = new DitoUpdateData("body", "update", i, i2 - i);
                arrayList.add(ditoUpdateData);
                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFinalUpdateData: ");
                sb.append(ditoUpdateData);
                c1916670zrq.i("dito_log", StringBuilderCache.release(sb));
                i = -1;
            }
        }
        if (i != -1) {
            DitoUpdateData ditoUpdateData2 = new DitoUpdateData("body", "update", i, list.size() - i);
            arrayList.add(ditoUpdateData2);
            C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getFinalUpdateData: ");
            sb2.append(ditoUpdateData2);
            c1916670zrq2.i("dito_log", StringBuilderCache.release(sb2));
        }
        if (Intrinsics.areEqual(str, "loadMore")) {
            DitoUpdateData ditoUpdateData3 = new DitoUpdateData("body", str, list.size(), Math.abs(oldModelList.size() - newModelList.size()));
            C1916670zrq c1916670zrq3 = C1916670zrq.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getFinalUpdateData: ");
            sb3.append(ditoUpdateData3);
            c1916670zrq3.i("dito_log", StringBuilderCache.release(sb3));
            arrayList.add(ditoUpdateData3);
        }
        return arrayList;
    }

    public final BaseDitoModel<?> LIZLLL(C1910320zhb treeNode, boolean z) {
        String subType;
        String subType2;
        C1910320zhb c1910320zhb;
        DitoNode ditoNode;
        Context context;
        BaseDitoView<?> baseDitoViewLIZJ;
        C1910320zhb c1910320zhb2;
        DitoNode ditoNode2;
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        String str = null;
        if (z && (ditoNode2 = treeNode.LIZ) != null && ditoNode2.isViewStubAndNotInflated(DitoExtUtilsKt.LJIIIZ(this.LIZ))) {
            DitoNode ditoNode3 = treeNode.LIZ;
            if ((ditoNode3 != null && !ditoNode3.isInflateViewStubAfterFmp()) || this.LIZ.g.LJJLIIIJILLIZJL().getValue() == null) {
                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getModelFromProviders return null cause viewStub: ");
                sb.append(treeNode.LIZIZ);
                c1916670zrq.i("dito_log", StringBuilderCache.release(sb));
            }
            return null;
        }
        Iterator it = ((List) this.LIZ.h.LIZIZ.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            BaseDitoModel<?> baseDitoModelLIZIZ = ((InterfaceC944803fv) it.next()).LIZIZ(this.LIZ, treeNode);
            if (baseDitoModelLIZIZ != null) {
                C1910190zhO c1910190zhO = this.LIZ.h;
                c1910190zhO.getClass();
                if (c1910190zhO.LJII) {
                    String str2 = baseDitoModelLIZIZ.LIZIZ.LIZIZ;
                    if (str2.length() != 0 && (ditoNode = (c1910320zhb = baseDitoModelLIZIZ.LIZIZ).LIZ) != null && ditoNode.isPreloadInBody() && Intrinsics.areEqual(C1910320zhb.LJIIJ(c1910320zhb), "body") && !c1910190zhO.LJIIIIZZ.containsKey(str2) && (context = c1910190zhO.LIZ.a.getContext()) != null && (baseDitoViewLIZJ = c1910190zhO.LIZJ(context, baseDitoModelLIZIZ.LIZIZ, baseDitoModelLIZIZ)) != null) {
                        baseDitoViewLIZJ.getDataCenter().LJIILJJIL().setValue(new C1909560zgN(baseDitoViewLIZJ, baseDitoViewLIZJ.getModel(), baseDitoViewLIZJ.i));
                        C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPreload: tag = ");
                        BaseDitoModel model = baseDitoViewLIZJ.getModel();
                        if (model != null && (c1910320zhb2 = model.LIZIZ) != null) {
                            str = c1910320zhb2.LIZIZ;
                        }
                        sb2.append(str);
                        c1916670zrq2.i("dito_component", StringBuilderCache.release(sb2));
                        c1910190zhO.LJIIIIZZ.put(str2, baseDitoViewLIZJ);
                    }
                }
                return baseDitoModelLIZIZ;
            }
        }
        DitoViewModel ditoViewModel = this.LIZ;
        DATA_PROVIDER_NOT_REGISTER data_provider_not_register = DATA_PROVIDER_NOT_REGISTER.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        DitoNode ditoNode4 = treeNode.LIZ;
        if (ditoNode4 != null) {
            subType = ditoNode4.getSubType();
        } else {
            subType = null;
        }
        sb3.append(subType);
        sb3.append("未注册");
        String strRelease = StringBuilderCache.release(sb3);
        Pair[] pairArr = new Pair[2];
        DitoNode ditoNode5 = treeNode.LIZ;
        if (ditoNode5 != null) {
            subType2 = ditoNode5.getSubType();
        } else {
            subType2 = null;
        }
        pairArr[0] = TuplesKt.to("node_sub_type", subType2);
        pairArr[1] = TuplesKt.to("node_tag", treeNode.LIZIZ);
        DitoExtUtilsKt.LJIIJ(ditoViewModel, data_provider_not_register, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
        return null;
    }

    public final synchronized C1909640zgV LIZIZ(DitoPage ditoNode, Map<String, C1910320zhb> treeMap, Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> containerModelMap) {
        List<DitoUpdateData> listEmptyList;
        boolean z;
        Intrinsics.checkNotNullParameter(ditoNode, "ditoNode");
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        Intrinsics.checkNotNullParameter(containerModelMap, "containerModelMap");
        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (ditoNode.hasRoot()) {
            LJI(ditoNode, treeMap, containerModelMap);
            z = true;
        } else {
            listEmptyList = LJIIIIZZ(ditoNode.getLayout(), ditoNode.getNodes(), treeMap, containerModelMap);
            z = false;
        }
        return new C1909640zgV(ditoNode, z, listEmptyList);
    }

    public static IndexedValue LIZJ(C1910310zha c1910310zha, C1910320zhb oldTreeNode, List modelList) {
        IndexedValue indexedValue;
        Object next;
        Object next2;
        Dito dito = Dito.LIZ;
        boolean fixDitoTreeNodeInsertBug = Dito.LIZJ().getFixDitoTreeNodeInsertBug();
        c1910310zha.getClass();
        Intrinsics.checkNotNullParameter(oldTreeNode, "oldTreeNode");
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        if (fixDitoTreeNodeInsertBug) {
            indexedValue = null;
            while (true) {
                C1910320zhb c1910320zhbLJ = C1910320zhb.LJ(oldTreeNode, null, true, 3);
                if (c1910320zhbLJ == null) {
                    oldTreeNode = C1910320zhb.LJIILLIIL(oldTreeNode, null, 3);
                    if (oldTreeNode == null) {
                        break;
                    }
                } else {
                    Iterator it = CollectionsKt___CollectionsKt.withIndex(modelList).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next2).getValue()).LIZIZ, c1910320zhbLJ)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    indexedValue = (IndexedValue) next2;
                    oldTreeNode = C1910320zhb.LJIILLIIL(c1910320zhbLJ, null, 3);
                    if (oldTreeNode == null || indexedValue != null) {
                        break;
                    }
                }
            }
        } else {
            indexedValue = null;
            while (true) {
                C1910320zhb c1910320zhbLJ2 = C1910320zhb.LJ(oldTreeNode, null, false, 7);
                if (c1910320zhbLJ2 == null) {
                    oldTreeNode = C1910320zhb.LJIILLIIL(oldTreeNode, null, 3);
                    if (oldTreeNode == null) {
                        return indexedValue;
                    }
                } else {
                    Iterator it2 = CollectionsKt___CollectionsKt.withIndex(modelList).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next).getValue()).LIZIZ, c1910320zhbLJ2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    indexedValue = (IndexedValue) next;
                    oldTreeNode = C1910320zhb.LJIILL(c1910320zhbLJ2);
                    if (oldTreeNode == null || indexedValue != null) {
                        break;
                    }
                }
            }
        }
        return indexedValue;
    }

    public final void LJI(DitoPage ditoPage, Map<String, C1910320zhb> treeMap, Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> containerModelMap) {
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        Intrinsics.checkNotNullParameter(containerModelMap, "containerModelMap");
        if (ditoPage == null) {
            return;
        }
        Map<String, List<String>> layout = ditoPage.getLayout();
        if (layout != null && !layout.isEmpty()) {
            Map<String, DitoNode> nodes = ditoPage.getNodes();
            if (nodes != null && !nodes.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) treeMap;
                linkedHashMap2.clear();
                this.LIZ.g.LJJIIJZLJL().setValue(new C1908960zfP());
                Map mapLIZ = C1910340zhd.LIZ(new C1910320zhb((DitoNode) null, "root", (C1910320zhb) null, 8), ditoPage.getLayout(), ditoPage.getNodes(), linkedHashMap);
                this.LIZ.g.LJJIIJZLJL().setValue(new C1908960zfP(null, null, false));
                this.LIZ.g.LJJIIZ().setValue(new C1908960zfP());
                if (mapLIZ.isEmpty()) {
                    DitoExtUtilsKt.LJIIJ(this.LIZ, DATA_REFRESH_TREE_MAP_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
                }
                linkedHashMap2.putAll(mapLIZ);
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) containerModelMap;
                for (CopyOnWriteArrayList copyOnWriteArrayList : linkedHashMap3.values()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((BaseDitoModel) it.next()).LJII();
                    }
                    copyOnWriteArrayList.clear();
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) linkedHashMap3.get(entry.getKey());
                    if (copyOnWriteArrayList2 == null) {
                        DitoViewModel ditoViewModel = this.LIZ;
                        DATA_REFRESH_CONTAINER_TYPE_ERROR data_refresh_container_type_error = DATA_REFRESH_CONTAINER_TYPE_ERROR.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((String) entry.getKey());
                        sb.append(" 不是内置容器key");
                        DitoExtUtilsKt.LJIIJ(ditoViewModel, data_refresh_container_type_error, StringBuilderCache.release(sb), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", entry.getKey())), null, null);
                    } else {
                        C1910320zhb c1910320zhb = (C1910320zhb) entry.getValue();
                        entry.getKey();
                        copyOnWriteArrayList2.addAll(LJ(this, c1910320zhb, false, 24));
                    }
                }
                this.LIZ.g.LJJIIZ().setValue(new C1908960zfP(null, null, false));
                return;
            }
            DitoExtUtilsKt.LJIIJ(this.LIZ, DATA_REFRESH_NODES_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
            return;
        }
        DitoExtUtilsKt.LJIIJ(this.LIZ, DATA_REFRESH_LAYOUT_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
    }

    public static List LJ(C1910310zha c1910310zha, C1910320zhb c1910320zhb, boolean z, int i) {
        DitoNode ditoNode;
        DitoNode ditoNode2;
        if ((i & 16) != 0) {
            z = true;
        }
        c1910310zha.getClass();
        ArrayList arrayList = new ArrayList();
        if ((!z || (ditoNode2 = c1910320zhb.LIZ) == null || !ditoNode2.isViewStubAndNotInflated(DitoExtUtilsKt.LJIIIZ(c1910310zha.LIZ))) && c1910320zhb.LJ != VisibleState.GONE && (ditoNode = c1910320zhb.LIZ) != null) {
            if (Intrinsics.areEqual(ditoNode.getType(), "component")) {
                BaseDitoModel<?> baseDitoModelLIZLLL = c1910310zha.LIZLLL(c1910320zhb, true);
                if (baseDitoModelLIZLLL != null) {
                    arrayList.add(baseDitoModelLIZLLL);
                    return arrayList;
                }
            } else {
                Iterator<C1910320zhb> it = c1910320zhb.LIZLLL.iterator();
                while (it.hasNext()) {
                    arrayList.addAll(LJ(c1910310zha, it.next(), z, 8));
                }
            }
        }
        return arrayList;
    }

    public static DitoUpdateData LJII(C1910310zha c1910310zha, List modelList, C1910320zhb oldTreeNode, Map treeMap) {
        Object obj;
        Object next;
        int index;
        c1910310zha.getClass();
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        Intrinsics.checkNotNullParameter(oldTreeNode, "oldTreeNode");
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        Iterator it = CollectionsKt___CollectionsKt.withIndex(modelList).iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((BaseDitoModel) ((IndexedValue) next).getValue()).LIZIZ.LIZ(oldTreeNode)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        int index2 = -1;
        if (indexedValue == null || (index = indexedValue.getIndex()) == -1) {
            return null;
        }
        if (oldTreeNode.LJIJI()) {
            index2 = index;
        } else {
            for (Object obj2 : CollectionsKt___CollectionsKt.withIndex(modelList)) {
                if (((BaseDitoModel) ((IndexedValue) obj2).getValue()).LIZIZ.LIZ(oldTreeNode)) {
                    obj = obj2;
                }
            }
            IndexedValue indexedValue2 = (IndexedValue) obj;
            if (indexedValue2 != null) {
                index2 = indexedValue2.getIndex();
            }
        }
        C1910320zhb.LIZIZ(treeMap, oldTreeNode);
        if (index <= index2) {
            int i = index2;
            while (true) {
                ((BaseDitoModel) modelList.remove(i)).LJII();
                if (i == index) {
                    break;
                }
                i--;
            }
        }
        DitoUpdateData ditoUpdateData = new DitoUpdateData(C1910320zhb.LJIIJ(oldTreeNode), "remove", index, (index2 - index) + 1);
        C1916670zrq.LIZ.i("dito_log", "updateData: " + ditoUpdateData);
        return ditoUpdateData;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<DitoUpdateData> LJIIIIZZ(Map<String, ? extends List<String>> map, Map<String, DitoNode> map2, Map<String, C1910320zhb> treeMap, Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> containerModelMap) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        String subType;
        String type;
        BaseDitoModel<?> baseDitoModelLIZLLL;
        Object next;
        int index;
        BaseDitoModel<?> baseDitoModelLIZLLL2;
        Object next2;
        List<C1910320zhb> list;
        C1912510zl8 config;
        InterfaceC1910360zhf interfaceC1910360zhf;
        InterfaceC1911900zk9 interfaceC1911900zk9LIZIZ;
        InterfaceC1910360zhf interfaceC1910360zhf2;
        List<C1910320zhb> list2;
        List<C1910320zhb> list3;
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        Intrinsics.checkNotNullParameter(containerModelMap, "containerModelMap");
        C1916670zrq.LIZ.i("dito_log", "--------------------------------- 开始处理数据 ---------------------------------");
        ArrayList arrayList = new ArrayList();
        if (map2 == null) {
            return arrayList;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (map != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<Map.Entry<String, ? extends List<String>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().getValue().iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add(it2.next());
                }
            }
            for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
                if (!linkedHashSet.contains(entry.getKey())) {
                    arrayList2.add(entry.getKey());
                    linkedHashSet.add(entry.getKey());
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                LinkedHashMap linkedHashMap = (LinkedHashMap) treeMap;
                C1910320zhb c1910320zhb = (C1910320zhb) linkedHashMap.get(str);
                if (c1910320zhb == null) {
                    DitoViewModel ditoViewModel = this.LIZ;
                    DATA_CONTAINER_UPDATE_TREE_NODE_NULL data_container_update_tree_node_null = DATA_CONTAINER_UPDATE_TREE_NODE_NULL.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("在原组件树中未找到");
                    sb.append(str);
                    sb.append("对应的组件存在");
                    DitoExtUtilsKt.LJIIJ(ditoViewModel, data_container_update_tree_node_null, StringBuilderCache.release(sb), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("node_tag", str)), null, null);
                } else {
                    String strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
                    List<BaseDitoModel<?>> list4 = (CopyOnWriteArrayList) ((LinkedHashMap) containerModelMap).get(strLJIIJ);
                    if (list4 == null) {
                        DitoViewModel ditoViewModel2 = this.LIZ;
                        DATA_CONTAINER_UPDATE_CONTAINER_ERROR data_container_update_container_error = DATA_CONTAINER_UPDATE_CONTAINER_ERROR.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLJIIJ);
                        sb2.append(" 不是内置容器key");
                        DitoExtUtilsKt.LJIIJ(ditoViewModel2, data_container_update_container_error, StringBuilderCache.release(sb2), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", strLJIIJ)), null, null);
                    } else {
                        DitoNode ditoNode = map2.get(str);
                        if (ditoNode != null) {
                            C1910320zhb c1910320zhb2 = new C1910320zhb(ditoNode, c1910320zhb.LIZIZ, c1910320zhb.LIZJ, 8);
                            String updateType = ditoNode.getUpdateType();
                            if (updateType != null) {
                                switch (updateType.hashCode()) {
                                    case -934610812:
                                        if (updateType.equals("remove")) {
                                            DitoUpdateData ditoUpdateDataLJII = LJII(this, list4, c1910320zhb, linkedHashMap);
                                            if (ditoUpdateDataLJII != null) {
                                                arrayList.add(ditoUpdateDataLJII);
                                            }
                                            C1910320zhb c1910320zhb3 = c1910320zhb.LIZJ;
                                            if (c1910320zhb3 != null && (list2 = c1910320zhb3.LIZLLL) != null) {
                                                list2.remove(c1910320zhb);
                                            }
                                            linkedHashMap.remove(c1910320zhb.LIZIZ);
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                    case 94746189:
                                        if (updateType.equals("clear")) {
                                            DitoUpdateData ditoUpdateDataLJII2 = LJII(this, list4, c1910320zhb, linkedHashMap);
                                            if (ditoUpdateDataLJII2 != null) {
                                                arrayList.add(ditoUpdateDataLJII2);
                                            }
                                            c1910320zhb.LIZLLL.clear();
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1085444827:
                                        if (updateType.equals("refresh")) {
                                            DitoUpdateData ditoUpdateDataLJII3 = LJII(this, list4, c1910320zhb, linkedHashMap);
                                            if (ditoUpdateDataLJII3 != null) {
                                                arrayList.add(ditoUpdateDataLJII3);
                                            }
                                            C1910320zhb c1910320zhb4 = c1910320zhb.LIZJ;
                                            if (c1910320zhb4 != null && (list3 = c1910320zhb4.LIZLLL) != null) {
                                                int iIndexOf = list3.indexOf(c1910320zhb);
                                                list3.remove(iIndexOf);
                                                list3.add(iIndexOf, c1910320zhb2);
                                            }
                                            arrayList.add(LJIIIZ(list4, c1910320zhb2, linkedHashMap, map, map2));
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                    case 1845399899:
                                        if (updateType.equals("loadMore")) {
                                            c1910320zhb.LIZ = ditoNode;
                                            arrayList.add(LJIIIZ(list4, c1910320zhb, linkedHashMap, map, map2));
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            }
                            DitoViewModel ditoViewModel3 = this.LIZ;
                            DATA_CONTAINER_UPDATE_TYPE_ERROR data_container_update_type_error = DATA_CONTAINER_UPDATE_TYPE_ERROR.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("错误的updateType");
                            sb3.append(ditoNode.getUpdateType());
                            DitoExtUtilsKt.LJIIJ(ditoViewModel3, data_container_update_type_error, StringBuilderCache.release(sb3), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", strLJIIJ), TuplesKt.to("node_tag", c1910320zhb.LIZIZ), TuplesKt.to("node_sub_type", ditoNode.getSubType())), null, null);
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry<String, DitoNode> entry2 : map2.entrySet()) {
            if (!linkedHashSet.contains(entry2.getKey())) {
                if (!entry2.getValue().isComponentNode()) {
                    DitoViewModel ditoViewModel4 = this.LIZ;
                    DATA_NODE_NOT_COMPONENT_TYPE data_node_not_component_type = DATA_NODE_NOT_COMPONENT_TYPE.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("节点");
                    sb4.append(entry2.getKey());
                    sb4.append("非组件节点走到了组件更新流程, nodeSet: ");
                    sb4.append(GsonProtectorUtils.toJson(this.LIZ.n, linkedHashSet));
                    sb4.append(", updateNodes:");
                    sb4.append(GsonProtectorUtils.toJson(this.LIZ.n, map2.keySet()));
                    DitoExtUtilsKt.LJIIJ(ditoViewModel4, data_node_not_component_type, StringBuilderCache.release(sb4), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("node_tag", entry2.getKey()), TuplesKt.to("node_sub_type", entry2.getValue().getSubType()), TuplesKt.to("node_type", entry2.getValue().getType())), null, null);
                } else {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) treeMap;
                    C1910320zhb c1910320zhb5 = (C1910320zhb) linkedHashMap2.get(entry2.getKey());
                    if (c1910320zhb5 == null) {
                        DitoViewModel ditoViewModel5 = this.LIZ;
                        DATA_NODE_UPDATE_TREE_NODE_NULL data_node_update_tree_node_null = DATA_NODE_UPDATE_TREE_NODE_NULL.LIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("未能在原组件树中找到");
                        sb5.append(entry2.getKey());
                        sb5.append("对应的节点");
                        DitoExtUtilsKt.LJIIJ(ditoViewModel5, data_node_update_tree_node_null, StringBuilderCache.release(sb5), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("node_tag", entry2.getKey()), TuplesKt.to("node_sub_type", entry2.getValue().getSubType())), null, null);
                    } else {
                        DitoNode value = entry2.getValue();
                        if (Intrinsics.areEqual(value.getUpdateType(), "update") && (((config = value.getConfig()) == null || !config.LIZJ()) && this.LIZLLL && (interfaceC1910360zhf = (InterfaceC1910360zhf) this.LIZJ.getValue()) != null && (interfaceC1911900zk9LIZIZ = interfaceC1910360zhf.LIZIZ(value)) != null && (interfaceC1910360zhf2 = (InterfaceC1910360zhf) this.LIZJ.getValue()) != null)) {
                            interfaceC1910360zhf2.LIZ(c1910320zhb5.LIZ, value, interfaceC1911900zk9LIZIZ);
                        }
                        c1910320zhb5.LIZ = value;
                        String strLJIIJ2 = C1910320zhb.LJIIJ(c1910320zhb5);
                        if (strLJIIJ2 != null && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) containerModelMap).get(strLJIIJ2)) != null) {
                            String updateType2 = entry2.getValue().getUpdateType();
                            if (updateType2 != null) {
                                int iHashCode = updateType2.hashCode();
                                int index2 = -1;
                                if (iHashCode != -934610812) {
                                    if (iHashCode != -838846263) {
                                        if (iHashCode == 1085444827 && updateType2.equals("refresh")) {
                                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                            C1906230zb0.LIZ(null, new ALambdaS156S0400000_37(objectRef, (Ref.ObjectRef<BaseDitoModel<?>>) this, (C1910310zha) c1910320zhb5, (C1910320zhb) copyOnWriteArrayList, (List<? extends BaseDitoModel<?>>) 1));
                                            int iIndexOf2 = copyOnWriteArrayList.indexOf(objectRef.element) + 1;
                                            C1910320zhb c1910320zhb6 = (C1910320zhb) linkedHashMap2.get(c1910320zhb5.LIZIZ);
                                            if (c1910320zhb6 != null && (baseDitoModelLIZLLL = LIZLLL(c1910320zhb6, true)) != null) {
                                                copyOnWriteArrayList.add(iIndexOf2, baseDitoModelLIZLLL);
                                                DitoUpdateData ditoUpdateData = new DitoUpdateData(strLJIIJ2, "loadMore", iIndexOf2, 1);
                                                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("叶子节点增加信息: ");
                                                sb6.append(ditoUpdateData);
                                                c1916670zrq.i("dito_log", StringBuilderCache.release(sb6));
                                                arrayList3.add(ditoUpdateData);
                                            }
                                        }
                                    } else if (updateType2.equals("update")) {
                                        Iterator it4 = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList).iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                next = it4.next();
                                                if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next).getValue()).LIZIZ, c1910320zhb5)) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        IndexedValue indexedValue = (IndexedValue) next;
                                        if (indexedValue != null && (index = indexedValue.getIndex()) >= 0 && index < copyOnWriteArrayList.size()) {
                                            BaseDitoModel baseDitoModel = (BaseDitoModel) copyOnWriteArrayList.remove(index);
                                            if (baseDitoModel != null) {
                                                baseDitoModel.LJII();
                                            }
                                            C1910320zhb c1910320zhb7 = (C1910320zhb) linkedHashMap2.get(entry2.getKey());
                                            if (c1910320zhb7 != null && (baseDitoModelLIZLLL2 = LIZLLL(c1910320zhb7, true)) != null) {
                                                copyOnWriteArrayList.add(index, baseDitoModelLIZLLL2);
                                                DitoUpdateData ditoUpdateData2 = new DitoUpdateData(strLJIIJ2, "update", index, 1);
                                                C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("叶子节点更新信息: ");
                                                sb7.append(ditoUpdateData2);
                                                c1916670zrq2.i("dito_log", StringBuilderCache.release(sb7));
                                                arrayList3.add(ditoUpdateData2);
                                            }
                                        }
                                    }
                                } else if (updateType2.equals("remove")) {
                                    Iterator it5 = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList).iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            next2 = it5.next();
                                            if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next2).getValue()).LIZIZ, c1910320zhb5)) {
                                            }
                                        } else {
                                            next2 = null;
                                        }
                                    }
                                    IndexedValue indexedValue2 = (IndexedValue) next2;
                                    if (indexedValue2 != null) {
                                        index2 = indexedValue2.getIndex();
                                    }
                                    copyOnWriteArrayList.remove(index2);
                                    linkedHashMap2.remove(c1910320zhb5.LIZIZ);
                                    C1910320zhb c1910320zhb8 = c1910320zhb5.LIZJ;
                                    if (c1910320zhb8 != null && (list = c1910320zhb8.LIZLLL) != null) {
                                        list.remove(c1910320zhb5);
                                    }
                                    DitoUpdateData ditoUpdateData3 = new DitoUpdateData(strLJIIJ2, "remove", index2, 1);
                                    C1916670zrq c1916670zrq3 = C1916670zrq.LIZ;
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("叶子节点更新信息: ");
                                    sb8.append(ditoUpdateData3);
                                    c1916670zrq3.i("dito_log", StringBuilderCache.release(sb8));
                                    arrayList3.add(ditoUpdateData3);
                                }
                            }
                            DitoViewModel ditoViewModel6 = this.LIZ;
                            DATA_NODE_UPDATE_TYPE_ERROR data_node_update_type_error = DATA_NODE_UPDATE_TYPE_ERROR.LIZ;
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("错误的节点updateType");
                            sb9.append(entry2.getValue().getUpdateType());
                            String strRelease = StringBuilderCache.release(sb9);
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("container_type", strLJIIJ2);
                            pairArr[1] = TuplesKt.to("node_tag", c1910320zhb5.LIZIZ);
                            DitoNode ditoNode2 = c1910320zhb5.LIZ;
                            if (ditoNode2 != null) {
                                subType = ditoNode2.getSubType();
                            } else {
                                subType = null;
                            }
                            pairArr[2] = TuplesKt.to("node_sub_type", subType);
                            DitoNode ditoNode3 = c1910320zhb5.LIZ;
                            if (ditoNode3 != null) {
                                type = ditoNode3.getType();
                            } else {
                                type = null;
                            }
                            pairArr[3] = TuplesKt.to("node_type", type);
                            DitoExtUtilsKt.LJIIJ(ditoViewModel6, data_node_update_type_error, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList3);
        C1916670zrq.LIZ.i("dito_log", "--------------------------------- 处理数据结束 ---------------------------------");
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DitoUpdateData LJIIIZ(List<BaseDitoModel<?>> list, C1910320zhb c1910320zhb, Map<String, C1910320zhb> map, Map<String, ? extends List<String>> map2, Map<String, DitoNode> map3) {
        int i;
        int iIndexOf;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1910320zhb c1910320zhb2 = null;
        C1906230zb0.LIZ(null, new ALambdaS156S0400000_37(objectRef, (Ref.ObjectRef<BaseDitoModel<?>>) this, (C1910310zha) c1910320zhb, (C1910320zhb) list, (List<? extends BaseDitoModel<?>>) 1));
        BaseDitoModel baseDitoModel = (BaseDitoModel) objectRef.element;
        int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends BaseDitoModel>) list, baseDitoModel) + 1;
        map.putAll(C1910340zhd.LIZ(c1910320zhb, map2, map3, null));
        if (baseDitoModel != null) {
            c1910320zhb2 = baseDitoModel.LIZIZ;
        }
        List listLJFF = LJFF(c1910320zhb, true);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listLJFF;
        if (!arrayList2.isEmpty()) {
            if (c1910320zhb2 != null && (iIndexOf = arrayList2.indexOf(c1910320zhb2)) >= 0) {
                i = iIndexOf + 1;
            } else {
                i = 0;
            }
            int size = arrayList2.size();
            while (i < size) {
                BaseDitoModel<?> baseDitoModelLIZLLL = LIZLLL((C1910320zhb) arrayList2.get(i), true);
                if (baseDitoModelLIZLLL != null) {
                    arrayList.add(baseDitoModelLIZLLL);
                }
                i++;
            }
        }
        list.addAll(iIndexOf2, arrayList);
        DitoUpdateData ditoUpdateData = new DitoUpdateData(C1910320zhb.LJIIJ(c1910320zhb), "loadMore", iIndexOf2, arrayList.size());
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("列表加载更多信息: ");
        sb.append(ditoUpdateData);
        c1916670zrq.i("dito_log", StringBuilderCache.release(sb));
        return ditoUpdateData;
    }
}
