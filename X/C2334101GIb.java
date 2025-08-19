package X;

import com.bytedance.locallife.tempo2.expr.api.error.TempoExprException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334101GIb {
    public final C2334111GIc LIZ;
    public final C1869910yeQ LIZIZ;
    public C1ITH LIZJ;
    public C1ITH LIZLLL;
    public final C1GIW LJ;
    public final ArrayList<Object> LJFF;

    /* JADX WARN: Removed duplicated region for block: B:150:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0321  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 1252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2334101GIb.LIZ():void");
    }

    public final boolean LJ(int i) {
        if (this.LIZLLL.LIZ == i) {
            LIZ();
            return true;
        }
        return false;
    }

    public final int LIZJ(byte b) {
        this.LJ.LIZ(b);
        byte b2 = (byte) 0;
        this.LJ.LIZ(b2);
        this.LJ.LIZ(b2);
        return this.LJ.LIZIZ - 2;
    }

    public final void LJFF(int i) {
        C1GIW c1giw = this.LJ;
        int i2 = c1giw.LIZIZ;
        int i3 = (i2 - i) - 2;
        byte b = (byte) (i3 >>> 8);
        if (i < i2) {
            byte[] bArr = c1giw.LIZ;
            bArr[i] = b;
            int i4 = i + 1;
            byte b2 = (byte) (i3 & 255);
            if (i4 < i2) {
                bArr[i4] = b2;
                return;
            }
            throw new IndexOutOfBoundsException(c1giw.LIZJ(i4, "set"));
        }
        throw new IndexOutOfBoundsException(c1giw.LIZJ(i, "set"));
    }

    public C2334101GIb(C2334111GIc lexer, C1869910yeQ c1869910yeQ) {
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.LIZ = lexer;
        this.LIZIZ = c1869910yeQ;
        this.LIZJ = new C1ITH(32, "");
        this.LIZLLL = new C1ITH(32, "");
        this.LJ = new C1GIW();
        this.LJFF = new ArrayList<>();
    }

    public final void LIZIZ(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (this.LIZLLL.LIZ == i) {
            LIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(':');
        sb.append(this.LIZLLL.LIZIZ);
        sb.append(',');
        sb.append(errorMsg);
        throw new TempoExprException("parser_syntax_error", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(byte b, byte b2, Object arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.LJFF.add(arg);
        int size = this.LJFF.size() - 1;
        if (size <= 127) {
            this.LJ.LIZ(b);
            this.LJ.LIZ((byte) size);
        } else {
            this.LJ.LIZ(b2);
            this.LJ.LIZ((byte) (size >>> 8));
            this.LJ.LIZ((byte) (size & 255));
        }
    }
}
