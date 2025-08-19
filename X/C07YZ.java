package X;

import com.bytedance.common.utility.collection.WeakContainer;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07YZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07YZ {
    public static final C07YZ LIZ = new C07YZ();
    public static final WeakContainer<InterfaceC902620ZMj> LIZIZ = new WeakContainer<>();
    public static final C902610ZMi LIZJ = new InterfaceC902620ZMj() { // from class: X.0ZMi
        @Override // X.InterfaceC902620ZMj
        public final void LIZ(long j) {
            Iterator<InterfaceC902620ZMj> it = C07YZ.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC902620ZMj next = it.next();
                if (next != null) {
                    next.LIZ(j);
                }
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZIZ(long j) {
            Iterator<InterfaceC902620ZMj> it = C07YZ.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC902620ZMj next = it.next();
                if (next != null) {
                    next.LIZIZ(j);
                }
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZJ(long j) {
            Iterator<InterfaceC902620ZMj> it = C07YZ.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC902620ZMj next = it.next();
                if (next != null) {
                    next.LIZJ(j);
                }
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZLLL(long j) {
            Iterator<InterfaceC902620ZMj> it = C07YZ.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC902620ZMj next = it.next();
                if (next != null) {
                    next.LIZLLL(j);
                }
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJ(long j) {
            Iterator<InterfaceC902620ZMj> it = C07YZ.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC902620ZMj next = it.next();
                if (next != null) {
                    next.LJ(j);
                }
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJFF(long j) {
            Iterator<InterfaceC902620ZMj> it = C07YZ.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC902620ZMj next = it.next();
                if (next != null) {
                    next.LJFF(j);
                }
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJI(long j) {
            Iterator<InterfaceC902620ZMj> it = C07YZ.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC902620ZMj next = it.next();
                if (next != null) {
                    next.LJI(j);
                }
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJII(boolean z) {
            Iterator<InterfaceC902620ZMj> it = C07YZ.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC902620ZMj next = it.next();
                if (next != null) {
                    next.LJII(z);
                }
            }
        }
    };
    public static final WeakContainer<InterfaceC1744306la> LIZLLL = new WeakContainer<>();
    public static final C1744206lZ LJ = new InterfaceC1744306la() { // from class: X.06lZ
        @Override // X.InterfaceC1744306la
        public final void LIZ(long j) {
            Iterator<InterfaceC1744306la> it = C07YZ.LIZLLL.iterator();
            while (it.hasNext()) {
                InterfaceC1744306la next = it.next();
                if (next != null) {
                    next.LIZ(j);
                }
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LIZIZ(long j) {
            Iterator<InterfaceC1744306la> it = C07YZ.LIZLLL.iterator();
            while (it.hasNext()) {
                InterfaceC1744306la next = it.next();
                if (next != null) {
                    next.LIZIZ(j);
                }
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LIZJ(long j) {
            Iterator<InterfaceC1744306la> it = C07YZ.LIZLLL.iterator();
            while (it.hasNext()) {
                InterfaceC1744306la next = it.next();
                if (next != null) {
                    next.LIZJ(j);
                }
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LIZLLL(long j) {
            Iterator<InterfaceC1744306la> it = C07YZ.LIZLLL.iterator();
            while (it.hasNext()) {
                InterfaceC1744306la next = it.next();
                if (next != null) {
                    next.LIZLLL(j);
                }
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LJ(long j) {
            Iterator<InterfaceC1744306la> it = C07YZ.LIZLLL.iterator();
            while (it.hasNext()) {
                InterfaceC1744306la next = it.next();
                if (next != null) {
                    next.LJ(j);
                }
            }
        }
    };

    @JvmStatic
    public static final void LIZ(InterfaceC902620ZMj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ.add(listener);
    }

    @JvmStatic
    public static final void LIZIZ(InterfaceC902620ZMj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ.remove(listener);
    }
}
