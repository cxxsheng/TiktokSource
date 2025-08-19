package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.159O, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C159O implements InterfaceC1866290yYa, C159P {
    public final /* synthetic */ C159P LIZ;
    public final C159P LIZIZ;

    @Override // X.InterfaceC1866290yYa, X.C159P
    public final void LIZIZ(int i) {
        this.LIZ.LIZIZ(i);
    }

    @Override // X.InterfaceC1866290yYa, X.C159P
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1866290yYa, X.C159P
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // X.InterfaceC1866290yYa, X.C159P
    public final void LJFF(Context context, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJFF(context, recyclerView);
    }

    @Override // X.InterfaceC1866290yYa, X.C159P
    public final void LJIIIIZZ(RecyclerView recyclerView) {
        this.LIZ.LJIIIIZZ(recyclerView);
    }

    @Override // X.InterfaceC1866290yYa, X.C159P
    public final void notifyDataSetChanged() {
        this.LIZ.notifyDataSetChanged();
    }

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZIZ;
    }

    public C159O(C159P c159p) {
        this.LIZ = c159p;
        this.LIZIZ = c159p;
    }
}
