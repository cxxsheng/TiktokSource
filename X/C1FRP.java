package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FRP, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FRP extends C1FRO implements C1FRN {
    public List<? extends C1FRO> b;

    @Override // X.C1FRO
    public final void LIZIZ() {
        List<? extends C1FRO> list = this.b;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C1FRO) it.next()).LIZIZ();
            }
        }
    }

    @Override // X.C1FRO
    public final void LIZJ() {
        List<? extends C1FRO> list = this.b;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C1FRO) it.next()).LIZJ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FRP(C1FRN container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.C1FRN
    public final void LIZLLL(C1FRO condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.a.LIZLLL(this);
    }

    @Override // X.C1FRN
    public final void LJIIL(C1FRO condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.a.LJIIL(this);
    }

    @Override // X.C1FRO
    public final void LJ(C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        List<? extends C1FRO> list = this.b;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C1FRO) it.next()).LJ(archContext);
            }
        }
    }
}
