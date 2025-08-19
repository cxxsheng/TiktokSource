package X;

import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.1Hsl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375881Hsl implements Comparable {
    public String a;
    public String b;
    public C2375881Hsl c;
    public List d;
    public List e;
    public C2375991Hsw f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    public C2375881Hsl() {
        throw null;
    }

    public C2375881Hsl(String str, String str2, C2375991Hsw c2375991Hsw) {
        this.a = str;
        this.b = str2;
        this.f = c2375991Hsw;
    }

    public final C2375881Hsl LJI(int i) {
        return (C2375881Hsl) LJII().get(i - 1);
    }

    public final List LJII() {
        if (this.d == null) {
            this.d = new ArrayList(0);
        }
        return this.d;
    }

    public final int LJIIIIZZ() {
        List list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final C2375991Hsw LJIIIZ() {
        if (this.f == null) {
            this.f = new C2375991Hsw();
        }
        return this.f;
    }

    public final List LJIIJ() {
        if (this.e == null) {
            this.e = new ArrayList(0);
        }
        return this.e;
    }

    public final C2375881Hsl LJIIJJI(int i) {
        return (C2375881Hsl) LJIIJ().get(i - 1);
    }

    public final boolean LJIIL() {
        List list = this.d;
        return list != null && list.size() > 0;
    }

    public final boolean LJIILIIL() {
        List list = this.e;
        return list != null && list.size() > 0;
    }

    public final Iterator LJIILJJIL() {
        return this.d != null ? LJII().iterator() : Collections.EMPTY_LIST.listIterator();
    }

    public final Iterator LJIILL() {
        if (this.e == null) {
            return Collections.EMPTY_LIST.iterator();
        }
        final Iterator it = LJIIJ().iterator();
        return new Iterator() { // from class: X.0FyJ
            @Override // java.util.Iterator
            public final boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                return it.next();
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException("remove() is not allowed due to the internal contraints");
            }
        };
    }

    public final Object clone() {
        C2375991Hsw c2375991Hsw;
        try {
            c2375991Hsw = new C2375991Hsw(LJIIIZ().LIZ);
        } catch (XMPException unused) {
            c2375991Hsw = new C2375991Hsw();
        }
        C2375881Hsl c2375881Hsl = new C2375881Hsl(this.a, this.b, c2375991Hsw);
        try {
            Iterator itLJIILJJIL = LJIILJJIL();
            while (itLJIILJJIL.hasNext()) {
                c2375881Hsl.LIZJ((C2375881Hsl) ((C2375881Hsl) itLJIILJJIL.next()).clone());
            }
            Iterator itLJIILL = LJIILL();
            while (itLJIILL.hasNext()) {
                c2375881Hsl.LIZLLL((C2375881Hsl) ((C2375881Hsl) itLJIILL.next()).clone());
            }
        } catch (XMPException unused2) {
        }
        return c2375881Hsl;
    }

    public final void LJIIZILJ() {
        int size;
        if (LJIILIIL()) {
            List listLJIIJ = LJIIJ();
            List list = this.e;
            if (list != null) {
                size = ((ArrayList) list).size();
            } else {
                size = 0;
            }
            C2375881Hsl[] c2375881HslArr = (C2375881Hsl[]) listLJIIJ.toArray(new C2375881Hsl[size]);
            int i = 0;
            while (c2375881HslArr.length > i && ("xml:lang".equals(c2375881HslArr[i].a) || "rdf:type".equals(c2375881HslArr[i].a))) {
                c2375881HslArr[i].LJIIZILJ();
                i++;
            }
            Arrays.sort(c2375881HslArr, i, c2375881HslArr.length);
            ListIterator listIterator = ((ArrayList) this.e).listIterator();
            for (int i2 = 0; i2 < c2375881HslArr.length; i2++) {
                listIterator.next();
                listIterator.set(c2375881HslArr[i2]);
                c2375881HslArr[i2].LJIIZILJ();
            }
        }
        if (LJIIL()) {
            if (!LJIIIZ().LJIIIIZZ()) {
                Collections.sort(this.d);
            }
            Iterator itLJIILJJIL = LJIILJJIL();
            while (itLJIILJJIL.hasNext()) {
                ((C2375881Hsl) itLJIILJJIL.next()).LJIIZILJ();
            }
        }
    }

    public final void LIZJ(C2375881Hsl c2375881Hsl) throws XMPException {
        LJ(c2375881Hsl.a);
        c2375881Hsl.c = this;
        LJII().add(c2375881Hsl);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        if (LJIIIZ().LJIIJJI()) {
            return this.b.compareTo(((C2375881Hsl) obj).b);
        }
        return this.a.compareTo(((C2375881Hsl) obj).a);
    }

    public final void LJ(String str) throws XMPException {
        if (!"[]".equals(str) && LJFF(str, LJII()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Duplicate property or field node '");
            sb.append(str);
            sb.append("'");
            throw new XMPException(StringBuilderCache.release(sb), 203);
        }
    }

    public final void LJIILLIIL(C2375881Hsl c2375881Hsl) {
        C2375991Hsw c2375991HswLJIIIZ = LJIIIZ();
        if ("xml:lang".equals(c2375881Hsl.a)) {
            c2375991HswLJIIIZ.LJI(64, false);
        } else if ("rdf:type".equals(c2375881Hsl.a)) {
            c2375991HswLJIIIZ.LJI(128, false);
        }
        LJIIJ().remove(c2375881Hsl);
        if (((ArrayList) this.e).isEmpty()) {
            c2375991HswLJIIIZ.LJI(16, false);
            this.e = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(C2375881Hsl c2375881Hsl) throws XMPException {
        List listLJIIJ;
        int iLJII;
        String str = c2375881Hsl.a;
        if (!"[]".equals(str) && LJFF(str, this.e) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Duplicate '");
            sb.append(str);
            sb.append("' qualifier");
            throw new XMPException(StringBuilderCache.release(sb), 203);
        }
        c2375881Hsl.c = this;
        c2375881Hsl.LJIIIZ().LJI(32, true);
        LJIIIZ().LJI(16, true);
        if ("xml:lang".equals(c2375881Hsl.a)) {
            this.f.LJI(64, true);
            iLJII = 0;
            listLJIIJ = LJIIJ();
        } else if ("rdf:type".equals(c2375881Hsl.a)) {
            this.f.LJI(128, true);
            List listLJIIJ2 = LJIIJ();
            iLJII = this.f.LJII();
            listLJIIJ = listLJIIJ2;
        } else {
            LJIIJ().add(c2375881Hsl);
            return;
        }
        listLJIIJ.add(iLJII, c2375881Hsl);
    }

    public static C2375881Hsl LJFF(String str, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2375881Hsl c2375881Hsl = (C2375881Hsl) it.next();
                if (c2375881Hsl.a.equals(str)) {
                    return c2375881Hsl;
                }
            }
            return null;
        }
        return null;
    }

    public final void LIZIZ(int i, C2375881Hsl c2375881Hsl) throws XMPException {
        LJ(c2375881Hsl.a);
        c2375881Hsl.c = this;
        LJII().add(i - 1, c2375881Hsl);
    }
}
