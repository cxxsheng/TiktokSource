package X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C564810Lym<E> {
    public final Function1<E, Object> LIZ;
    public final CopyOnWriteArrayList<E> LIZIZ;

    public void LIZIZ(List<E> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public C564810Lym() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C564810Lym(Function1<? super E, ? extends Object> function1) {
        this.LIZ = function1;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        new C564820Lyn(new AbstractC564800Lyl<T>() { // from class: X.0Lyk
        }, "flow_none");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(AbstractC564800Lyl<E> op, String source) {
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(source, "source");
        new C564820Lyn(op, source);
        if (op instanceof C564770Lyi) {
            this.LIZIZ.removeAll(((C564770Lyi) op).LIZ);
            return;
        }
        if (op instanceof C564780Lyj) {
            if (this.LIZIZ.size() <= 0) {
                return;
            }
            this.LIZIZ.remove(0);
            return;
        }
        if (op instanceof C564760Lyh) {
            this.LIZIZ.clear();
            return;
        }
        if (!(op instanceof C564830Lyo)) {
            return;
        }
        C564830Lyo c564830Lyo = (C564830Lyo) op;
        LIZIZ(c564830Lyo.LIZ);
        if (!(c564830Lyo instanceof C564850Lyq) && !(c564830Lyo instanceof C564860Lyr)) {
            if (c564830Lyo instanceof C564840Lyp) {
                this.LIZIZ.size();
                C564840Lyp c564840Lyp = (C564840Lyp) op;
                this.LIZIZ.addAll(c564840Lyp.LIZIZ, c564840Lyp.LIZ);
            }
        } else {
            this.LIZIZ.clear();
            this.LIZIZ.addAll(c564830Lyo.LIZ);
        }
        Function1<E, Object> function1 = this.LIZ;
        if (function1 == null) {
            return;
        }
        CopyOnWriteArrayList<E> copyOnWriteArrayList = this.LIZIZ;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            E next = it.next();
            if (hashSet.add(function1.invoke(next))) {
                arrayList.add(next);
            }
        }
        this.LIZIZ.clear();
        this.LIZIZ.addAll(arrayList);
    }
}
