package X;

import com.bytedance.android.ecom.arch.expr.error.SlcExprException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.1GIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334091GIa {
    public C1ITG LIZ = new C1ITG(32, "");
    public C1ITG LIZIZ = new C1ITG(32, "");
    public final C1GIX LIZJ = new C1GIX();
    public final ArrayList<Object> LIZLLL = new ArrayList<>();
    public final C2334121GId LJ;
    public final C1896140zKj LJFF;

    /* JADX WARN: Removed duplicated region for block: B:147:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2334091GIa.LIZ():void");
    }

    public final boolean LJ(int i) {
        if (this.LIZIZ.LIZ == i) {
            LIZ();
            return true;
        }
        return false;
    }

    public final int LIZJ(byte b) {
        this.LIZJ.LIZ(b);
        byte b2 = (byte) 0;
        this.LIZJ.LIZ(b2);
        this.LIZJ.LIZ(b2);
        return this.LIZJ.LIZIZ - 2;
    }

    public final void LJFF(int i) {
        C1GIX c1gix = this.LIZJ;
        int i2 = c1gix.LIZIZ;
        int i3 = (i2 - i) - 2;
        byte b = (byte) (i3 >>> 8);
        if (i < i2) {
            byte[] bArr = c1gix.LIZ;
            bArr[i] = b;
            int i4 = i + 1;
            byte b2 = (byte) (i3 & 255);
            if (i4 < i2) {
                bArr[i4] = b2;
                return;
            }
            throw new IndexOutOfBoundsException(c1gix.LIZJ(i4, "set"));
        }
        throw new IndexOutOfBoundsException(c1gix.LIZJ(i, "set"));
    }

    public C2334091GIa(C2334121GId c2334121GId, C1896140zKj c1896140zKj) {
        this.LJ = c2334121GId;
        this.LJFF = c1896140zKj;
    }

    public final void LIZIZ(int i, String str) {
        if (this.LIZIZ.LIZ == i) {
            LIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(':');
        sb.append(this.LIZIZ.LIZIZ);
        sb.append(',');
        sb.append(str);
        throw new SlcExprException("parser_syntax_error", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(byte b, byte b2, Object obj) {
        this.LIZLLL.add(obj);
        int size = this.LIZLLL.size() - 1;
        if (size <= 127) {
            this.LIZJ.LIZ(b);
            this.LIZJ.LIZ((byte) size);
        } else {
            this.LIZJ.LIZ(b2);
            this.LIZJ.LIZ((byte) (size >>> 8));
            this.LIZJ.LIZ((byte) (size & 255));
        }
    }
}
