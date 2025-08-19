package X;

import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627760sLr<STATE> implements InterfaceC1627770sLs<STATE> {
    public InterfaceC1627770sLs<STATE> a;

    @Override // X.InterfaceC1627770sLs
    public final Observable<Long> LIZLLL() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LIZLLL();
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJ() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            interfaceC1627770sLs.LJ();
        } else {
            "Implementation of IIconService is not set".toString();
            throw new IllegalStateException("Implementation of IIconService is not set");
        }
    }

    @Override // X.InterfaceC1627790sLu
    public final void LJFF() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            interfaceC1627770sLs.LJFF();
        } else {
            "Implementation of IIconService is not set".toString();
            throw new IllegalStateException("Implementation of IIconService is not set");
        }
    }

    @Override // X.InterfaceC1627770sLs
    public final Long LJI() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LJI();
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final Long LJIILLIIL() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LJIILLIIL();
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIL() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            interfaceC1627770sLs.LJIL();
        } else {
            "Implementation of IIconService is not set".toString();
            throw new IllegalStateException("Implementation of IIconService is not set");
        }
    }

    @Override // X.InterfaceC1627770sLs
    public final Context getContext() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.getContext();
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final STATE getCurrentState() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.getCurrentState();
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final InterfaceC1627490sLQ getCurrentView() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.getCurrentView();
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final ViewModel getDataContext() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.getDataContext();
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final void performClick() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            interfaceC1627770sLs.performClick();
        } else {
            "Implementation of IIconService is not set".toString();
            throw new IllegalStateException("Implementation of IIconService is not set");
        }
    }

    @Override // X.InterfaceC1627790sLu
    public final void showNormalState() {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            interfaceC1627770sLs.showNormalState();
        } else {
            "Implementation of IIconService is not set".toString();
            throw new IllegalStateException("Implementation of IIconService is not set");
        }
    }

    @Override // X.InterfaceC1627770sLs
    public final C1627450sLM LIZJ(int i) {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LIZJ(i);
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJII(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            interfaceC1627770sLs.LJII(state);
        } else {
            "Implementation of IIconService is not set".toString();
            throw new IllegalStateException("Implementation of IIconService is not set");
        }
    }

    @Override // X.InterfaceC1627770sLs
    public final <T extends InterfaceC1627490sLQ> T LJIIIZ(Class<T> templateClass) {
        Intrinsics.checkNotNullParameter(templateClass, "templateClass");
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return (T) interfaceC1627770sLs.LJIIIZ(templateClass);
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final boolean LJIIJJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LJIIJJI(disposable);
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627790sLu
    public final long LJIIZILJ(int i) {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LJIIZILJ(i);
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final boolean LJIJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LJIJI(disposable);
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIJJLI(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            interfaceC1627770sLs.LJIJJLI(txt);
        } else {
            "Implementation of IIconService is not set".toString();
            throw new IllegalStateException("Implementation of IIconService is not set");
        }
    }

    @Override // X.InterfaceC1627790sLu
    public final int LJIILL(int i, long j) {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LJIILL(i, j);
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final ImageView LJIILIIL(float f, float f2, int i) {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            return interfaceC1627770sLs.LJIILIIL(f, f2, i);
        }
        "Implementation of IIconService is not set".toString();
        throw new IllegalStateException("Implementation of IIconService is not set");
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIIJ(long j, Long l, Object obj, Function1 function1) {
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.a;
        if (interfaceC1627770sLs != null) {
            interfaceC1627770sLs.LJIIJ(j, l, obj, function1);
        } else {
            "Implementation of IIconService is not set".toString();
            throw new IllegalStateException("Implementation of IIconService is not set");
        }
    }
}
