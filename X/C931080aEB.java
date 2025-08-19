package X;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aEB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931080aEB extends RecyclerView.ItemDecoration {
    public final VSProgramViewModel a;
    public InterfaceC931090aEC b;

    public C931080aEB(VSProgramViewModel vSProgramViewModel) {
        this.a = vSProgramViewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        InterfaceC931090aEC interfaceC931090aEC;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        InterfaceC931090aEC interfaceC931090aEC2 = this.b;
        if (interfaceC931090aEC2 != null) {
            interfaceC931090aEC2.LIZIZ(parent);
        }
        VSProgramViewModel vSProgramViewModel = this.a;
        if (vSProgramViewModel != null && vSProgramViewModel.al1() && (interfaceC931090aEC = this.b) != null) {
            interfaceC931090aEC.LIZ(parent);
        }
    }
}
