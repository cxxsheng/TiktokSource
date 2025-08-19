package X;

/* renamed from: X.1GId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334121GId {
    public int LIZ;
    public int LIZIZ;
    public final String LIZJ;

    public final char LIZ() {
        if (this.LIZIZ >= this.LIZJ.length()) {
            return (char) 65535;
        }
        String str = this.LIZJ;
        int i = this.LIZIZ;
        this.LIZIZ = i + 1;
        return str.charAt(i);
    }

    public final char LIZLLL() {
        if (this.LIZIZ >= this.LIZJ.length()) {
            return (char) 65535;
        }
        return this.LIZJ.charAt(this.LIZIZ);
    }

    public C2334121GId(String str) {
        this.LIZJ = str;
    }

    public final boolean LIZIZ(char c) {
        if (LIZLLL() == c) {
            LIZ();
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1ITG LIZJ(boolean r6) {
        /*
            r5 = this;
            r4 = r6 ^ 1
        L2:
            char r0 = r5.LIZLLL()
            r3 = 48
            r2 = 57
            if (r3 > r0) goto L12
            if (r2 < r0) goto L12
            r5.LIZ()
            goto L2
        L12:
            char r1 = r5.LIZLLL()
            if (r6 != 0) goto L30
            r0 = 46
            if (r1 != r0) goto L2c
            r5.LIZ()
        L1f:
            char r0 = r5.LIZLLL()
            if (r3 > r0) goto L2b
            if (r2 < r0) goto L2b
            r5.LIZ()
            goto L1f
        L2b:
            r4 = 0
        L2c:
            char r1 = r5.LIZLLL()
        L30:
            r0 = 101(0x65, float:1.42E-43)
            if (r1 == r0) goto L4e
            r0 = 69
            if (r1 == r0) goto L4e
            if (r4 == 0) goto L74
            r3 = 31
        L3c:
            java.lang.String r2 = r5.LIZJ
            int r1 = r5.LIZ
            int r0 = r5.LIZIZ
            if (r2 == 0) goto L76
            java.lang.String r1 = r2.substring(r1, r0)
            X.1ITG r0 = new X.1ITG
            r0.<init>(r3, r1)
            return r0
        L4e:
            r5.LIZ()
            char r1 = r5.LIZLLL()
            r0 = 43
            if (r1 == r0) goto L5d
            r0 = 45
            if (r1 != r0) goto L60
        L5d:
            r5.LIZ()
        L60:
            char r0 = r5.LIZLLL()
            if (r3 > r0) goto L7e
            if (r2 < r0) goto L7e
        L68:
            char r0 = r5.LIZLLL()
            if (r3 > r0) goto L74
            if (r2 < r0) goto L74
            r5.LIZ()
            goto L68
        L74:
            r3 = 2
            goto L3c
        L76:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            r1.<init>(r0)
            throw r1
        L7e:
            com.bytedance.android.ecom.arch.expr.error.SlcExprException r2 = new com.bytedance.android.ecom.arch.expr.error.SlcExprException
            java.lang.String r1 = "lexer_invalid_number"
            java.lang.String r0 = "科学计数法e后续必须跟随一个数字"
            r2.<init>(r1, r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2334121GId.LIZJ(boolean):X.1ITG");
    }
}
