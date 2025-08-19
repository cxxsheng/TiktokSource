package X;

import com.android.dx.dex.file.ItemType;
import com.android.dx.dex.file.MixedItemSection;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hoy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373531Hoy extends AbstractC2374371HqK implements Comparable {
    public final C2372681Hnb b;
    public C2373381Hoj c;

    @Override // X.AbstractC2374541Hqb
    public final int LIZLLL() {
        return 4;
    }

    @Override // X.AbstractC2374541Hqb
    public final ItemType LIZJ() {
        return ItemType.TYPE_STRING_ID_ITEM;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.b.compareTo(((C2373531Hoy) obj).b);
    }

    public C2373531Hoy(C2372681Hnb c2372681Hnb) {
        if (c2372681Hnb != null) {
            this.b = c2372681Hnb;
            this.c = null;
            return;
        }
        throw new NullPointerException("value == null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Hoj, X.1Hpb] */
    @Override // X.AbstractC2374541Hqb
    public final void LIZIZ(C2373841HpT c2373841HpT) {
        if (this.c == null) {
            MixedItemSection mixedItemSection = c2373841HpT.LJ;
            final C2372681Hnb c2372681Hnb = this.b;
            ?? r1 = new AbstractC2373921Hpb(c2372681Hnb) { // from class: X.1Hoj
                public final C2372681Hnb e;

                @Override // X.AbstractC2374541Hqb
                public final void LIZIZ(C2373841HpT c2373841HpT2) {
                }

                @Override // X.AbstractC2374541Hqb
                public final ItemType LIZJ() {
                    return ItemType.TYPE_STRING_DATA_ITEM;
                }

                @Override // X.AbstractC2373921Hpb
                public final int LJFF(AbstractC2373921Hpb abstractC2373921Hpb) {
                    return this.e.compareTo(((C2373381Hoj) abstractC2373921Hpb).e);
                }

                {
                    super(1, C2373461Hor.LIZ(c2372681Hnb.a.length()) + c2372681Hnb.b.LIZIZ + 1);
                    this.e = c2372681Hnb;
                }

                @Override // X.AbstractC2373921Hpb
                public final void LJIIJJI(C2373841HpT c2373841HpT2, C2373391Hok c2373391Hok) {
                    C2372681Hnb c2372681Hnb2 = this.e;
                    C2372691Hnc c2372691Hnc = c2372681Hnb2.b;
                    int length = c2372681Hnb2.a.length();
                    if (c2373391Hok.LIZLLL()) {
                        int iLIZ = C2373461Hor.LIZ(length);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("utf16_size: ");
                        sb.append(C2374501HqX.LJ(length));
                        c2373391Hok.LIZIZ(iLIZ, StringBuilderCache.release(sb));
                        c2373391Hok.LIZIZ(c2372691Hnc.LIZIZ + 1, this.e.LJFF());
                    }
                    c2373391Hok.LJIILIIL(length);
                    int i = c2372691Hnc.LIZIZ;
                    int i2 = c2373391Hok.LIZJ;
                    int i3 = i + i2;
                    if (c2373391Hok.LIZ) {
                        c2373391Hok.LJFF(i3);
                    } else if (i3 > c2373391Hok.LIZIZ.length) {
                        C2373391Hok.LJI();
                        throw null;
                    }
                    byte[] bArr = c2373391Hok.LIZIZ;
                    int length2 = bArr.length - i2;
                    int i4 = c2372691Hnc.LIZIZ;
                    if (length2 >= i4) {
                        System.arraycopy(c2372691Hnc.LIZ, 0, bArr, i2, i4);
                        c2373391Hok.LIZJ = i3;
                        c2373391Hok.LJIIIZ(0);
                        return;
                    }
                    throw new IndexOutOfBoundsException("(out.length - offset) < size()");
                }
            };
            this.c = r1;
            mixedItemSection.LJIIJ(r1);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2373531Hoy)) {
            return false;
        }
        return this.b.equals(((C2373531Hoy) obj).b);
    }

    @Override // X.AbstractC2374541Hqb
    public final void LJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        String str;
        int iLJI = LJI();
        if (c2373391Hok.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJI());
            sb.append(' ');
            String human = this.b.toHuman();
            if (human.length() <= 98) {
                str = "";
            } else {
                human = human.substring(0, 95);
                str = "...";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('\"');
            sb2.append(human);
            sb2.append(str);
            sb2.append('\"');
            sb.append(StringBuilderCache.release(sb2));
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("  string_data_off: ");
            sb3.append(C2374501HqX.LJ(iLJI));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb3));
        }
        c2373391Hok.LJIIJ(iLJI);
    }
}
