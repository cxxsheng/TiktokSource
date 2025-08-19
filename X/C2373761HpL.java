package X;

import com.android.dex.util.ExceptionWithContext;
import com.android.dx.dex.file.ItemType;
import com.android.dx.dex.file.MixedItemSection;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1HpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373761HpL extends AbstractC2374601Hqh implements Comparable<C2373761HpL> {
    public final C2373061HoD b;
    public final C2373321Hod c;

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return toHuman();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(C2373761HpL.class.getName());
        sb.append('{');
        sb.append(C2374501HqX.LIZJ(this.a));
        sb.append(' ');
        sb.append(this.b);
        if (this.c != null) {
            sb.append(' ');
            sb.append(this.c);
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2373761HpL c2373761HpL) {
        return compareTo(c2373761HpL.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2373761HpL) || compareTo(((C2373761HpL) obj).b) != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Hod] */
    public C2373761HpL(final C2373061HoD c2373061HoD, int i, final C2373171HoO c2373171HoO, final C2374481HqV c2374481HqV) {
        final boolean z;
        super(i);
        if (c2373061HoD != null) {
            this.b = c2373061HoD;
            if (c2373171HoO == null) {
                this.c = null;
                return;
            }
            if ((i & 8) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.c = new AbstractC2373921Hpb(c2373061HoD, c2373171HoO, z, c2374481HqV) { // from class: X.1Hod
                public final C2373061HoD e;
                public final C2373171HoO f;
                public C2373311Hoc g;
                public final boolean h;
                public final InterfaceC2373251HoW i;
                public C2373331Hoe j;

                @Override // X.AbstractC2374541Hqb
                public final ItemType LIZJ() {
                    return ItemType.TYPE_CODE_ITEM;
                }

                public final String LJIIL() {
                    return toHuman();
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CodeItem{");
                    sb.append(LJIIL());
                    sb.append("}");
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC2374541Hqb
                public final void LIZIZ(C2373841HpT c2373841HpT) {
                    MixedItemSection mixedItemSection = c2373841HpT.LJIILJJIL;
                    C2373871HpW c2373871HpW = c2373841HpT.LJI;
                    C2373171HoO c2373171HoO2 = this.f;
                    boolean z2 = true;
                    if (c2373171HoO2.LIZ != 1 && c2373171HoO2.LIZIZ.LIZLLL) {
                        C2373331Hoe c2373331Hoe = new C2373331Hoe(c2373171HoO2, this.h, this.e);
                        this.j = c2373331Hoe;
                        mixedItemSection.LJIIJ(c2373331Hoe);
                    } else {
                        c2373171HoO2.LIZIZ.getClass();
                    }
                    C2373131HoK c2373131HoK = ((C2373211HoS) this.f.LIZJ).LIZ.LIZ;
                    int length = c2373131HoK.b.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (((C2372961Ho3) c2373131HoK.LJII(i2).LIZIZ.LJI(r1.b.length - 1).LIZJ()).b.length != 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    if (z2) {
                        C2373211HoS c2373211HoS = (C2373211HoS) this.f.LIZJ;
                        c2373211HoS.getClass();
                        HashSet hashSet = new HashSet(20);
                        C2373131HoK c2373131HoK2 = c2373211HoS.LIZ.LIZ;
                        int length2 = c2373131HoK2.b.length;
                        for (int i3 = 0; i3 < length2; i3++) {
                            InterfaceC2373251HoW interfaceC2373251HoWLIZJ = c2373131HoK2.LJII(i3).LIZIZ.LJI(r1.b.length - 1).LIZJ();
                            int length3 = ((C2372961Ho3) interfaceC2373251HoWLIZJ).b.length;
                            for (int i4 = 0; i4 < length3; i4++) {
                                hashSet.add(interfaceC2373251HoWLIZJ.getType(i4));
                            }
                        }
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            c2373871HpW.LJIILJJIL((C2372761Hnj) it.next());
                        }
                        this.g = new C2373311Hoc(this.f);
                    }
                    C2373181HoP c2373181HoP = this.f.LIZIZ;
                    c2373181HoP.getClass();
                    HashSet hashSet2 = new HashSet(20);
                    Iterator<AbstractC2373351Hog> it2 = c2373181HoP.LIZJ.iterator();
                    while (it2.hasNext()) {
                        AbstractC2373351Hog next = it2.next();
                        if (next instanceof C2373361Hoh) {
                            hashSet2.add(((C2373361Hoh) next).LJ);
                        } else if (next instanceof C2373371Hoi) {
                            C2373371Hoi c2373371Hoi = (C2373371Hoi) next;
                            int i5 = 0;
                            while (true) {
                                AbstractC2372861Hnt[] abstractC2372861HntArr = c2373371Hoi.LJ;
                                if (i5 < abstractC2372861HntArr.length) {
                                    hashSet2.add(abstractC2372861HntArr[i5]);
                                    i5++;
                                }
                            }
                        } else if (next instanceof C2372941Ho1) {
                            C2372931Ho0 c2372931Ho0 = ((C2372941Ho1) next).LJ;
                            int iLJFF = c2372931Ho0.LJFF();
                            for (int i6 = 0; i6 < iLJFF; i6++) {
                                if (c2372931Ho0.LIZLLL(i6) != null) {
                                    throw null;
                                }
                            }
                        } else if ((next instanceof C2372951Ho2) && ((C2372951Ho2) next).LJ != null) {
                            throw null;
                        }
                    }
                    Iterator it3 = hashSet2.iterator();
                    while (it3.hasNext()) {
                        c2373841HpT.LIZ((AbstractC2372861Hnt) it3.next());
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:83:0x0011, code lost:
                
                    continue;
                 */
                /* JADX WARN: Type inference failed for: r8v0, types: [X.1HpS] */
                @Override // X.AbstractC2373921Hpb
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJIIIZ(X.AbstractC2373941Hpd r12, int r13) {
                    /*
                        Method dump skipped, instructions count: 381
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2373321Hod.LJIIIZ(X.1Hpd, int):void");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC2373921Hpb
                public final void LJIIJJI(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) throws IOException {
                    int length;
                    int iLJI;
                    String string;
                    boolean zLIZLLL = c2373391Hok.LIZLLL();
                    C2373171HoO c2373171HoO2 = this.f;
                    c2373171HoO2.LIZ();
                    int i2 = c2373171HoO2.LJI.c;
                    C2373171HoO c2373171HoO3 = this.f;
                    c2373171HoO3.LIZ();
                    C2373341Hof c2373341Hof = c2373171HoO3.LJI;
                    int length2 = c2373341Hof.b.length;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        boolean z2 = true;
                        if (i3 < length2) {
                            AbstractC2373351Hog abstractC2373351Hog = (AbstractC2373351Hog) c2373341Hof.LIZLLL(i3);
                            if (abstractC2373351Hog instanceof C2373361Hoh) {
                                AbstractC2372861Hnt abstractC2372861Hnt = ((C2373361Hoh) abstractC2373351Hog).LJ;
                                if (abstractC2372861Hnt instanceof AbstractC2372791Hnm) {
                                    AbstractC2372791Hnm abstractC2372791Hnm = (AbstractC2372791Hnm) abstractC2372861Hnt;
                                    if (abstractC2373351Hog.LIZIZ.LIZIZ != 113) {
                                        z2 = false;
                                    }
                                    int iLJFF = abstractC2372791Hnm.LJFF(z2);
                                    if (iLJFF > i4) {
                                        i4 = iLJFF;
                                    }
                                } else if (abstractC2372861Hnt instanceof C2373481Hot) {
                                    abstractC2372861Hnt.getClass();
                                    throw null;
                                }
                            } else if (abstractC2373351Hog instanceof C2373371Hoi) {
                                if (abstractC2373351Hog.LIZIZ.LIZIZ != 250) {
                                    throw new RuntimeException("Expecting invoke-polymorphic");
                                }
                                ((C2373371Hoi) abstractC2373351Hog).LJ[1].getClass();
                                throw null;
                            }
                            i3++;
                        } else {
                            int iLJFF2 = LJFF(this.h);
                            C2373171HoO c2373171HoO4 = this.f;
                            c2373171HoO4.LIZ();
                            int iLJI2 = c2373171HoO4.LJI.LJI();
                            if ((iLJI2 & 1) == 0) {
                                z2 = false;
                            }
                            C2373311Hoc c2373311Hoc = this.g;
                            if (c2373311Hoc == null) {
                                length = 0;
                            } else {
                                c2373311Hoc.LIZIZ();
                                length = c2373311Hoc.LIZIZ.b.length;
                            }
                            C2373331Hoe c2373331Hoe = this.j;
                            if (c2373331Hoe == null) {
                                iLJI = 0;
                            } else {
                                iLJI = c2373331Hoe.LJI();
                            }
                            if (zLIZLLL) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(LJII());
                                sb.append(' ');
                                sb.append(toHuman());
                                c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("  registers_size: ");
                                sb2.append(C2374501HqX.LIZJ(i2));
                                c2373391Hok.LIZIZ(2, StringBuilderCache.release(sb2));
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("  ins_size:       ");
                                sb3.append(C2374501HqX.LIZJ(iLJFF2));
                                c2373391Hok.LIZIZ(2, StringBuilderCache.release(sb3));
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("  outs_size:      ");
                                sb4.append(C2374501HqX.LIZJ(i4));
                                c2373391Hok.LIZIZ(2, StringBuilderCache.release(sb4));
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("  tries_size:     ");
                                sb5.append(C2374501HqX.LIZJ(length));
                                c2373391Hok.LIZIZ(2, StringBuilderCache.release(sb5));
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("  debug_off:      ");
                                sb6.append(C2374501HqX.LJ(iLJI));
                                c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb6));
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("  insns_size:     ");
                                sb7.append(C2374501HqX.LJ(iLJI2));
                                c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb7));
                                if (((C2372961Ho3) this.i).b.length != 0) {
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("  throws ");
                                    InterfaceC2373251HoW interfaceC2373251HoW = this.i;
                                    int length3 = ((C2372961Ho3) interfaceC2373251HoW).b.length;
                                    if (length3 == 0) {
                                        string = "<empty>";
                                    } else {
                                        StringBuilder sb9 = new StringBuilder(100);
                                        int i5 = 0;
                                        while (true) {
                                            sb9.append(interfaceC2373251HoW.getType(i5).toHuman());
                                            i5++;
                                            if (i5 >= length3) {
                                                break;
                                            } else if (i5 != 0) {
                                                sb9.append(", ");
                                            }
                                        }
                                        string = sb9.toString();
                                    }
                                    sb8.append(string);
                                    c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb8));
                                }
                            }
                            c2373391Hok.LJIIJJI(i2);
                            c2373391Hok.LJIIJJI(iLJFF2);
                            c2373391Hok.LJIIJJI(i4);
                            c2373391Hok.LJIIJJI(length);
                            c2373391Hok.LJIIJ(iLJI);
                            c2373391Hok.LJIIJ(iLJI2);
                            C2373171HoO c2373171HoO5 = this.f;
                            c2373171HoO5.LIZ();
                            try {
                                c2373171HoO5.LJI.LJII(c2373391Hok);
                                if (this.g != null) {
                                    if (z2) {
                                        if (zLIZLLL) {
                                            c2373391Hok.LIZIZ(2, "  padding: 0");
                                        }
                                        c2373391Hok.LJIIJJI(0);
                                    }
                                    C2373311Hoc c2373311Hoc2 = this.g;
                                    c2373311Hoc2.LIZIZ();
                                    if (c2373391Hok.LIZLLL()) {
                                        c2373311Hoc2.LIZIZ();
                                        int length4 = c2373311Hoc2.LIZIZ.b.length;
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append("  ");
                                        sb10.append("  ");
                                        String strRelease = StringBuilderCache.release(sb10);
                                        StringBuilder sb11 = StringBuilderCache.get();
                                        sb11.append("  ");
                                        sb11.append("tries:");
                                        c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb11));
                                        for (int i6 = 0; i6 < length4; i6++) {
                                            C2373091HoG c2373091HoG = (C2373091HoG) c2373311Hoc2.LIZIZ.LIZLLL(i6);
                                            C2373111HoI c2373111HoI = c2373091HoG.c;
                                            StringBuilder sb12 = StringBuilderCache.get();
                                            sb12.append(strRelease);
                                            sb12.append("try ");
                                            sb12.append(C2374501HqX.LIZLLL(c2373091HoG.a));
                                            sb12.append("..");
                                            sb12.append(C2374501HqX.LIZLLL(c2373091HoG.b));
                                            String strRelease2 = StringBuilderCache.release(sb12);
                                            String strLJIIIIZZ = c2373111HoI.LJIIIIZZ(strRelease, "");
                                            c2373391Hok.LIZIZ(6, strRelease2);
                                            c2373391Hok.LIZIZ(2, strLJIIIIZZ);
                                        }
                                        StringBuilder sb13 = StringBuilderCache.get();
                                        sb13.append("  ");
                                        sb13.append("handlers:");
                                        c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb13));
                                        int i7 = c2373311Hoc2.LIZLLL;
                                        StringBuilder sb14 = StringBuilderCache.get();
                                        sb14.append(strRelease);
                                        sb14.append("size: ");
                                        sb14.append(C2374501HqX.LIZJ(c2373311Hoc2.LJ.size()));
                                        c2373391Hok.LIZIZ(i7, StringBuilderCache.release(sb14));
                                        C2373111HoI c2373111HoI2 = null;
                                        int i8 = 0;
                                        for (Map.Entry<C2373111HoI, Integer> entry : c2373311Hoc2.LJ.entrySet()) {
                                            C2373111HoI key = entry.getKey();
                                            int iIntValue = entry.getValue().intValue();
                                            if (c2373111HoI2 != null) {
                                                C2373311Hoc.LIZ(c2373111HoI2, i8, iIntValue - i8, strRelease, c2373391Hok);
                                            }
                                            i8 = iIntValue;
                                            c2373111HoI2 = key;
                                        }
                                        C2373311Hoc.LIZ(c2373111HoI2, i8, c2373311Hoc2.LIZJ.length - i8, strRelease, c2373391Hok);
                                    }
                                    int length5 = c2373311Hoc2.LIZIZ.b.length;
                                    for (int i9 = 0; i9 < length5; i9++) {
                                        C2373091HoG c2373091HoG2 = (C2373091HoG) c2373311Hoc2.LIZIZ.LIZLLL(i9);
                                        int i10 = c2373091HoG2.a;
                                        int i11 = c2373091HoG2.b;
                                        int i12 = i11 - i10;
                                        if (i12 < 65536) {
                                            c2373391Hok.LJIIJ(i10);
                                            c2373391Hok.LJIIJJI(i12);
                                            c2373391Hok.LJIIJJI(c2373311Hoc2.LJ.get(c2373091HoG2.c).intValue());
                                        } else {
                                            StringBuilder sb15 = StringBuilderCache.get();
                                            sb15.append("bogus exception range: ");
                                            sb15.append(C2374501HqX.LJ(i10));
                                            sb15.append("..");
                                            sb15.append(C2374501HqX.LJ(i11));
                                            throw new UnsupportedOperationException(StringBuilderCache.release(sb15));
                                        }
                                    }
                                    c2373391Hok.LJIIIIZZ(c2373311Hoc2.LIZJ);
                                }
                                if (zLIZLLL && this.j != null) {
                                    c2373391Hok.LIZIZ(0, "  debug info");
                                    this.j.LJIIL(c2373841HpT, "    ", c2373391Hok, false);
                                    return;
                                }
                                return;
                            } catch (RuntimeException e) {
                                StringBuilder sb16 = StringBuilderCache.get();
                                sb16.append("...while writing instructions for ");
                                sb16.append(toHuman());
                                throw ExceptionWithContext.withContext(e, StringBuilderCache.release(sb16));
                            }
                        }
                    }
                }

                {
                    super(4, -1);
                    if (c2373061HoD != null) {
                        if (c2373171HoO != null) {
                            if (c2374481HqV != null) {
                                this.e = c2373061HoD;
                                this.f = c2373171HoO;
                                this.h = z;
                                this.i = c2374481HqV;
                                this.g = null;
                                this.j = null;
                                return;
                            }
                            throw new NullPointerException("throwsList == null");
                        }
                        throw new NullPointerException("code == null");
                    }
                    throw new NullPointerException("ref == null");
                }
            };
            return;
        }
        throw new NullPointerException("method == null");
    }

    @Override // X.AbstractC2374601Hqh
    public final int LIZJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok, int i, int i2) {
        int iLJI;
        boolean z;
        boolean z2;
        int iLJIIJJI = c2373841HpT.LJIIIZ.LJIIJJI(this.b);
        int i3 = iLJIIJJI - i;
        int i4 = this.a;
        C2373321Hod c2373321Hod = this.c;
        if (c2373321Hod == null) {
            iLJI = 0;
        } else {
            iLJI = c2373321Hod.LJI();
        }
        if (iLJI != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i4 & OpenOptimizeTakePhotoMaxH.OPTION_H) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            if (c2373391Hok.LIZLLL()) {
                c2373391Hok.LIZIZ(0, String.format("  [%x] %s", Integer.valueOf(i2), toHuman()));
                int iLIZ = C2373461Hor.LIZ(i3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("    method_idx:   ");
                sb.append(C2374501HqX.LJ(iLJIIJJI));
                c2373391Hok.LIZIZ(iLIZ, StringBuilderCache.release(sb));
                int iLIZ2 = C2373461Hor.LIZ(i4);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("    access_flags: ");
                sb2.append(C2374581Hqf.LIZ(i4, 204287, 3));
                c2373391Hok.LIZIZ(iLIZ2, StringBuilderCache.release(sb2));
                int iLIZ3 = C2373461Hor.LIZ(iLJI);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("    code_off:     ");
                sb3.append(C2374501HqX.LJ(iLJI));
                c2373391Hok.LIZIZ(iLIZ3, StringBuilderCache.release(sb3));
            }
            c2373391Hok.LJIILIIL(i3);
            c2373391Hok.LJIILIIL(i4);
            c2373391Hok.LJIILIIL(iLJI);
            return iLJIIJJI;
        }
        throw new UnsupportedOperationException("code vs. access_flags mismatch");
    }
}
