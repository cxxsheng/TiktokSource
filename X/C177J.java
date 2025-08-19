package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177J, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C177J extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public final View a;
    public String b;

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
    }

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C177J(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = "";
    }
}
