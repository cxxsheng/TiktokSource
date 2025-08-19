package X;

import com.android.dex.util.ExceptionWithContext;
import com.android.dx.dex.file.ItemType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2373921Hpb extends AbstractC2374541Hqb implements Comparable<AbstractC2373921Hpb> {
    public final int a;
    public int b;
    public AbstractC2373941Hpd c;
    public int d;

    public void LJIIIZ(AbstractC2373941Hpd abstractC2373941Hpd, int i) {
    }

    public abstract void LJIIJJI(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok);

    @Override // X.AbstractC2374541Hqb
    public final int LIZLLL() {
        int i = this.b;
        if (i >= 0) {
            return i;
        }
        throw new UnsupportedOperationException("writeSize is unknown");
    }

    public final int LJI() {
        int i = this.d;
        if (i >= 0) {
            int i2 = this.c.LIZLLL;
            if (i2 >= 0) {
                return i2 + i;
            }
            throw new RuntimeException("fileOffset not yet set");
        }
        throw new RuntimeException("offset not yet known");
    }

    public final String LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(Integer.toHexString(LJI()));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public int LJFF(AbstractC2373921Hpb abstractC2373921Hpb) {
        throw new UnsupportedOperationException("unsupported");
    }

    public final void LJIIJ(int i) {
        if (i >= 0) {
            if (this.b < 0) {
                this.b = i;
                return;
            }
            throw new UnsupportedOperationException("writeSize already set");
        }
        throw new IllegalArgumentException("writeSize < 0");
    }

    @Override // java.lang.Comparable
    public final int compareTo(AbstractC2373921Hpb abstractC2373921Hpb) {
        AbstractC2373921Hpb abstractC2373921Hpb2 = abstractC2373921Hpb;
        if (this == abstractC2373921Hpb2) {
            return 0;
        }
        ItemType itemTypeLIZJ = LIZJ();
        ItemType itemTypeLIZJ2 = abstractC2373921Hpb2.LIZJ();
        if (itemTypeLIZJ != itemTypeLIZJ2) {
            return itemTypeLIZJ.compareTo(itemTypeLIZJ2);
        }
        return LJFF(abstractC2373921Hpb2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AbstractC2373921Hpb abstractC2373921Hpb = (AbstractC2373921Hpb) obj;
        if (LIZJ() == abstractC2373921Hpb.LIZJ() && LJFF(abstractC2373921Hpb) == 0) {
            return true;
        }
        return false;
    }

    public AbstractC2373921Hpb(int i, int i2) {
        if (i > 0 && ((i - 1) & i) == 0) {
            if (i2 >= -1) {
                this.a = i;
                this.b = i2;
                this.c = null;
                this.d = -1;
                return;
            }
            throw new IllegalArgumentException("writeSize < -1");
        }
        throw new IllegalArgumentException("invalid alignment");
    }

    public final int LJIIIIZZ(AbstractC2373941Hpd abstractC2373941Hpd, int i) {
        if (abstractC2373941Hpd != null) {
            if (i >= 0) {
                if (this.c == null) {
                    int i2 = this.a - 1;
                    int i3 = (i + i2) & (~i2);
                    this.c = abstractC2373941Hpd;
                    this.d = i3;
                    LJIIIZ(abstractC2373941Hpd, i3);
                    return i3;
                }
                throw new RuntimeException("already written");
            }
            throw new IllegalArgumentException("offset < 0");
        }
        throw new NullPointerException("addedTo == null");
    }

    @Override // X.AbstractC2374541Hqb
    public final void LJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        c2373391Hok.LIZ(this.a);
        try {
            if (this.b >= 0) {
                int iLJI = LJI();
                if (c2373391Hok.LIZJ == iLJI) {
                    LJIIJJI(c2373841HpT, c2373391Hok);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("expected cursor ");
                sb.append(iLJI);
                sb.append("; actual value: ");
                sb.append(c2373391Hok.LIZJ);
                throw new ExceptionWithContext(StringBuilderCache.release(sb));
            }
            throw new UnsupportedOperationException("writeSize is unknown");
        } catch (RuntimeException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("...while writing ");
            sb2.append(this);
            throw ExceptionWithContext.withContext(e, StringBuilderCache.release(sb2));
        }
    }
}
