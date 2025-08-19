package X;

import android.content.res.Configuration;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lTJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1363300lTJ implements InterfaceC1384620m1h {
    public InterfaceC2193541AmL a;
    public int b = -1;
    public C2194521Anv c;
    public ViewGroup d;

    @Override // X.InterfaceC1384620m1h
    public void LIZJ() {
    }

    public abstract void LJIIZILJ(C2194521Anv c2194521Anv);

    public abstract void LJIJ(C2194521Anv c2194521Anv);

    public abstract ViewGroup LJIJI();

    public void LJIJJ() {
    }

    public void LJIJJLI() {
    }

    @Override // X.InterfaceC1384620m1h
    public void onAttach() {
    }

    @Override // X.InterfaceC1384620m1h
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // X.InterfaceC1384620m1h
    public void onDetach() {
        hide();
    }

    public final boolean LJIILL() {
        int i = this.b;
        if (i == -1 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1384620m1h
    public final void hide() {
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        LJIJJ();
    }

    public final boolean LJIILLIIL() {
        String id;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        if (LJIILL()) {
            C2194521Anv c2194521Anv = this.c;
            String id2 = null;
            if (c2194521Anv != null) {
                id = c2194521Anv.getId();
            } else {
                id = null;
            }
            InterfaceC2193541AmL interfaceC2193541AmL = this.a;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL.getCurrent()) != null) {
                id2 = current.getId();
            }
            if (Intrinsics.areEqual(id, id2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1384620m1h
    public void setPageIndex(int i) {
        this.b = i;
    }

    @Override // X.InterfaceC1384620m1h
    public final void LJIILIIL(InterfaceC2193541AmL playPage) {
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.a = playPage;
    }

    @Override // X.InterfaceC1384620m1h
    public final void LIZIZ(C2194581Ao1 c2194581Ao1) {
        C2194521Anv c2194521Anv;
        ViewGroup viewGroupLJIJI = this.d;
        if (viewGroupLJIJI == null) {
            viewGroupLJIJI = LJIJI();
            this.d = viewGroupLJIJI;
        }
        viewGroupLJIJI.setVisibility(0);
        LJIJJLI();
        if (c2194581Ao1 instanceof C2194521Anv) {
            c2194521Anv = (C2194521Anv) c2194581Ao1;
        } else {
            c2194521Anv = null;
        }
        this.c = c2194521Anv;
        if (LJIILL()) {
            LJIIZILJ(c2194521Anv);
        } else {
            LJIJ(c2194521Anv);
        }
    }
}
