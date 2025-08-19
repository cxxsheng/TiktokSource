package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;

/* renamed from: X.1Hpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2373941Hpd {
    public final String LIZ;
    public final C2373841HpT LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public abstract int LIZ(AbstractC2374541Hqb abstractC2374541Hqb);

    public abstract Collection<? extends AbstractC2374541Hqb> LIZJ();

    public abstract void LJ();

    public abstract int LJII();

    public abstract void LJIIIZ(C2373391Hok c2373391Hok);

    public final int LIZIZ() {
        int i = this.LIZLLL;
        if (i >= 0) {
            return i;
        }
        throw new RuntimeException("fileOffset not set");
    }

    public final void LIZLLL() {
        LJI();
        LJ();
        this.LJ = true;
    }

    public final void LJFF() {
        if (this.LJ) {
        } else {
            throw new RuntimeException("not prepared");
        }
    }

    public final void LJI() {
        if (!this.LJ) {
        } else {
            throw new RuntimeException("already prepared");
        }
    }

    public final void LJIIIIZZ(C2373391Hok c2373391Hok) {
        LJFF();
        c2373391Hok.LIZ(this.LIZJ);
        int i = c2373391Hok.LIZJ;
        int i2 = this.LIZLLL;
        if (i2 < 0) {
            this.LIZLLL = i;
        } else if (i2 != i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("alignment mismatch: for ");
            sb.append(this);
            sb.append(", at ");
            sb.append(i);
            sb.append(", but expected ");
            sb.append(this.LIZLLL);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        if (c2373391Hok.LIZLLL()) {
            if (this.LIZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("\n");
                sb2.append(this.LIZ);
                sb2.append(Constants.COLON_SEPARATOR);
                c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb2));
            } else if (i != 0) {
                c2373391Hok.LIZIZ(0, "\n");
            }
        }
        LJIIIZ(c2373391Hok);
    }

    public AbstractC2373941Hpd(String str, C2373841HpT c2373841HpT, int i) {
        if (c2373841HpT != null) {
            if (i > 0 && ((i - 1) & i) == 0) {
                this.LIZ = str;
                this.LIZIZ = c2373841HpT;
                this.LIZJ = i;
                this.LIZLLL = -1;
                this.LJ = false;
                return;
            }
            throw new IllegalArgumentException("invalid alignment");
        }
        throw new NullPointerException("file == null");
    }
}
