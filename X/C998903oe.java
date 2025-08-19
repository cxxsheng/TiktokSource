package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C998903oe<T> {
    public final List<C999003of<T>> LIZ = new ArrayList();
    public volatile boolean LIZIZ;

    public final List<T> LIZIZ() {
        T t2;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = true;
        synchronized (this) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                C999003of c999003of = (C999003of) it.next();
                if (c999003of.LIZIZ && (t2 = c999003of.LIZJ) != null) {
                    Intrinsics.checkNotNull(t2);
                    arrayList.add(t2);
                } else {
                    arrayList.add(c999003of.LIZ.getItem());
                }
            }
        }
        return arrayList;
    }

    public final void LIZJ() {
        synchronized (this) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                C999003of c999003of = (C999003of) it.next();
                c999003of.LIZIZ = false;
                c999003of.LIZJ = null;
            }
        }
    }

    public final void LIZLLL() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            C999003of c999003of = (C999003of) it.next();
            if (this.LIZIZ) {
                return;
            }
            synchronized (this) {
                c999003of.LIZJ = c999003of.LIZ.getItem();
                c999003of.LIZIZ = true;
            }
        }
    }

    public final void LIZ(final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ((ArrayList) this.LIZ).add(new C999003of(new InterfaceC999203oh<T>() { // from class: X.03og
            @Override // X.InterfaceC999203oh
            public final T getItem() {
                return block.invoke();
            }
        }));
    }
}
