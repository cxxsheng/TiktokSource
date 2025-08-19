package X;

import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059650dZY implements InterfaceC1059980da5 {
    public final FastSafeIterableMap<Consumer<AbstractC1058070dX0>, Consumer<AbstractC1058070dX0>> LIZ = new FastSafeIterableMap<>();
    public final FastSafeIterableMap<Consumer<AbstractC1056870dV4>, Consumer<AbstractC1056870dV4>> LIZIZ = new FastSafeIterableMap<>();
    public final FastSafeIterableMap<Consumer<AbstractC1058880dYJ>, Consumer<AbstractC1058880dYJ>> LIZJ = new FastSafeIterableMap<>();
    public final List<Consumer<Boolean>> LIZLLL = new ArrayList();

    @Override // X.InterfaceC1059980da5
    public final void LIZ(Consumer<AbstractC1058070dX0> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LIZLLL(observer);
    }

    @Override // X.InterfaceC1059980da5
    public final void LIZIZ(Consumer<AbstractC1056870dV4> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZIZ.LIZLLL(observer);
    }

    @Override // X.InterfaceC1059980da5
    public final void LIZJ(Consumer<AbstractC1058880dYJ> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZJ.LIZLLL(observer);
    }

    @Override // X.InterfaceC1059980da5
    public final void LIZLLL(Consumer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.LIZLLL).remove(observer);
    }

    @Override // X.InterfaceC1059980da5
    public final void LJ(C1424905bA observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.LIZJ.contains(observer)) {
            this.LIZJ.LIZ(observer, observer);
        }
    }

    @Override // X.InterfaceC1059980da5
    public final void LJFF(Consumer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!((ArrayList) this.LIZLLL).contains(observer)) {
            ((ArrayList) this.LIZLLL).add(observer);
        }
    }

    @Override // X.InterfaceC1059980da5
    public final void LJI(Consumer<AbstractC1056870dV4> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.LIZIZ.contains(observer)) {
            this.LIZIZ.LIZ(observer, observer);
        }
    }

    @Override // X.InterfaceC1059980da5
    public final void LJII(Consumer<AbstractC1058070dX0> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.LIZ.contains(observer)) {
            this.LIZ.LIZ(observer, observer);
        }
    }

    public final void LJIIIIZZ(AbstractC1058880dYJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<Map.Entry<Consumer<AbstractC1058880dYJ>, Consumer<AbstractC1058880dYJ>>> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().getValue().accept(event);
        }
    }

    public final void LJIIIZ(AbstractC1058070dX0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<Map.Entry<Consumer<AbstractC1058070dX0>, Consumer<AbstractC1058070dX0>>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().getValue().accept(event);
        }
    }

    public final void LJIIJ(AbstractC1056870dV4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<Map.Entry<Consumer<AbstractC1056870dV4>, Consumer<AbstractC1056870dV4>>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().getValue().accept(event);
        }
    }
}
