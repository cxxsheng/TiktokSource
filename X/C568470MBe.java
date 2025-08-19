package X;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568470MBe {
    public final ViewGroup LIZ;
    public final InterfaceC568420MAz<InterfaceC568000M9j> LIZIZ;
    public final LifecycleOwner LIZJ;
    public final C568480MBf LIZLLL;
    public ViewGroup LJ;
    public ConstraintLayout LJFF;
    public boolean LJI;

    public C568470MBe(ViewGroup root, InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz, LifecycleOwner lifecycleOwner, Function1<? super C568480MBf, Unit> function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = root;
        this.LIZIZ = interfaceC568420MAz;
        this.LIZJ = lifecycleOwner;
        C568480MBf c568480MBf = new C568480MBf(0);
        this.LIZLLL = c568480MBf;
        function1.invoke(c568480MBf);
        this.LJI = true;
    }
}
