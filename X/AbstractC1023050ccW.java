package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1023050ccW {
    public long LIZ;
    public long LIZIZ;
    public final ConcurrentHashMap<String, C961200b0l> LIZJ;
    public final ConcurrentHashMap<String, C1023060ccX> LIZLLL;
    public boolean LJ;

    public final void LIZIZ() {
        if (this.LIZ < 0) {
            this.LIZ = System.currentTimeMillis();
        }
    }

    public void LIZJ() {
        if (this.LIZIZ < 0) {
            this.LIZIZ = System.currentTimeMillis();
        }
    }

    public final C961200b0l LJ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.LIZJ.get(event);
    }

    public AbstractC1023050ccW(String pipeLineName) {
        Intrinsics.checkNotNullParameter(pipeLineName, "pipeLineName");
        this.LIZ = -1L;
        this.LIZIZ = -1L;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ccX, java.lang.Object] */
    public final C1023060ccX LIZLLL(final String pipeLineName) {
        Intrinsics.checkNotNullParameter(pipeLineName, "pipeLineName");
        if (pipeLineName.length() != 0 && !this.LIZLLL.containsKey(pipeLineName)) {
            ?? r1 = new AbstractC1023050ccW(pipeLineName, this) { // from class: X.0ccX
                public final AbstractC1023050ccW LJFF;

                @Override // X.AbstractC1023050ccW
                public final void LIZJ() {
                    super.LIZJ();
                    AbstractC1023050ccW abstractC1023050ccW = this.LJFF;
                    if (abstractC1023050ccW.LJ && abstractC1023050ccW.LIZIZ <= 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(abstractC1023050ccW.LIZLLL.values());
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            if (((AbstractC1023050ccW) next).LIZIZ <= 0) {
                                return;
                            }
                        }
                        abstractC1023050ccW.LIZJ();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(pipeLineName);
                    Intrinsics.checkNotNullParameter(pipeLineName, "pipeLineName");
                    Intrinsics.checkNotNullParameter(this, "parent");
                    this.LJFF = this;
                }
            };
            this.LIZLLL.put(pipeLineName, r1);
            return r1;
        }
        return null;
    }

    public final void LIZ(Object obj, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.length() > 0 && !this.LIZJ.containsKey(event)) {
            this.LIZJ.put(event, new C961200b0l(System.currentTimeMillis(), obj));
        }
    }
}
