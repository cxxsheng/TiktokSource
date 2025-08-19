package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC986720bfv implements InterfaceC986800bg3 {
    public View a;
    public boolean b;

    public abstract void LJFF(InterfaceC986780bg1 interfaceC986780bg1);

    public abstract void LJI();

    public final View LIZLLL() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    @Override // X.InterfaceC986800bg3
    public final void unbind() {
        if (this.b) {
            LJI();
            this.b = false;
        }
    }

    @Override // X.InterfaceC986800bg3
    public final void LIZIZ(InterfaceC986780bg1 interfaceC986780bg1, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        LJFF(interfaceC986780bg1);
        this.b = true;
    }
}
