package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1654280t2d implements InterfaceC1653590t1W {
    public final ViewGroup a;

    @Override // X.InterfaceC1653590t1W
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC1653590t1W
    public final View getView() {
        return this.a;
    }

    public C1654280t2d(ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZLLL(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653590t1W
    public final void LJ(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
