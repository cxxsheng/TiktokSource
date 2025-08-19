package X;

import com.android.dx.dex.file.ItemType;
import com.android.dx.dex.file.MixedItemSection;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373791HpO extends AbstractC2374371HqK {
    public final C2372771Hnk b;
    public final int c;
    public final C2372771Hnk d;
    public C2373891HpY e;
    public final C2372681Hnb f;
    public final C2373771HpM g;
    public C2373501Hov h;
    public C2373981Hph i;

    @Override // X.AbstractC2374541Hqb
    public final int LIZLLL() {
        return 32;
    }

    @Override // X.AbstractC2374541Hqb
    public final ItemType LIZJ() {
        return ItemType.TYPE_CLASS_DEF_ITEM;
    }

    @Override // X.AbstractC2374541Hqb
    public final void LIZIZ(C2373841HpT c2373841HpT) {
        C2373871HpW c2373871HpW = c2373841HpT.LJI;
        MixedItemSection mixedItemSection = c2373841HpT.LJIILJJIL;
        MixedItemSection mixedItemSection2 = c2373841HpT.LIZIZ;
        MixedItemSection mixedItemSection3 = c2373841HpT.LIZJ;
        C2373951Hpe c2373951Hpe = c2373841HpT.LJFF;
        c2373871HpW.LJIILIIL(this.b);
        if (!this.g.LJIILLIIL()) {
            c2373841HpT.LJIIJJI.LJIIJ(this.g);
            final C2373011Ho8 c2373011Ho8LJIILL = this.g.LJIILL();
            if (c2373011Ho8LJIILL != null) {
                this.h = (C2373501Hov) mixedItemSection.LJIIJJI(new AbstractC2373921Hpb(c2373011Ho8LJIILL) { // from class: X.1Hov
                    public final C2373011Ho8 e;
                    public byte[] f;

                    @Override // X.AbstractC2374541Hqb
                    public final ItemType LIZJ() {
                        return ItemType.TYPE_ENCODED_ARRAY_ITEM;
                    }

                    public final int hashCode() {
                        return this.e.hashCode();
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final void LIZIZ(C2373841HpT c2373841HpT2) {
                        C2373781HpN.LIZ(c2373841HpT2, this.e);
                    }

                    {
                        super(1, -1);
                        this.e = c2373011Ho8LJIILL;
                        this.f = null;
                    }

                    @Override // X.AbstractC2373921Hpb
                    public final int LJFF(AbstractC2373921Hpb abstractC2373921Hpb) {
                        return this.e.compareTo(((C2373501Hov) abstractC2373921Hpb).e);
                    }

                    @Override // X.AbstractC2373921Hpb
                    public final void LJIIIZ(AbstractC2373941Hpd abstractC2373941Hpd, int i) {
                        C2373391Hok c2373391Hok = new C2373391Hok();
                        new C2373781HpN(abstractC2373941Hpd.LIZIZ, c2373391Hok).LIZLLL(this.e, false);
                        byte[] bArrLJII = c2373391Hok.LJII();
                        this.f = bArrLJII;
                        LJIIJ(bArrLJII.length);
                    }

                    @Override // X.AbstractC2373921Hpb
                    public final void LJIIJJI(C2373841HpT c2373841HpT2, C2373391Hok c2373391Hok) {
                        if (c2373391Hok.LIZLLL()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(LJII());
                            sb.append(" encoded array");
                            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
                            new C2373781HpN(c2373841HpT2, c2373391Hok).LIZLLL(this.e, true);
                            return;
                        }
                        c2373391Hok.LJIIIIZZ(this.f);
                    }
                });
            }
        }
        C2372771Hnk c2372771Hnk = this.d;
        if (c2372771Hnk != null) {
            c2373871HpW.LJIILIIL(c2372771Hnk);
        }
        C2373891HpY c2373891HpY = this.e;
        if (c2373891HpY != null) {
            this.e = (C2373891HpY) mixedItemSection3.LJIIJJI(c2373891HpY);
        }
        C2372681Hnb c2372681Hnb = this.f;
        if (c2372681Hnb != null) {
            c2373951Hpe.LJIIL(c2372681Hnb);
        }
        C2373981Hph c2373981Hph = this.i;
        if (c2373981Hph.e != null) {
            this.i = (C2373981Hph) mixedItemSection2.LJIIJJI(c2373981Hph);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2374541Hqb
    public final void LJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        int iLJIIJJI;
        int iLJI;
        int iLJI2;
        int iLJI3;
        int iLJI4;
        String human;
        boolean zLIZLLL = c2373391Hok.LIZLLL();
        C2373871HpW c2373871HpW = c2373841HpT.LJI;
        int iLJIIJJI2 = c2373871HpW.LJIIJJI(this.b);
        C2372771Hnk c2372771Hnk = this.d;
        int iLJIIJJI3 = -1;
        if (c2372771Hnk == null) {
            iLJIIJJI = -1;
        } else {
            iLJIIJJI = c2373871HpW.LJIIJJI(c2372771Hnk);
        }
        C2373891HpY c2373891HpY = this.e;
        if (c2373891HpY == null) {
            iLJI = 0;
        } else {
            iLJI = c2373891HpY.LJI();
        }
        C2373981Hph c2373981Hph = this.i;
        if (c2373981Hph.e == null) {
            iLJI2 = 0;
        } else {
            iLJI2 = c2373981Hph.LJI();
        }
        C2372681Hnb c2372681Hnb = this.f;
        if (c2372681Hnb != null) {
            iLJIIJJI3 = c2373841HpT.LJFF.LJIIJJI(c2372681Hnb);
        }
        if (this.g.LJIILLIIL()) {
            iLJI3 = 0;
        } else {
            iLJI3 = this.g.LJI();
        }
        C2373501Hov c2373501Hov = this.h;
        if (c2373501Hov == null) {
            iLJI4 = 0;
        } else {
            iLJI4 = c2373501Hov.LJI();
        }
        if (zLIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJI());
            sb.append(' ');
            sb.append(this.b.toHuman());
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("  class_idx:           ");
            sb2.append(C2374501HqX.LJ(iLJIIJJI2));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("  access_flags:        ");
            sb3.append(C2374581Hqf.LIZ(this.c, 30257, 1));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("  superclass_idx:      ");
            sb4.append(C2374501HqX.LJ(iLJIIJJI));
            sb4.append(" // ");
            C2372771Hnk c2372771Hnk2 = this.d;
            String human2 = "<none>";
            if (c2372771Hnk2 == null) {
                human = "<none>";
            } else {
                human = c2372771Hnk2.toHuman();
            }
            sb4.append(human);
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("  interfaces_off:      ");
            sb5.append(C2374501HqX.LJ(iLJI));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb5));
            if (iLJI != 0) {
                InterfaceC2373251HoW interfaceC2373251HoW = this.e.e;
                int length = ((C2372961Ho3) interfaceC2373251HoW).b.length;
                for (int i = 0; i < length; i++) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("    ");
                    sb6.append(interfaceC2373251HoW.getType(i).toHuman());
                    c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb6));
                }
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("  source_file_idx:     ");
            sb7.append(C2374501HqX.LJ(iLJIIJJI3));
            sb7.append(" // ");
            C2372681Hnb c2372681Hnb2 = this.f;
            if (c2372681Hnb2 != null) {
                human2 = c2372681Hnb2.toHuman();
            }
            sb7.append(human2);
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("  annotations_off:     ");
            sb8.append(C2374501HqX.LJ(iLJI2));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("  class_data_off:      ");
            sb9.append(C2374501HqX.LJ(iLJI3));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("  static_values_off:   ");
            sb10.append(C2374501HqX.LJ(iLJI4));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb10));
        }
        c2373391Hok.LJIIJ(iLJIIJJI2);
        c2373391Hok.LJIIJ(this.c);
        c2373391Hok.LJIIJ(iLJIIJJI);
        c2373391Hok.LJIIJ(iLJI);
        c2373391Hok.LJIIJ(iLJIIJJI3);
        c2373391Hok.LJIIJ(iLJI2);
        c2373391Hok.LJIIJ(iLJI3);
        c2373391Hok.LJIIJ(iLJI4);
    }

    public C2373791HpO(C2372771Hnk c2372771Hnk, int i, C2372771Hnk c2372771Hnk2, C2374481HqV c2374481HqV, C2372681Hnb c2372681Hnb) {
        C2373891HpY c2373891HpY;
        if (c2372771Hnk != null) {
            if (c2374481HqV != null) {
                this.b = c2372771Hnk;
                this.c = i;
                this.d = c2372771Hnk2;
                if (c2374481HqV.b.length == 0) {
                    c2373891HpY = null;
                } else {
                    c2373891HpY = new C2373891HpY(c2374481HqV);
                }
                this.e = c2373891HpY;
                this.f = c2372681Hnb;
                this.g = new C2373771HpM(c2372771Hnk);
                this.h = null;
                this.i = new C2373981Hph();
                return;
            }
            throw new NullPointerException("interfaces == null");
        }
        throw new NullPointerException("thisClass == null");
    }
}
