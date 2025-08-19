package X;

import com.android.dx.dex.file.ItemType;
import com.android.dx.dex.file.MixedItemSection;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1HpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373901HpZ extends AbstractC2373921Hpb {
    public final ItemType e;
    public final AbstractC2373941Hpd f;
    public final AbstractC2374541Hqb g;
    public final int h;

    @Override // X.AbstractC2374541Hqb
    public final void LIZIZ(C2373841HpT c2373841HpT) {
    }

    @Override // X.AbstractC2374541Hqb
    public final ItemType LIZJ() {
        return ItemType.TYPE_MAP_ITEM;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(C2373901HpZ.class.getName());
        sb.append('{');
        sb.append(this.f.toString());
        sb.append(' ');
        sb.append(this.e.toHuman());
        sb.append('}');
        return sb.toString();
    }

    public C2373901HpZ(AbstractC2373941Hpd abstractC2373941Hpd) {
        super(4, 12);
        if (abstractC2373941Hpd != null) {
            this.e = ItemType.TYPE_MAP_LIST;
            this.f = abstractC2373941Hpd;
            this.g = null;
            this.h = 1;
            return;
        }
        throw new NullPointerException("section == null");
    }

    public static void LJIIL(AbstractC2373941Hpd[] abstractC2373941HpdArr, MixedItemSection mixedItemSection) {
        if (abstractC2373941HpdArr != null) {
            if (mixedItemSection.LJFF.size() == 0) {
                final ArrayList arrayList = new ArrayList(50);
                for (AbstractC2373941Hpd abstractC2373941Hpd : abstractC2373941HpdArr) {
                    ItemType itemType = null;
                    AbstractC2374541Hqb abstractC2374541Hqb = null;
                    AbstractC2374541Hqb abstractC2374541Hqb2 = null;
                    int i = 0;
                    for (AbstractC2374541Hqb abstractC2374541Hqb3 : abstractC2373941Hpd.LIZJ()) {
                        ItemType itemTypeLIZJ = abstractC2374541Hqb3.LIZJ();
                        if (itemTypeLIZJ != itemType) {
                            if (i != 0) {
                                arrayList.add(new C2373901HpZ(itemType, abstractC2373941Hpd, abstractC2374541Hqb, abstractC2374541Hqb2, i));
                            }
                            abstractC2374541Hqb = abstractC2374541Hqb3;
                            itemType = itemTypeLIZJ;
                            i = 0;
                        }
                        i++;
                        abstractC2374541Hqb2 = abstractC2374541Hqb3;
                    }
                    if (i != 0) {
                        arrayList.add(new C2373901HpZ(itemType, abstractC2373941Hpd, abstractC2374541Hqb, abstractC2374541Hqb2, i));
                    } else if (abstractC2373941Hpd == mixedItemSection) {
                        arrayList.add(new C2373901HpZ(mixedItemSection));
                    }
                }
                final ItemType itemType2 = ItemType.TYPE_MAP_LIST;
                mixedItemSection.LJIIJ(new AbstractC2373921Hpb(itemType2, arrayList) { // from class: X.1Hpa
                    public final ItemType e;
                    public final List<T> f;

                    @Override // X.AbstractC2374541Hqb
                    public final ItemType LIZJ() {
                        return this.e;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder(100);
                        sb.append(C2373911Hpa.class.getName());
                        sb.append(this.f);
                        return sb.toString();
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final void LIZIZ(C2373841HpT c2373841HpT) {
                        Iterator<T> it = this.f.iterator();
                        while (it.hasNext()) {
                            it.next().LIZIZ(c2373841HpT);
                        }
                    }

                    public static int LJIIL(List<? extends AbstractC2373921Hpb> list) {
                        try {
                            return Math.max(4, ((AbstractC2373921Hpb) ((ArrayList) list).get(0)).a);
                        } catch (IndexOutOfBoundsException unused) {
                            throw new IllegalArgumentException("items.size() == 0");
                        } catch (NullPointerException unused2) {
                            throw new NullPointerException("items == null");
                        }
                    }

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        ArrayList arrayList2 = (ArrayList) arrayList;
                        super(LJIIL(arrayList), (arrayList2.size() * ((AbstractC2374541Hqb) arrayList2.get(0)).LIZLLL()) + LJIIL(arrayList));
                        if (itemType2 != null) {
                            this.f = arrayList;
                            this.e = itemType2;
                            return;
                        }
                        throw new NullPointerException("itemType == null");
                    }

                    @Override // X.AbstractC2373921Hpb
                    public final void LJIIIZ(AbstractC2373941Hpd abstractC2373941Hpd2, int i2) {
                        int iLJIIIIZZ = i2 + this.a;
                        int i3 = -1;
                        boolean z = true;
                        int i4 = -1;
                        for (T t2 : this.f) {
                            int iLIZLLL = t2.LIZLLL();
                            if (z) {
                                i4 = t2.a;
                                z = false;
                                i3 = iLIZLLL;
                            } else if (iLIZLLL == i3) {
                                if (t2.a != i4) {
                                    throw new UnsupportedOperationException("item alignment mismatch");
                                }
                            } else {
                                throw new UnsupportedOperationException("item size mismatch");
                            }
                            iLJIIIIZZ = t2.LJIIIIZZ(abstractC2373941Hpd2, iLJIIIIZZ) + iLIZLLL;
                        }
                    }

                    @Override // X.AbstractC2373921Hpb
                    public final void LJIIJJI(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
                        int size = this.f.size();
                        if (c2373391Hok.LIZLLL()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(LJII());
                            sb.append(" ");
                            sb.append(LIZJ().toHuman());
                            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("  size: ");
                            sb2.append(C2374501HqX.LJ(size));
                            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb2));
                        }
                        c2373391Hok.LJIIJ(size);
                        Iterator<T> it = this.f.iterator();
                        while (it.hasNext()) {
                            it.next().LJ(c2373841HpT, c2373391Hok);
                        }
                    }
                });
                return;
            }
            throw new IllegalArgumentException("mapSection.items().size() != 0");
        }
        throw new NullPointerException("sections == null");
    }

    @Override // X.AbstractC2373921Hpb
    public final void LJIIJJI(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        int iLIZ;
        int mapValue = this.e.getMapValue();
        AbstractC2374541Hqb abstractC2374541Hqb = this.g;
        if (abstractC2374541Hqb == null) {
            iLIZ = this.f.LIZIZ();
        } else {
            iLIZ = this.f.LIZ(abstractC2374541Hqb);
        }
        if (c2373391Hok.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJII());
            sb.append(' ');
            sb.append(this.e.getTypeName());
            sb.append(" map");
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("  type:   ");
            sb2.append(C2374501HqX.LIZJ(mapValue));
            sb2.append(" // ");
            sb2.append(this.e.toString());
            c2373391Hok.LIZIZ(2, StringBuilderCache.release(sb2));
            c2373391Hok.LIZIZ(2, "  unused: 0");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("  size:   ");
            sb3.append(C2374501HqX.LJ(this.h));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("  offset: ");
            sb4.append(C2374501HqX.LJ(iLIZ));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb4));
        }
        c2373391Hok.LJIIJJI(mapValue);
        c2373391Hok.LJIIJJI(0);
        c2373391Hok.LJIIJ(this.h);
        c2373391Hok.LJIIJ(iLIZ);
    }

    public C2373901HpZ(ItemType itemType, AbstractC2373941Hpd abstractC2373941Hpd, AbstractC2374541Hqb abstractC2374541Hqb, AbstractC2374541Hqb abstractC2374541Hqb2, int i) {
        super(4, 12);
        if (itemType != null) {
            if (abstractC2374541Hqb != null) {
                if (abstractC2374541Hqb2 != null) {
                    if (i > 0) {
                        this.e = itemType;
                        this.f = abstractC2373941Hpd;
                        this.g = abstractC2374541Hqb;
                        this.h = i;
                        return;
                    }
                    throw new IllegalArgumentException("itemCount <= 0");
                }
                throw new NullPointerException("lastItem == null");
            }
            throw new NullPointerException("firstItem == null");
        }
        throw new NullPointerException("type == null");
    }
}
