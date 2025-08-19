package X;

import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimState;
import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimType;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sHZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1625100sHZ implements InterfaceC1625120sHb {
    public InterfaceC1625120sHb a;

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1624080sFv LIZ() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LIZ();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625150sHe
    public final Observable<CardAnimState> LIZIZ() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LIZIZ();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625140sHd
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final ICardLifecycle$State LJ() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LJ();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625110sHa
    public final boolean LJI() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LJI();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625140sHd
    public final Observable<ICardLifecycle$State> LJIIJ() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LJIIJ();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625160sHf
    public final Observable<AbstractC1625410sI4> LJIIJJI() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LJIIJJI();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1625560sIJ<InterfaceC1625070sHW> LJIILLIIL() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LJIILLIIL();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625170sHg
    public final Observable<AbstractC1625210sHk> LJIJ() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LJIJ();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625110sHa
    public final Collection<InterfaceC1625680sIV> LJIJJ() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LJIJJ();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625110sHa
    public final void dismiss() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.dismiss();
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final DataCenter getDataCenter() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.getDataCenter();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1591810rPs getRoomContext() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.getRoomContext();
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625110sHa
    public final void hide() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.hide();
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final void show() {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.show();
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625150sHe
    public final void LIZLLL(CardAnimType animType) {
        Intrinsics.checkNotNullParameter(animType, "animType");
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LIZLLL(animType);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625140sHd
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final void LJFF(ICardLifecycle$State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LJFF(state);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final void LJIIIIZZ(InterfaceC1625560sIJ<? extends InterfaceC1625070sHW> fight) {
        Intrinsics.checkNotNullParameter(fight, "fight");
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LJIIIIZZ(fight);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625120sHb
    public final void LJIIIZ(CardConstraint newConstraint) {
        Intrinsics.checkNotNullParameter(newConstraint, "newConstraint");
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LJIIIZ(newConstraint);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625150sHe
    public final void LJIIL(CardAnimType animType) {
        Intrinsics.checkNotNullParameter(animType, "animType");
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LJIIL(animType);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final void LJIILJJIL(InterfaceC1625680sIV interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LJIILJJIL(interceptor);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final void LJIILL(InterfaceC1624080sFv anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LJIILL(anim);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625160sHf
    /* renamed from: LJIJI, reason: merged with bridge method [inline-methods] */
    public final void LJIIZILJ(AbstractC1625410sI4 reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LJIIZILJ(reason);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final Disposable LJIJJLI(long j) {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            return interfaceC1625120sHb.LJIJJLI(j);
        }
        "ICardAbility doesn't attach".toString();
        throw new IllegalStateException("ICardAbility doesn't attach");
    }

    @Override // X.InterfaceC1625120sHb
    public final void LJIILIIL(InterfaceC1591810rPs interfaceC1591810rPs, DataCenter dataCenter) {
        InterfaceC1625120sHb interfaceC1625120sHb = this.a;
        if (interfaceC1625120sHb != null) {
            interfaceC1625120sHb.LJIILIIL(interfaceC1591810rPs, dataCenter);
        } else {
            "ICardAbility doesn't attach".toString();
            throw new IllegalStateException("ICardAbility doesn't attach");
        }
    }
}
