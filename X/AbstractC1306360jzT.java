package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1306360jzT extends RecyclerView.ViewHolder implements InterfaceC1306300jzN, InterfaceC1304240jw3 {
    public final InterfaceC1306350jzS a;
    public boolean b;
    public boolean c;

    public abstract void LJJIL();

    @Override // X.InterfaceC1306300jzN
    public void onDetached() {
        this.b = false;
    }

    @Override // X.InterfaceC1306300jzN
    public void LLJILJIL() {
        this.b = true;
        this.c = true;
        if (this.a.isPageVisible()) {
            LJJIL();
        }
    }

    @Override // X.InterfaceC1304240jw3
    public void LJIILJJIL(boolean z) {
        if (this.b && z && this.c) {
            LJJIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1306360jzT(View view, InterfaceC1306350jzS fragmentContext) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.a = fragmentContext;
    }
}
