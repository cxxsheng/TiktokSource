package X;

import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1599010rbU<T> {
    public final InterfaceC1599000rbT<T> LIZ;
    public final C1599020rbV LIZIZ;

    public boolean LIZJ(T t2) {
        return false;
    }

    public abstract Queue<T> LJII();

    public void LJIIIIZZ(T t2) {
    }

    public abstract T LJIIIZ();

    public InterfaceC1599000rbT<T> LJFF() {
        return this.LIZ;
    }

    public InterfaceC1598320raN<T> LJI() {
        return this.LIZIZ;
    }

    public final void LIZLLL() {
        LJII().clear();
    }

    public final void LJIIJ() {
        T tLJIIIZ;
        if (LJFF().LIZ() && (tLJIIIZ = LJIIIZ()) != null) {
            LJFF().LIZIZ(tLJIIIZ);
        }
    }

    public AbstractC1599010rbU(InterfaceC1599000rbT<T> danmakuReceiver) {
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZ = danmakuReceiver;
        this.LIZIZ = new C1599020rbV(this);
    }

    public final void LIZ(T t2) {
        if (LIZJ(t2)) {
            LJIIIIZZ(t2);
        } else {
            LIZIZ(t2, LJI());
        }
    }

    public void LJ(T t2) {
        if (LIZJ(t2)) {
            LJIIIIZZ(t2);
            return;
        }
        if (LJII().size() >= 200) {
            LJII().poll();
        }
        LJII().add(t2);
        LJIIJ();
    }

    public void LIZIZ(T t2, InterfaceC1598320raN<T> notifier) {
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        notifier.LIZ(t2);
    }
}
