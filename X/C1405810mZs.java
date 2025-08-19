package X;

import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405810mZs<T> implements InterfaceC1405840mZv<T> {
    public final List<T> LIZ;
    public final InterfaceC1406000maB<T> LIZIZ;

    @Override // X.InterfaceC1405710mZi
    public final List<T> getItems() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1405710mZi
    public final int size() {
        return this.LIZ.size();
    }

    @Override // X.InterfaceC1405710mZi
    public final int indexOf(T t2) {
        return this.LIZ.indexOf(t2);
    }

    @Override // X.InterfaceC1405840mZv
    public final void LJIIIIZZ(DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.clear();
    }

    @Override // X.InterfaceC1405710mZi
    public final T get(int i) {
        if (!C1406040maF.LIZ(i, this.LIZ)) {
            return null;
        }
        return this.LIZ.get(i);
    }

    public C1405810mZs(List<T> dataList, InterfaceC1406000maB<T> interfaceC1406000maB) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = dataList;
        this.LIZIZ = interfaceC1406000maB;
    }

    @Override // X.InterfaceC1405710mZi
    public final boolean LJIILJJIL(List<? extends T> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return LJIIIZ(dataList, DataNodeMutationType.REMOVE, z);
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIIZILJ(T t2, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.remove(t2);
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIILIIL(int i, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!C1406040maF.LIZ(i, this.LIZ)) {
            return false;
        }
        this.LIZ.remove(i);
        return true;
    }

    @Override // X.InterfaceC1405840mZv
    public final void LJIL(List<? extends T> dataList, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        List<T> list = this.LIZ;
        list.addAll(C1405830mZu.LIZ(this.LIZIZ, list, dataList));
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIIIZ(List<? extends T> dataList, DataNodeMutationType type, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.removeAll(dataList);
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIJ(int i, C1402430mUQ c1402430mUQ, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1406000maB<T> interfaceC1406000maB = this.LIZIZ;
        List<T> curNodeData = this.LIZ;
        Intrinsics.checkNotNullParameter(curNodeData, "curNodeData");
        if ((interfaceC1406000maB == null || (interfaceC1406000maB.LIZIZ(c1402430mUQ) && !interfaceC1406000maB.LIZ(c1402430mUQ, curNodeData))) && c1402430mUQ != null) {
            if (C1406040maF.LIZ(i, this.LIZ)) {
                this.LIZ.add(i, c1402430mUQ);
                return true;
            }
            if (i == this.LIZ.size()) {
                this.LIZ.add(c1402430mUQ);
                return true;
            }
            return false;
        }
        return false;
    }
}
