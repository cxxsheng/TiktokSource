package X;

import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.1Hsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375841Hsh implements Iterator {
    public final C2375861Hsj a = new AbstractC2375981Hsv() { // from class: X.1Hsj
        @Override // X.AbstractC2375981Hsv
        public final String LIZJ(int i) {
            if (i == 256) {
                return "JUST_CHILDREN";
            }
            if (i == 512) {
                return "JUST_LEAFNODES";
            }
            if (i == 1024) {
                return "JUST_LEAFNAME";
            }
            if (i != 4096) {
                return null;
            }
            return "OMIT_QUALIFIERS";
        }

        @Override // X.AbstractC2375981Hsv
        public final int LJFF() {
            return 5888;
        }
    };
    public String b;
    public final Iterator c;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("The XMPIterator does not support remove().");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Hsj] */
    public C2375841Hsh(C2375811Hse c2375811Hse) {
        C2375871Hsk c2375871Hsk;
        C2375851Hsi c2375851HsiLIZ = C2375941Hsr.LIZ("http://ns.google.com/photos/1.0/container/", "Container:Directory");
        C2375851Hsi c2375851Hsi = new C2375851Hsi();
        for (int i = 0; i < c2375851HsiLIZ.LIZJ() - 1; i++) {
            c2375851Hsi.LIZ(c2375851HsiLIZ.LIZIZ(i));
        }
        final C2375881Hsl c2375881HslLIZLLL = C2375921Hsp.LIZLLL(c2375811Hse.a, c2375851HsiLIZ, false, null);
        this.b = "http://ns.google.com/photos/1.0/container/";
        final String string = c2375851Hsi.toString();
        if (c2375881HslLIZLLL != null) {
            if (!LIZLLL(256)) {
                c2375871Hsk = new C2375871Hsk(this, c2375881HslLIZLLL, string, 1);
            } else {
                c2375871Hsk = new C2375871Hsk(c2375881HslLIZLLL, string) { // from class: X.1Hst
                    public final String i;
                    public final Iterator j;
                    public int k;

                    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
                    @Override // X.C2375871Hsk, java.util.Iterator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean hasNext() {
                        /*
                            r6 = this;
                            X.19wM r0 = r6.g
                            r5 = 1
                            if (r0 == 0) goto L6
                            return r5
                        L6:
                            X.1Hsh r0 = r6.l
                            r0.getClass()
                            java.util.Iterator r0 = r6.j
                            boolean r0 = r0.hasNext()
                            if (r0 == 0) goto L6b
                            java.util.Iterator r0 = r6.j
                            java.lang.Object r4 = r0.next()
                            X.1Hsl r4 = (X.C2375881Hsl) r4
                            int r0 = r6.k
                            int r0 = r0 + 1
                            r6.k = r0
                            X.1Hsw r0 = r4.LJIIIZ()
                            boolean r0 = r0.LJIIJJI()
                            r3 = 0
                            if (r0 == 0) goto L4a
                            X.1Hsh r1 = r6.l
                            java.lang.String r0 = r4.a
                            r1.b = r0
                        L32:
                            r2 = r3
                        L33:
                            X.1Hsh r0 = r6.l
                            X.1Hsj r1 = r0.a
                            r0 = 512(0x200, float:7.175E-43)
                            boolean r0 = r1.LIZLLL(r0)
                            if (r0 == 0) goto L57
                            boolean r0 = r4.LJIIL()
                            if (r0 == 0) goto L57
                            boolean r0 = r6.hasNext()
                            return r0
                        L4a:
                            X.1Hsl r0 = r4.c
                            if (r0 == 0) goto L32
                            java.lang.String r1 = r6.i
                            int r0 = r6.k
                            java.lang.String r2 = r6.LIZ(r4, r1, r0)
                            goto L33
                        L57:
                            X.1Hsw r0 = r4.LJIIIZ()
                            boolean r0 = r0.LJIIJJI()
                            if (r0 != 0) goto L63
                            java.lang.String r3 = r4.b
                        L63:
                            X.1Ht3 r0 = new X.1Ht3
                            r0.<init>(r4, r2, r3)
                            r6.g = r0
                            return r5
                        L6b:
                            r0 = 0
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2375961Hst.hasNext():boolean");
                    }

                    {
                        super(this.l);
                        if (c2375881HslLIZLLL.LJIIIZ().LJIIJJI()) {
                            this.l.b = c2375881HslLIZLLL.a;
                        }
                        this.i = LIZ(c2375881HslLIZLLL, string, 1);
                        this.j = c2375881HslLIZLLL.LJIILJJIL();
                    }
                };
            }
            this.c = c2375871Hsk;
            return;
        }
        this.c = Collections.EMPTY_LIST.iterator();
    }
}
