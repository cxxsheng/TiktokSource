package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877880YPf implements InterfaceC877910YPi {
    public final Context LIZ;
    public InterfaceC877910YPi LIZIZ;

    @Override // X.InterfaceC877910YPi
    public final int LIZLLL() {
        InterfaceC877910YPi interfaceC877910YPi = this.LIZIZ;
        Intrinsics.checkNotNull(interfaceC877910YPi);
        return interfaceC877910YPi.LIZLLL();
    }

    @Override // X.InterfaceC877910YPi
    public final int LJ() {
        InterfaceC877910YPi interfaceC877910YPi = this.LIZIZ;
        Intrinsics.checkNotNull(interfaceC877910YPi);
        return interfaceC877910YPi.LJ();
    }

    @Override // X.InterfaceC877910YPi
    public final int getItemHeight() {
        InterfaceC877910YPi interfaceC877910YPi = this.LIZIZ;
        Intrinsics.checkNotNull(interfaceC877910YPi);
        return interfaceC877910YPi.getItemHeight();
    }

    @Override // X.InterfaceC877910YPi
    public final int getItemWidth() {
        InterfaceC877910YPi interfaceC877910YPi = this.LIZIZ;
        Intrinsics.checkNotNull(interfaceC877910YPi);
        return interfaceC877910YPi.getItemWidth();
    }

    @Override // X.InterfaceC877910YPi
    public final RecyclerView.LayoutManager getLayoutManager() {
        InterfaceC877910YPi interfaceC877910YPi = this.LIZIZ;
        Intrinsics.checkNotNull(interfaceC877910YPi);
        return interfaceC877910YPi.getLayoutManager();
    }

    public C877880YPf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
