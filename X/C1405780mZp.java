package X;

import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405780mZp<T> implements InterfaceC1405840mZv<T> {
    public final InterfaceC1405840mZv<T> LIZ;
    public final InterfaceC1406000maB<T> LIZIZ;
    public final List<T> LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1405710mZi
    public final List<T> getItems() {
        if (!this.LIZLLL) {
            return this.LIZ.getItems();
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC1405710mZi
    public final int size() {
        if (!this.LIZLLL) {
            return this.LIZ.size();
        }
        return ((ArrayList) this.LIZJ).size();
    }

    @Override // X.InterfaceC1405710mZi
    public final T get(int i) {
        if (!this.LIZLLL) {
            return this.LIZ.get(i);
        }
        if (C1406040maF.LIZ(i, this.LIZJ)) {
            return (T) ((ArrayList) this.LIZJ).get(i);
        }
        return null;
    }

    @Override // X.InterfaceC1405710mZi
    public final int indexOf(T t2) {
        if (!this.LIZLLL) {
            return this.LIZ.indexOf(t2);
        }
        return ((ArrayList) this.LIZJ).indexOf(t2);
    }

    public final void LIZJ(DataNodeMutationType dataNodeMutationType) {
        int i = C1405860mZx.LIZ[dataNodeMutationType.ordinal()];
        if (i != 1) {
            if ((i != 2 && i != 3 && i != 4) || !this.LIZLLL) {
                return;
            }
            this.LIZLLL = false;
            ((ArrayList) this.LIZJ).clear();
            return;
        }
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        ((ArrayList) this.LIZJ).clear();
    }

    @Override // X.InterfaceC1405840mZv
    public final void LJIIIIZZ(DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.LIZLLL) {
            this.LIZ.LJIIIIZZ(type);
        }
        this.LIZ.LJIIIIZZ(type);
        if (this.LIZLLL) {
            this.LIZLLL = false;
            ((ArrayList) this.LIZJ).clear();
        }
    }

    @Override // X.InterfaceC1405710mZi
    public final boolean LJIILJJIL(List<? extends T> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return LJIIIZ(dataList, DataNodeMutationType.REMOVE, z);
    }

    public C1405780mZp(InterfaceC1405840mZv<T> innerDataOperator, InterfaceC1406000maB<T> interfaceC1406000maB) {
        Intrinsics.checkNotNullParameter(innerDataOperator, "innerDataOperator");
        this.LIZ = innerDataOperator;
        this.LIZIZ = interfaceC1406000maB;
        this.LIZJ = new ArrayList();
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIIZILJ(T t2, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZJ(type);
        if (!this.LIZLLL) {
            return this.LIZ.LJIIZILJ(t2, type);
        }
        return ((ArrayList) this.LIZJ).remove(t2);
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIILIIL(int i, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZJ(type);
        if (!this.LIZLLL) {
            return this.LIZ.LJIILIIL(i, type);
        }
        if (C1406040maF.LIZ(i, this.LIZJ)) {
            ((ArrayList) this.LIZJ).remove(i);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1405840mZv
    public final void LJIL(List<? extends T> dataList, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        LIZJ(type);
        if (!this.LIZLLL) {
            this.LIZ.LJIL(dataList, type);
            return;
        }
        List<T> list = this.LIZJ;
        ((ArrayList) list).addAll(C1405830mZu.LIZ(this.LIZIZ, list, dataList));
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIIIZ(List<? extends T> dataList, DataNodeMutationType type, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        LIZJ(type);
        if (!this.LIZLLL) {
            return this.LIZ.LJIIIZ(dataList, type, z);
        }
        return ((ArrayList) this.LIZJ).removeAll(dataList);
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIJ(int i, C1402430mUQ c1402430mUQ, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZJ(type);
        if (!this.LIZLLL) {
            return this.LIZ.LJIJ(i, c1402430mUQ, type);
        }
        InterfaceC1406000maB<T> interfaceC1406000maB = this.LIZIZ;
        List<T> curNodeData = this.LIZJ;
        Intrinsics.checkNotNullParameter(curNodeData, "curNodeData");
        if ((interfaceC1406000maB == null || (interfaceC1406000maB.LIZIZ(c1402430mUQ) && !interfaceC1406000maB.LIZ(c1402430mUQ, curNodeData))) && c1402430mUQ != null) {
            if (C1406040maF.LIZ(i, this.LIZJ)) {
                ((ArrayList) this.LIZJ).add(i, c1402430mUQ);
                return true;
            }
            if (i == ((ArrayList) this.LIZJ).size()) {
                ((ArrayList) this.LIZJ).add(c1402430mUQ);
                return true;
            }
            return false;
        }
        return false;
    }
}
