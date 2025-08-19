package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1041740d6f implements InterfaceC1042970d8e {
    public InterfaceC1041790d6k LIZ;

    public final InterfaceC1041790d6k LJFF() {
        InterfaceC1041790d6k interfaceC1041790d6k = this.LIZ;
        if (interfaceC1041790d6k != null) {
            return interfaceC1041790d6k;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapterContext");
        return null;
    }

    @Override // X.InterfaceC1043320d9D
    public final void LIZLLL(InterfaceC1041790d6k context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC1043320d9D
    public void LJ(InterfaceC1041790d6k context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1042970d8e
    /* renamed from: LIZ */
    public boolean mo16LIZ(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return false;
    }
}
