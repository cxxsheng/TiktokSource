package X;

import android.os.Build;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;

/* renamed from: X.0jCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276170jCm {
    public static C1276170jCm LJFF;
    public final boolean LIZIZ;
    public int LIZLLL;
    public C1234630i7m LJ;
    public final ConcurrentHashMap<Integer, WeakReference<ViewTreeObserver>> LIZ = new ConcurrentHashMap<>();
    public boolean LIZJ = false;

    public static synchronized C1276170jCm LIZJ() {
        if (LJFF == null) {
            LJFF = new C1276170jCm();
        }
        return LJFF;
    }

    public C1276170jCm() {
        this.LIZIZ = false;
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        ArrayList<InterfaceC1276200jCp> arrayList = C1276180jCn.LIZ;
        arrayList.add(new InterfaceC1276200jCp() { // from class: X.0jCs
            @Override // X.InterfaceC1276200jCp
            public final int LIZIZ() {
                return 2;
            }

            @Override // X.InterfaceC1276200jCp
            public final Class LIZJ() {
                return ViewTreeObserver.OnGlobalLayoutListener.class;
            }

            @Override // X.InterfaceC1276200jCp
            public final boolean LIZ(Object obj) {
                return obj instanceof ViewTreeObserver.OnGlobalLayoutListener;
            }

            @Override // X.InterfaceC1276200jCp
            public final void LIZLLL(ViewTreeObserver viewTreeObserver, Object obj) {
                viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) obj);
            }
        });
        arrayList.add(new InterfaceC1276200jCp() { // from class: X.0jCq
            @Override // X.InterfaceC1276200jCp
            public final int LIZIZ() {
                return 16;
            }

            @Override // X.InterfaceC1276200jCp
            public final Class LIZJ() {
                return ViewTreeObserver.OnDrawListener.class;
            }

            @Override // X.InterfaceC1276200jCp
            public final boolean LIZ(Object obj) {
                return obj instanceof ViewTreeObserver.OnDrawListener;
            }

            @Override // X.InterfaceC1276200jCp
            public final void LIZLLL(ViewTreeObserver viewTreeObserver, Object obj) {
                viewTreeObserver.removeOnDrawListener((ViewTreeObserver.OnDrawListener) obj);
            }
        });
        arrayList.add(new InterfaceC1276200jCp() { // from class: X.0jCr
            @Override // X.InterfaceC1276200jCp
            public final int LIZIZ() {
                return 8;
            }

            @Override // X.InterfaceC1276200jCp
            public final Class LIZJ() {
                return ViewTreeObserver.OnPreDrawListener.class;
            }

            @Override // X.InterfaceC1276200jCp
            public final boolean LIZ(Object obj) {
                return obj instanceof ViewTreeObserver.OnPreDrawListener;
            }

            @Override // X.InterfaceC1276200jCp
            public final void LIZLLL(ViewTreeObserver viewTreeObserver, Object obj) {
                viewTreeObserver.removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) obj);
            }
        });
        arrayList.add(new InterfaceC1276200jCp() { // from class: X.0jCt
            @Override // X.InterfaceC1276200jCp
            public final int LIZIZ() {
                return 4;
            }

            @Override // X.InterfaceC1276200jCp
            public final Class LIZJ() {
                return ViewTreeObserver.OnScrollChangedListener.class;
            }

            @Override // X.InterfaceC1276200jCp
            public final boolean LIZ(Object obj) {
                return obj instanceof ViewTreeObserver.OnScrollChangedListener;
            }

            @Override // X.InterfaceC1276200jCp
            public final void LIZLLL(ViewTreeObserver viewTreeObserver, Object obj) {
                viewTreeObserver.removeOnScrollChangedListener((ViewTreeObserver.OnScrollChangedListener) obj);
            }
        });
        this.LIZIZ = true;
    }

    public final void LIZ(ViewTreeObserver viewTreeObserver, Object obj, Class cls) {
        if (!this.LIZIZ || viewTreeObserver == null || obj == null || !C1276180jCn.LIZIZ(cls, obj)) {
            return;
        }
        C1234630i7m c1234630i7m = this.LJ;
        boolean z = false;
        if (c1234630i7m != null) {
            c1234630i7m.LIZ(0, obj);
        }
        if ((this.LIZLLL & C1276180jCn.LIZ(obj)) != 0) {
            z = true;
        }
        if (this.LIZJ && z) {
            this.LIZ.put(Integer.valueOf(System.identityHashCode(obj)), new WeakReference<>(viewTreeObserver));
            if (this.LIZ.size() % 100 == 0 && Build.VERSION.SDK_INT >= 24) {
                this.LIZ.keySet().removeIf(new Predicate() { // from class: X.0jCo
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        ViewTreeObserver viewTreeObserver2;
                        WeakReference<ViewTreeObserver> weakReference = this.LIZ.LIZ.get(obj2);
                        if (weakReference != null && (viewTreeObserver2 = weakReference.get()) != null && viewTreeObserver2.isAlive()) {
                            return false;
                        }
                        return true;
                    }
                });
            }
        }
    }

    public final void LIZIZ(ViewTreeObserver viewTreeObserver, Object obj, Class cls) {
        ViewTreeObserver viewTreeObserver2;
        if (!this.LIZIZ || viewTreeObserver == null || obj == null || !C1276180jCn.LIZIZ(cls, obj)) {
            return;
        }
        C1234630i7m c1234630i7m = this.LJ;
        boolean z = true;
        if (c1234630i7m != null) {
            c1234630i7m.LIZ(1, obj);
        }
        if ((this.LIZLLL & C1276180jCn.LIZ(obj)) == 0) {
            z = false;
        }
        if (this.LIZJ && z) {
            WeakReference<ViewTreeObserver> weakReferenceRemove = this.LIZ.remove(Integer.valueOf(System.identityHashCode(obj)));
            if (weakReferenceRemove != null && (viewTreeObserver2 = weakReferenceRemove.get()) != null && viewTreeObserver2 != viewTreeObserver && viewTreeObserver2.isAlive()) {
                Iterator<InterfaceC1276200jCp> it = C1276180jCn.LIZ.iterator();
                while (it.hasNext()) {
                    InterfaceC1276200jCp next = it.next();
                    if (next.LIZ(obj)) {
                        next.LIZLLL(viewTreeObserver2, obj);
                        return;
                    }
                }
            }
        }
    }
}
