package X;

import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.bytedance.ies.ezdatanode.node.BaseDataNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1405750mZm<T> implements InterfaceC1405840mZv<T> {
    public final List<T> LIZ;
    public final List<BaseDataNode<T>> LIZIZ;
    public final Map<String, List<T>> LIZJ;
    public final InterfaceC1406000maB<T> LIZLLL;
    public InterfaceC1406020maD LJ;

    @Override // X.InterfaceC1405710mZi
    public final int size() {
        return this.LIZ.size();
    }

    public void LJFF() {
        this.LIZ.clear();
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            List<T> listEmptyList = this.LIZJ.get(((BaseDataNode) it.next()).LJJIIJZLJL());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.LIZ.addAll(C1405830mZu.LIZ(this.LIZLLL, this.LIZ, listEmptyList));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    @Override // X.InterfaceC1405710mZi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.util.List<T> getItems() {
        /*
            r2 = this;
            monitor-enter(r2)
            X.0maD r0 = r2.LJ     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto Ld
            boolean r1 = r0.LJI()     // Catch: java.lang.Throwable -> L1e
            r0 = 1
            if (r1 != r0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L1a
            r2.LJFF()     // Catch: java.lang.Throwable -> L1e
            X.0maD r0 = r2.LJ     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L1a
            r0.LJIJI()     // Catch: java.lang.Throwable -> L1e
        L1a:
            java.util.List<T> r0 = r2.LIZ     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r2)
            return r0
        L1e:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1405750mZm.getItems():java.util.List");
    }

    @Override // X.InterfaceC1405710mZi
    public final int indexOf(T t2) {
        return this.LIZ.indexOf(t2);
    }

    @Override // X.InterfaceC1405840mZv
    public final void LJIIIIZZ(DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((BaseDataNode) it.next()).LJJI(C1405890ma0.LIZIZ(type));
        }
    }

    @Override // X.InterfaceC1405710mZi
    public final T get(int i) {
        if (!C1406040maF.LIZ(i, this.LIZ)) {
            return null;
        }
        return this.LIZ.get(i);
    }

    public final Pair<BaseDataNode<T>, Integer> LIZJ(T t2) {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            BaseDataNode baseDataNode = (BaseDataNode) it.next();
            int iIndexOf = baseDataNode.indexOf(t2);
            if (iIndexOf >= 0) {
                return new Pair<>(baseDataNode, Integer.valueOf(iIndexOf));
            }
        }
        return null;
    }

    @Override // X.InterfaceC1405710mZi
    public final boolean LJIILJJIL(List<? extends T> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return LJIIIZ(dataList, DataNodeMutationType.REMOVE, z);
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIILIIL(int i, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        T t2 = get(i);
        if (t2 == null) {
            return false;
        }
        return LJIIZILJ(t2, type);
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIIZILJ(T t2, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            BaseDataNode baseDataNode = (BaseDataNode) it.next();
            int iIndexOf = baseDataNode.indexOf(t2);
            if (iIndexOf >= 0) {
                arrayList.add(new Pair(baseDataNode, Integer.valueOf(iIndexOf)));
            }
        }
        boolean z = false;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            loop1: while (true) {
                z = false;
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    BaseDataNode baseDataNode2 = (BaseDataNode) pair.getFirst();
                    int iIntValue = ((Number) pair.getSecond()).intValue();
                    DataNodeMutationType type2 = C1405890ma0.LIZIZ(type);
                    baseDataNode2.getClass();
                    Intrinsics.checkNotNullParameter(type2, "type");
                    if (baseDataNode2.LJJ()) {
                        C1405740mZl c1405740mZl = baseDataNode2.LJFF;
                        if (c1405740mZl == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
                            c1405740mZl = null;
                        }
                        if (c1405740mZl.LJIILIIL(iIntValue, type2)) {
                            continue;
                            z = true;
                        }
                    }
                    if (z) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1405840mZv
    public final void LJIL(List<? extends T> dataList, DataNodeMutationType type) {
        BaseDataNode baseDataNode;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) this.LIZ);
        if (objLastOrNull != null) {
            Pair pairLIZJ = LIZJ(objLastOrNull);
            if (pairLIZJ == null || (baseDataNode = (BaseDataNode) pairLIZJ.getFirst()) == null) {
                return;
            }
        } else {
            baseDataNode = (BaseDataNode) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ);
            if (baseDataNode == null) {
                return;
            }
        }
        DataNodeMutationType type2 = C1405890ma0.LIZIZ(type);
        Intrinsics.checkNotNullParameter(type2, "type");
        if (baseDataNode.LJJ()) {
            C1405740mZl c1405740mZl = baseDataNode.LJFF;
            if (c1405740mZl == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
                c1405740mZl = null;
            }
            c1405740mZl.LJIL(dataList, type2);
        }
    }

    @Override // X.InterfaceC1405840mZv
    public boolean LJIIIZ(List<? extends T> dataList, DataNodeMutationType type, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<T> it = this.LIZIZ.iterator();
        boolean zLJIIIZ = false;
        while (it.hasNext()) {
            zLJIIIZ = ((BaseDataNode) it.next()).LJIIIZ(dataList, type, z);
        }
        LJFF();
        return zLJIIIZ;
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIJ(int i, C1402430mUQ c1402430mUQ, DataNodeMutationType type) {
        Pair<BaseDataNode<T>, Integer> pair;
        Intrinsics.checkNotNullParameter(type, "type");
        T t2 = get(i);
        if (t2 == null || (pair = LIZJ(t2)) == null) {
            if (i < 0) {
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) this.LIZIZ);
                if (objFirstOrNull == null) {
                    return false;
                }
                pair = new Pair<>(objFirstOrNull, 0);
            } else {
                BaseDataNode baseDataNode = (BaseDataNode) CollectionsKt___CollectionsKt.lastOrNull((List) this.LIZIZ);
                if (baseDataNode == null) {
                    return false;
                }
                pair = new Pair<>(baseDataNode, Integer.valueOf(baseDataNode.size()));
            }
        }
        return pair.getFirst().LJJIIZI(pair.getSecond().intValue(), c1402430mUQ, C1405890ma0.LIZIZ(type));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1405750mZm(List<T> dataList, List<? extends BaseDataNode<T>> dataNodeList, Map<String, List<T>> subNodeDataMap, InterfaceC1406000maB<T> interfaceC1406000maB) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(dataNodeList, "dataNodeList");
        Intrinsics.checkNotNullParameter(subNodeDataMap, "subNodeDataMap");
        this.LIZ = dataList;
        this.LIZIZ = dataNodeList;
        this.LIZJ = subNodeDataMap;
        this.LIZLLL = interfaceC1406000maB;
    }
}
