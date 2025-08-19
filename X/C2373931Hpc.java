package X;

import com.android.dx.dex.file.ItemType;
import com.android.dx.dex.file.MixedItemSection;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: X.1Hpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373931Hpc extends AbstractC2374021Hpl {
    public final TreeMap<C2372781Hnl, C2373801HpP> LJFF;

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        return this.LJFF.values();
    }

    @Override // X.AbstractC2374021Hpl
    public final void LJIIJ() {
        Iterator<? extends AbstractC2374541Hqb> it = LIZJ().iterator();
        int i = 0;
        while (it.hasNext()) {
            ((AbstractC2374371HqK) it.next()).LJII(i);
            i++;
        }
    }

    public C2373931Hpc(C2373841HpT c2373841HpT) {
        super("proto_ids", c2373841HpT, 4);
        this.LJFF = new TreeMap<>();
    }

    public final int LJIIJJI(C2372781Hnl c2372781Hnl) {
        if (c2372781Hnl != null) {
            LJFF();
            C2373801HpP c2373801HpP = this.LJFF.get(c2372781Hnl);
            if (c2373801HpP != null) {
                return c2373801HpP.LJFF();
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("prototype == null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void LJIIL(final C2372781Hnl c2372781Hnl) {
        if (c2372781Hnl != null) {
            LJI();
            if (this.LJFF.get(c2372781Hnl) == null) {
                this.LJFF.put(c2372781Hnl, new AbstractC2374371HqK(c2372781Hnl) { // from class: X.1HpP
                    public final C2372781Hnl b;
                    public final C2372681Hnb c;
                    public C2373891HpY d;

                    @Override // X.AbstractC2374541Hqb
                    public final int LIZLLL() {
                        return 12;
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final ItemType LIZJ() {
                        return ItemType.TYPE_PROTO_ID_ITEM;
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final void LIZIZ(C2373841HpT c2373841HpT) {
                        C2373951Hpe c2373951Hpe = c2373841HpT.LJFF;
                        C2373871HpW c2373871HpW = c2373841HpT.LJI;
                        MixedItemSection mixedItemSection = c2373841HpT.LIZJ;
                        c2373871HpW.LJIILJJIL(this.b.b);
                        c2373951Hpe.LJIIL(this.c);
                        C2373891HpY c2373891HpY = this.d;
                        if (c2373891HpY != null) {
                            this.d = (C2373891HpY) mixedItemSection.LJIIJJI(c2373891HpY);
                        }
                    }

                    {
                        C2373891HpY c2373891HpY;
                        if (c2372781Hnl != null) {
                            this.b = c2372781Hnl;
                            C2374481HqV c2374481HqV = c2372781Hnl.c;
                            int length = c2374481HqV.b.length;
                            StringBuilder sb = new StringBuilder(length + 1);
                            char cCharAt = c2372781Hnl.b.a.charAt(0);
                            sb.append(cCharAt == '[' ? 'L' : cCharAt);
                            for (int i = 0; i < length; i++) {
                                char cCharAt2 = c2374481HqV.LJI(i).a.charAt(0);
                                if (cCharAt2 == '[') {
                                    cCharAt2 = 'L';
                                }
                                sb.append(cCharAt2);
                            }
                            this.c = new C2372681Hnb(sb.toString());
                            C2374481HqV c2374481HqV2 = c2372781Hnl.c;
                            if (c2374481HqV2.b.length == 0) {
                                c2373891HpY = null;
                            } else {
                                c2373891HpY = new C2373891HpY(c2374481HqV2);
                            }
                            this.d = c2373891HpY;
                            return;
                        }
                        throw new NullPointerException("prototype == null");
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final void LJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
                        int iLJI;
                        int iLJIIJJI = c2373841HpT.LJFF.LJIIJJI(this.c);
                        int iLJIIL = c2373841HpT.LJI.LJIIL(this.b.b);
                        C2373891HpY c2373891HpY = this.d;
                        if (c2373891HpY == null) {
                            iLJI = 0;
                        } else {
                            iLJI = c2373891HpY.LJI();
                        }
                        if (c2373391Hok.LIZLLL()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(this.b.b.toHuman());
                            sb.append(" proto(");
                            C2374481HqV c2374481HqV = this.b.c;
                            int length = c2374481HqV.b.length;
                            for (int i = 0; i < length; i++) {
                                if (i != 0) {
                                    sb.append(", ");
                                }
                                sb.append(c2374481HqV.LJI(i).toHuman());
                            }
                            sb.append(")");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(LJI());
                            sb2.append(' ');
                            sb2.append(sb.toString());
                            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("  shorty_idx:      ");
                            sb3.append(C2374501HqX.LJ(iLJIIJJI));
                            sb3.append(" // ");
                            sb3.append(this.c.LJFF());
                            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("  return_type_idx: ");
                            sb4.append(C2374501HqX.LJ(iLJIIL));
                            sb4.append(" // ");
                            sb4.append(this.b.b.toHuman());
                            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb4));
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("  parameters_off:  ");
                            sb5.append(C2374501HqX.LJ(iLJI));
                            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb5));
                        }
                        c2373391Hok.LJIIJ(iLJIIJJI);
                        c2373391Hok.LJIIJ(iLJIIL);
                        c2373391Hok.LJIIJ(iLJI);
                    }
                });
            }
        } else {
            throw new NullPointerException("prototype == null");
        }
    }
}
