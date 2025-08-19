package X;

import android.animation.TimeInterpolator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.1HtB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376141HtB extends AbstractC2376131HtA {
    public ArrayList<AbstractC2376131HtA> c = new ArrayList<>();
    public HashMap<AbstractC2376131HtA, C2376151HtC> d = new HashMap<>();
    public ArrayList<C2376151HtC> e = new ArrayList<>();
    public ArrayList<C2376151HtC> f = new ArrayList<>();
    public boolean g = true;
    public C2376161HtD h = null;
    public boolean i = false;
    public boolean j = false;
    public long k = -1;
    public TimeInterpolator l = null;

    @Override // X.AbstractC2376131HtA
    public final boolean LIZJ() {
        Iterator<C2376151HtC> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().a.LIZJ()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC2376131HtA
    public final synchronized void cancel() {
        ArrayList arrayList;
        this.i = true;
        if (this.j) {
            ArrayList<InterfaceC2376201HtH> arrayList2 = this.a;
            if (arrayList2 != null) {
                arrayList = (ArrayList) arrayList2.clone();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2376201HtH) it.next()).LIZIZ();
                }
            } else {
                arrayList = null;
            }
            if (this.f.size() > 0) {
                Iterator<C2376151HtC> it2 = this.f.iterator();
                while (it2.hasNext()) {
                    it2.next().a.cancel();
                }
            }
            if (arrayList != null) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC2376201HtH) it3.next()).LIZLLL(this);
                }
            }
            this.j = false;
        }
    }

    public final void LJIIZILJ() {
        if (this.g) {
            this.f.clear();
            ArrayList arrayList = new ArrayList();
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                C2376151HtC c2376151HtC = this.e.get(i);
                ArrayList<C2376191HtG> arrayList2 = c2376151HtC.b;
                if (arrayList2 == null || arrayList2.size() == 0) {
                    arrayList.add(c2376151HtC);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            while (arrayList.size() > 0) {
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C2376151HtC c2376151HtC2 = (C2376151HtC) arrayList.get(i2);
                    this.f.add(c2376151HtC2);
                    ArrayList<C2376151HtC> arrayList4 = c2376151HtC2.e;
                    if (arrayList4 != null) {
                        int size3 = arrayList4.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            C2376151HtC c2376151HtC3 = c2376151HtC2.e.get(i3);
                            c2376151HtC3.d.remove(c2376151HtC2);
                            if (c2376151HtC3.d.size() == 0) {
                                arrayList3.add(c2376151HtC3);
                            }
                        }
                    }
                }
                arrayList.clear();
                arrayList.addAll(arrayList3);
                arrayList3.clear();
            }
            this.g = false;
            if (this.f.size() != this.e.size()) {
                throw new IllegalStateException("Circular dependencies cannot exist in AnimatorSet");
            }
            return;
        }
        int size4 = this.e.size();
        for (int i4 = 0; i4 < size4; i4++) {
            C2376151HtC c2376151HtC4 = this.e.get(i4);
            ArrayList<C2376191HtG> arrayList5 = c2376151HtC4.b;
            if (arrayList5 != null && arrayList5.size() > 0) {
                int size5 = c2376151HtC4.b.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    C2376191HtG c2376191HtG = c2376151HtC4.b.get(i5);
                    if (c2376151HtC4.d == null) {
                        c2376151HtC4.d = new ArrayList<>();
                    }
                    if (!c2376151HtC4.d.contains(c2376191HtG.LIZ)) {
                        c2376151HtC4.d.add(c2376191HtG.LIZ);
                    }
                }
            }
            c2376151HtC4.f = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.1HtD] */
    @Override // X.AbstractC2376131HtA
    public final synchronized void LJIIJJI() {
        this.i = false;
        this.j = true;
        Iterator<C2376151HtC> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a.LJII();
        }
        if (this.k >= 0) {
            Iterator<C2376151HtC> it2 = this.e.iterator();
            while (it2.hasNext()) {
                it2.next().a.LJIIIIZZ(this.k);
            }
        }
        if (this.l != null) {
            Iterator<C2376151HtC> it3 = this.e.iterator();
            while (it3.hasNext()) {
                it3.next().a.LJIIIZ(this.l);
            }
        }
        LJIIZILJ();
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            C2376151HtC c2376151HtC = this.f.get(i);
            ArrayList<InterfaceC2376201HtH> arrayList = c2376151HtC.a.a;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it4 = new ArrayList(arrayList).iterator();
                while (it4.hasNext()) {
                    InterfaceC2376201HtH interfaceC2376201HtH = (InterfaceC2376201HtH) it4.next();
                    if ((interfaceC2376201HtH instanceof C2376171HtE) || (interfaceC2376201HtH instanceof C2376161HtD)) {
                        c2376151HtC.a.LJFF(interfaceC2376201HtH);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            final C2376151HtC c2376151HtC2 = this.f.get(i2);
            if (this.h == null) {
                this.h = new InterfaceC2376201HtH(this) { // from class: X.1HtD
                    public final C2376141HtB LIZ;

                    @Override // X.InterfaceC2376201HtH
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC2376201HtH
                    public final void LIZJ(AbstractC2376131HtA abstractC2376131HtA) {
                    }

                    @Override // X.InterfaceC2376201HtH
                    public final void LIZIZ() {
                        ArrayList<InterfaceC2376201HtH> arrayList3;
                        C2376141HtB c2376141HtB = this.LIZIZ;
                        if (!c2376141HtB.i && c2376141HtB.c.size() == 0 && (arrayList3 = this.LIZIZ.a) != null) {
                            int size2 = arrayList3.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                this.LIZIZ.a.get(i3).LIZIZ();
                            }
                        }
                    }

                    @Override // X.InterfaceC2376201HtH
                    public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA) {
                        abstractC2376131HtA.LJFF(this);
                        this.LIZIZ.c.remove(abstractC2376131HtA);
                        this.LIZ.d.get(abstractC2376131HtA).f = true;
                        if (!this.LIZIZ.i) {
                            ArrayList<C2376151HtC> arrayList3 = this.LIZ.f;
                            int size2 = arrayList3.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                if (!arrayList3.get(i3).f) {
                                    return;
                                }
                            }
                            ArrayList<InterfaceC2376201HtH> arrayList4 = this.LIZIZ.a;
                            if (arrayList4 != null) {
                                ArrayList arrayList5 = (ArrayList) arrayList4.clone();
                                int size3 = arrayList5.size();
                                for (int i4 = 0; i4 < size3; i4++) {
                                    ((InterfaceC2376201HtH) arrayList5.get(i4)).LIZLLL(this.LIZ);
                                }
                            }
                            this.LIZ.j = false;
                        }
                    }

                    {
                        this.LIZ = this;
                    }
                };
            }
            ArrayList<C2376191HtG> arrayList3 = c2376151HtC2.b;
            if (arrayList3 != null && arrayList3.size() != 0) {
                int size2 = c2376151HtC2.b.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    C2376191HtG c2376191HtG = c2376151HtC2.b.get(i3);
                    AbstractC2376131HtA abstractC2376131HtA = c2376191HtG.LIZ.a;
                    final int i4 = c2376191HtG.LIZIZ;
                    abstractC2376131HtA.LIZ(new InterfaceC2376201HtH(this, c2376151HtC2, i4) { // from class: X.1HtE
                        public final C2376141HtB LIZ;
                        public final C2376151HtC LIZIZ;
                        public final int LIZJ;

                        @Override // X.InterfaceC2376201HtH
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC2376201HtH
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC2376201HtH
                        public final void LIZJ(AbstractC2376131HtA abstractC2376131HtA2) {
                            if (this.LIZJ == 0) {
                                LJ(abstractC2376131HtA2);
                            }
                        }

                        @Override // X.InterfaceC2376201HtH
                        public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA2) {
                            if (this.LIZJ == 1) {
                                LJ(abstractC2376131HtA2);
                            }
                        }

                        public final void LJ(AbstractC2376131HtA abstractC2376131HtA2) {
                            C2376191HtG c2376191HtG2;
                            if (this.LIZ.i) {
                                return;
                            }
                            int size3 = this.LIZIZ.c.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size3) {
                                    c2376191HtG2 = this.LIZIZ.c.get(i5);
                                    if (c2376191HtG2.LIZIZ == this.LIZJ && c2376191HtG2.LIZ.a == abstractC2376131HtA2) {
                                        abstractC2376131HtA2.LJFF(this);
                                        break;
                                    }
                                    i5++;
                                } else {
                                    c2376191HtG2 = null;
                                    break;
                                }
                            }
                            this.LIZIZ.c.remove(c2376191HtG2);
                            if (this.LIZIZ.c.size() == 0) {
                                this.LIZIZ.a.LJIIJJI();
                                this.LIZ.c.add(this.LIZIZ.a);
                            }
                        }

                        {
                            this.LIZ = this;
                            this.LIZIZ = c2376151HtC2;
                            this.LIZJ = i4;
                        }
                    });
                }
                c2376151HtC2.c = (ArrayList) c2376151HtC2.b.clone();
            } else {
                arrayList2.add(c2376151HtC2);
            }
            c2376151HtC2.a.LIZ(this.h);
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            C2376151HtC c2376151HtC3 = (C2376151HtC) it5.next();
            c2376151HtC3.a.LJIIJJI();
            this.c.add(c2376151HtC3.a);
        }
        ArrayList<InterfaceC2376201HtH> arrayList4 = this.a;
        if (arrayList4 != null) {
            ArrayList arrayList5 = (ArrayList) arrayList4.clone();
            int size3 = arrayList5.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((InterfaceC2376201HtH) arrayList5.get(i5)).LIZJ(this);
            }
        }
        if (this.e.size() == 0) {
            this.j = false;
            ArrayList<InterfaceC2376201HtH> arrayList6 = this.a;
            if (arrayList6 != null) {
                ArrayList arrayList7 = (ArrayList) arrayList6.clone();
                int size4 = arrayList7.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    ((InterfaceC2376201HtH) arrayList7.get(i6)).LIZLLL(this);
                }
            }
        }
    }

    @Override // X.AbstractC2376131HtA
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final C2376141HtB clone() {
        C2376141HtB c2376141HtB = (C2376141HtB) super.clone();
        int size = this.e.size();
        c2376141HtB.g = true;
        c2376141HtB.i = false;
        c2376141HtB.j = false;
        c2376141HtB.c = new ArrayList<>();
        c2376141HtB.d = new HashMap<>();
        c2376141HtB.e = new ArrayList<>(size);
        c2376141HtB.f = new ArrayList<>(size);
        c2376141HtB.h = null;
        for (int i = 0; i < size; i++) {
            C2376151HtC c2376151HtC = this.e.get(i);
            C2376151HtC c2376151HtCClone = c2376151HtC.clone();
            c2376151HtC.g = c2376151HtCClone;
            c2376141HtB.e.add(c2376151HtCClone);
            c2376141HtB.d.put(c2376151HtCClone.a, c2376151HtCClone);
            c2376151HtCClone.b = null;
            c2376151HtCClone.c = null;
            c2376151HtCClone.e = null;
            c2376151HtCClone.d = null;
            ArrayList<InterfaceC2376201HtH> arrayList = c2376151HtCClone.a.a;
            if (arrayList != null) {
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    if (arrayList.get(size2) instanceof C2376161HtD) {
                        arrayList.remove(size2);
                    }
                }
            }
        }
        for (int i2 = 0; i2 < size; i2++) {
            C2376151HtC c2376151HtC2 = this.e.get(i2);
            C2376151HtC c2376151HtC3 = c2376151HtC2.g;
            if (c2376151HtC2.b != null) {
                c2376151HtC3.b = new ArrayList<>(c2376151HtC2.b.size());
                int size3 = c2376151HtC2.b.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    C2376191HtG c2376191HtG = c2376151HtC2.b.get(i3);
                    c2376151HtC3.b.add(new C2376191HtG(c2376191HtG.LIZ.g, c2376191HtG.LIZIZ));
                }
            }
            if (c2376151HtC2.e != null) {
                c2376151HtC3.e = new ArrayList<>(c2376151HtC2.e.size());
                Iterator<C2376151HtC> it = c2376151HtC2.e.iterator();
                while (it.hasNext()) {
                    c2376151HtC3.e.add(it.next().g);
                }
            }
            if (c2376151HtC2.d != null) {
                c2376151HtC3.d = new ArrayList<>(c2376151HtC2.d.size());
                Iterator<C2376151HtC> it2 = c2376151HtC2.d.iterator();
                while (it2.hasNext()) {
                    c2376151HtC3.d.add(it2.next().g);
                }
            }
        }
        for (int i4 = 0; i4 < size; i4++) {
            this.e.get(i4).g = null;
        }
        return c2376141HtB;
    }

    @Override // X.AbstractC2376131HtA
    public final void LJIIIZ(TimeInterpolator timeInterpolator) {
        this.l = timeInterpolator;
    }

    @Override // X.AbstractC2376131HtA
    public final AbstractC2376131HtA LJIIIIZZ(long j) {
        if (j >= 0) {
            this.k = j;
            return this;
        }
        throw new IllegalArgumentException("duration must be a value of zero or greater");
    }

    public final void LJIILL(AbstractC2376131HtA... abstractC2376131HtAArr) {
        C2376181HtF c2376181HtF;
        this.g = true;
        AbstractC2376131HtA abstractC2376131HtA = abstractC2376131HtAArr[0];
        if (abstractC2376131HtA != null) {
            this.g = true;
            c2376181HtF = new C2376181HtF(this, abstractC2376131HtA);
        } else {
            c2376181HtF = null;
        }
        for (int i = 1; i < abstractC2376131HtAArr.length; i++) {
            AbstractC2376131HtA abstractC2376131HtA2 = abstractC2376131HtAArr[i];
            C2376151HtC c2376151HtC = c2376181HtF.LIZIZ.d.get(abstractC2376131HtA2);
            if (c2376151HtC == null) {
                c2376151HtC = new C2376151HtC(abstractC2376131HtA2);
                c2376181HtF.LIZIZ.d.put(abstractC2376131HtA2, c2376151HtC);
                c2376181HtF.LIZIZ.e.add(c2376151HtC);
            }
            C2376151HtC c2376151HtC2 = c2376181HtF.LIZ;
            C2376191HtG c2376191HtG = new C2376191HtG(c2376151HtC2, 0);
            if (c2376151HtC.b == null) {
                c2376151HtC.b = new ArrayList<>();
                c2376151HtC.d = new ArrayList<>();
            }
            c2376151HtC.b.add(c2376191HtG);
            if (!c2376151HtC.d.contains(c2376151HtC2)) {
                c2376151HtC.d.add(c2376151HtC2);
            }
            if (c2376151HtC2.e == null) {
                c2376151HtC2.e = new ArrayList<>();
            }
            c2376151HtC2.e.add(c2376151HtC);
        }
    }
}
