package X;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* renamed from: X.0tDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661300tDx extends ViewModel {
    public static final C1662180tFN e = new C1662180tFN();
    public final List<InterfaceC20181013r3> a = new ArrayList();
    public InterfaceC1662150tFK b;
    public final C1657820t8L<Unit> c;
    public final C1657820t8L d;

    public C1661300tDx() {
        C1657820t8L<Unit> c1657820t8L = new C1657820t8L<>();
        this.c = c1657820t8L;
        this.d = c1657820t8L;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C1664120tIV.LIZIZ.LIZJ("horizon_kit", "HorizonPlayerManagerViewModel onCleared  destroy() ");
        InterfaceC1662150tFK interfaceC1662150tFK = this.b;
        if (interfaceC1662150tFK != null) {
            interfaceC1662150tFK.destroy();
        }
    }
}
