package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210137174y extends AbstractC1487160oh5<C0C3F> {
    public final boolean LJIIJ() {
        return ((C0C3F) this.a).LJIJI();
    }

    public final int LJIIJJI() {
        return ((C0C3F) this.a).LJJIJIIJI();
    }

    public final Observable<Boolean> LJIILIIL() {
        Observable<Boolean> observableLJIIZILJ = ((C0C3F) this.a).LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(observableLJIIZILJ, "onTicketUpdate(...)");
        return observableLJIIZILJ;
    }

    public final boolean LJIILL() {
        return ((C0C3F) this.a).isRtcEngineOn();
    }

    public final int LJIILLIIL() {
        return ((C0C3F) this.a).LJJIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210137174y(C0C3F instance) {
        super(instance);
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1750] */
    public final void LJIIZILJ(final AnonymousClass1753 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((C0C3F) this.a).LJIILL(new InterfaceC311580C3d() { // from class: X.1750
            @Override // X.InterfaceC311580C3d
            public final void onSuccess() {
                callback.onSuccess();
                ((C0C3F) this.a).LJIILL(null);
            }

            @Override // X.InterfaceC311580C3d
            public final void onFailed(int i) {
                callback.onFailed(i);
                ((C0C3F) this.a).LJIILL(null);
            }
        });
        C0C3F c0c3f = (C0C3F) this.a;
        if (c0c3f != null) {
            c0c3f.LJJZZIII();
        }
    }
}
