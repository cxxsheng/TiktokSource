package X;

import com.android.dx.dex.file.ItemType;
import com.android.dx.dex.file.MixedItemSection;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.1HpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373771HpM extends AbstractC2373921Hpb {
    public final C2372771Hnk e;
    public final ArrayList<C2373821HpR> f;
    public final HashMap<C2373821HpR, AbstractC2372861Hnt> g;
    public final ArrayList<C2373821HpR> h;
    public final ArrayList<C2373761HpL> i;
    public final ArrayList<C2373761HpL> j;
    public C2373011Ho8 k;
    public byte[] l;

    @Override // X.AbstractC2374541Hqb
    public final ItemType LIZJ() {
        return ItemType.TYPE_CLASS_DATA_ITEM;
    }

    public final boolean LJIILLIIL() {
        if (this.f.isEmpty() && this.h.isEmpty() && this.i.isEmpty() && this.j.isEmpty()) {
            return true;
        }
        return false;
    }

    public final C2373011Ho8 LJIILL() {
        C2373011Ho8 c2373011Ho8;
        if (this.k == null && this.f.size() != 0) {
            Collections.sort(this.f);
            int size = this.f.size();
            while (true) {
                if (size > 0) {
                    int i = size - 1;
                    AbstractC2372861Hnt abstractC2372861Hnt = this.g.get(this.f.get(i));
                    if (abstractC2372861Hnt instanceof AbstractC2374621Hqj) {
                        if (((AbstractC2374621Hqj) abstractC2372861Hnt).LJII() != 0) {
                            break;
                        }
                        size = i;
                    } else {
                        if (abstractC2372861Hnt != null) {
                            break;
                        }
                        size = i;
                    }
                } else if (size == 0) {
                    c2373011Ho8 = null;
                }
            }
            C2373021Ho9 c2373021Ho9 = new C2373021Ho9(size);
            for (int i2 = 0; i2 < size; i2++) {
                C2373821HpR c2373821HpR = this.f.get(i2);
                AbstractC2372861Hnt abstractC2372861Hnt2 = this.g.get(c2373821HpR);
                if (abstractC2372861Hnt2 == null) {
                    C2372761Hnj type = c2373821HpR.b.getType();
                    switch (type.b) {
                        case 1:
                            abstractC2372861Hnt2 = C2374531Hqa.b;
                            break;
                        case 2:
                            abstractC2372861Hnt2 = C2374071Hpq.b;
                            break;
                        case 3:
                            abstractC2372861Hnt2 = C2374081Hpr.b;
                            break;
                        case 4:
                            abstractC2372861Hnt2 = C2374321HqF.b;
                            break;
                        case 5:
                            abstractC2372861Hnt2 = C2374051Hpo.b;
                            break;
                        case 6:
                            abstractC2372861Hnt2 = C2374331HqG.c;
                            break;
                        case 7:
                            abstractC2372861Hnt2 = C2374341HqH.b;
                            break;
                        case 8:
                            abstractC2372861Hnt2 = C2374061Hpp.b;
                            break;
                        case 9:
                            abstractC2372861Hnt2 = C2374611Hqi.a;
                            break;
                        default:
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("no zero for type: ");
                            sb.append(type.toHuman());
                            throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                    }
                }
                c2373021Ho9.LJ(i2, abstractC2372861Hnt2);
            }
            c2373021Ho9.a = false;
            c2373011Ho8 = new C2373011Ho8(c2373021Ho9);
            this.k = c2373011Ho8;
        }
        return this.k;
    }

    public C2373771HpM(C2372771Hnk c2372771Hnk) {
        super(1, -1);
        if (c2372771Hnk != null) {
            this.e = c2372771Hnk;
            this.f = new ArrayList<>(20);
            this.g = new HashMap<>(40);
            this.h = new ArrayList<>(20);
            this.i = new ArrayList<>(20);
            this.j = new ArrayList<>(20);
            this.k = null;
            return;
        }
        throw new NullPointerException("thisClass == null");
    }

    @Override // X.AbstractC2374541Hqb
    public final void LIZIZ(C2373841HpT c2373841HpT) {
        if (!this.f.isEmpty()) {
            LJIILL();
            Iterator<C2373821HpR> it = this.f.iterator();
            while (it.hasNext()) {
                C2373821HpR next = it.next();
                next.getClass();
                c2373841HpT.LJIIIIZZ.LJIIL(next.b);
            }
        }
        if (!this.h.isEmpty()) {
            Collections.sort(this.h);
            Iterator<C2373821HpR> it2 = this.h.iterator();
            while (it2.hasNext()) {
                C2373821HpR next2 = it2.next();
                next2.getClass();
                c2373841HpT.LJIIIIZZ.LJIIL(next2.b);
            }
        }
        if (!this.i.isEmpty()) {
            Collections.sort(this.i);
            Iterator<C2373761HpL> it3 = this.i.iterator();
            while (it3.hasNext()) {
                C2373761HpL next3 = it3.next();
                next3.getClass();
                C2373991Hpi c2373991Hpi = c2373841HpT.LJIIIZ;
                MixedItemSection mixedItemSection = c2373841HpT.LIZIZ;
                c2373991Hpi.LJIIL(next3.b);
                C2373321Hod c2373321Hod = next3.c;
                if (c2373321Hod != null) {
                    mixedItemSection.LJIIJ(c2373321Hod);
                }
            }
        }
        if (!this.j.isEmpty()) {
            Collections.sort(this.j);
            Iterator<C2373761HpL> it4 = this.j.iterator();
            while (it4.hasNext()) {
                C2373761HpL next4 = it4.next();
                next4.getClass();
                C2373991Hpi c2373991Hpi2 = c2373841HpT.LJIIIZ;
                MixedItemSection mixedItemSection2 = c2373841HpT.LIZIZ;
                c2373991Hpi2.LJIIL(next4.b);
                C2373321Hod c2373321Hod2 = next4.c;
                if (c2373321Hod2 != null) {
                    mixedItemSection2.LJIIJ(c2373321Hod2);
                }
            }
        }
    }

    @Override // X.AbstractC2373921Hpb
    public final void LJIIJJI(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        if (c2373391Hok.LIZLLL()) {
            LJIILIIL(c2373841HpT, c2373391Hok);
        } else {
            c2373391Hok.LJIIIIZZ(this.l);
        }
    }

    @Override // X.AbstractC2373921Hpb
    public final void LJIIIZ(AbstractC2373941Hpd abstractC2373941Hpd, int i) {
        C2373391Hok c2373391Hok = new C2373391Hok();
        LJIILIIL(abstractC2373941Hpd.LIZIZ, c2373391Hok);
        byte[] bArrLJII = c2373391Hok.LJII();
        this.l = bArrLJII;
        LJIIJ(bArrLJII.length);
    }

    public final void LJIILIIL(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        boolean zLIZLLL = c2373391Hok.LIZLLL();
        if (zLIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJII());
            sb.append(" class data for ");
            sb.append(this.e.toHuman());
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
        }
        LJIILJJIL(c2373391Hok, "static_fields", this.f.size());
        LJIILJJIL(c2373391Hok, "instance_fields", this.h.size());
        LJIILJJIL(c2373391Hok, "direct_methods", this.i.size());
        LJIILJJIL(c2373391Hok, "virtual_methods", this.j.size());
        LJIIL(c2373841HpT, c2373391Hok, "static_fields", this.f);
        LJIIL(c2373841HpT, c2373391Hok, "instance_fields", this.h);
        LJIIL(c2373841HpT, c2373391Hok, "direct_methods", this.i);
        LJIIL(c2373841HpT, c2373391Hok, "virtual_methods", this.j);
        if (zLIZLLL) {
            c2373391Hok.LJ();
        }
    }

    public static void LJIILJJIL(C2373391Hok c2373391Hok, String str, int i) {
        if (c2373391Hok.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_size:");
            c2373391Hok.LIZJ(String.format("  %-21s %08x", StringBuilderCache.release(sb), Integer.valueOf(i)));
        }
        c2373391Hok.LJIILIIL(i);
    }

    public static void LJIIL(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok, String str, ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        if (c2373391Hok.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("  ");
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
        }
        int iLIZJ = 0;
        for (int i = 0; i < size; i++) {
            iLIZJ = ((AbstractC2374601Hqh) arrayList.get(i)).LIZJ(c2373841HpT, c2373391Hok, iLIZJ, i);
        }
    }
}
