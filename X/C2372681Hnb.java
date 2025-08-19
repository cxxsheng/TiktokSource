package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372681Hnb extends AbstractC2372851Hns {
    public final String a;
    public final C2372691Hnc b;

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "utf8";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.w;
    }

    static {
        new C2372681Hnb("");
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        sb.append(toHuman());
        sb.append('\"');
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("string{\"");
        sb.append(toHuman());
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    @Override // X.InterfaceC2372911Hny
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toHuman() {
        /*
            r9 = this;
            java.lang.String r0 = r9.a
            int r4 = r0.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r0 = r4 * 3
            int r0 = r0 / 2
            r3.<init>(r0)
            r2 = 0
        L10:
            if (r2 >= r4) goto Lbd
            java.lang.String r0 = r9.a
            char r5 = r0.charAt(r2)
            r1 = 32
            r0 = 127(0x7f, float:1.78E-43)
            r8 = 92
            if (r5 < r1) goto L67
            if (r5 >= r0) goto L35
            r0 = 39
            if (r5 == r0) goto L2c
            r0 = 34
            if (r5 == r0) goto L2c
            if (r5 != r8) goto L2f
        L2c:
            r3.append(r8)
        L2f:
            r3.append(r5)
        L32:
            int r2 = r2 + 1
            goto L10
        L35:
            if (r5 <= r0) goto L67
            java.lang.String r0 = "\\u"
            r3.append(r0)
            int r0 = r5 >> 12
            r1 = 16
            char r0 = java.lang.Character.forDigit(r0, r1)
            r3.append(r0)
            int r0 = r5 >> 8
            r0 = r0 & 15
            char r0 = java.lang.Character.forDigit(r0, r1)
            r3.append(r0)
            int r0 = r5 >> 4
            r0 = r0 & 15
            char r0 = java.lang.Character.forDigit(r0, r1)
            r3.append(r0)
            r0 = r5 & 15
            char r0 = java.lang.Character.forDigit(r0, r1)
            r3.append(r0)
            goto L32
        L67:
            r0 = 9
            if (r5 == r0) goto Lb6
            r0 = 10
            if (r5 == r0) goto Laf
            r0 = 13
            if (r5 == r0) goto La9
            int r0 = r4 + (-1)
            if (r2 >= r0) goto La7
            java.lang.String r1 = r9.a
            int r0 = r2 + 1
            char r1 = r1.charAt(r0)
        L7f:
            r7 = 48
            if (r1 < r7) goto La5
            r0 = 55
            if (r1 > r0) goto La5
            r6 = 1
        L88:
            r3.append(r8)
            r1 = 6
        L8c:
            int r0 = r5 >> r1
            r0 = r0 & 7
            int r0 = r0 + 48
            char r0 = (char) r0
            if (r0 != r7) goto L97
            if (r6 == 0) goto L9b
        L97:
            r3.append(r0)
            r6 = 1
        L9b:
            int r1 = r1 + (-3)
            if (r1 >= 0) goto L8c
            if (r6 != 0) goto L32
            r3.append(r7)
            goto L32
        La5:
            r6 = 0
            goto L88
        La7:
            r1 = 0
            goto L7f
        La9:
            java.lang.String r0 = "\\r"
            r3.append(r0)
            goto L32
        Laf:
            java.lang.String r0 = "\\n"
            r3.append(r0)
            goto L32
        Lb6:
            java.lang.String r0 = "\\t"
            r3.append(r0)
            goto L32
        Lbd:
            java.lang.String r0 = r3.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2372681Hnb.toHuman():java.lang.String");
    }

    @Override // X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        return this.a.compareTo(((C2372681Hnb) abstractC2372861Hnt).a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2372681Hnb)) {
            return false;
        }
        return this.a.equals(((C2372681Hnb) obj).a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2372681Hnb(java.lang.String r11) {
        /*
            r10 = this;
            r10.<init>()
            if (r11 == 0) goto L6d
            java.lang.String r0 = r11.intern()
            r10.a = r0
            X.1Hnc r6 = new X.1Hnc
            int r7 = r11.length()
            int r0 = r7 * 3
            byte[] r5 = new byte[r0]
            r4 = 0
            r3 = 0
            r2 = 0
        L18:
            if (r3 >= r7) goto L62
            char r9 = r11.charAt(r3)
            r8 = 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L4e
            if (r9 >= r8) goto L2c
            byte r0 = (byte) r9
            r5[r2] = r0
            int r2 = r2 + 1
        L29:
            int r3 = r3 + 1
            goto L18
        L2c:
            r0 = 2048(0x800, float:2.87E-42)
            if (r9 < r0) goto L4e
            int r0 = r9 >> 12
            r0 = r0 & 15
            r0 = r0 | 224(0xe0, float:3.14E-43)
            byte r0 = (byte) r0
            r5[r2] = r0
            int r1 = r2 + 1
            int r0 = r9 >> 6
            r0 = r0 & 63
            r0 = r0 | r8
            byte r0 = (byte) r0
            r5[r1] = r0
            int r1 = r2 + 2
            r0 = r9 & 63
            r0 = r0 | r8
            byte r0 = (byte) r0
            r5[r1] = r0
            int r2 = r2 + 3
            goto L29
        L4e:
            int r0 = r9 >> 6
            r0 = r0 & 31
            r0 = r0 | 192(0xc0, float:2.69E-43)
            byte r0 = (byte) r0
            r5[r2] = r0
            int r1 = r2 + 1
            r0 = r9 & 63
            r0 = r0 | r8
            byte r0 = (byte) r0
            r5[r1] = r0
            int r2 = r2 + 2
            goto L29
        L62:
            byte[] r0 = new byte[r2]
            java.lang.System.arraycopy(r5, r4, r0, r4, r2)
            r6.<init>(r0)
            r10.b = r6
            return
        L6d:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "string == null"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2372681Hnb.<init>(java.lang.String):void");
    }
}
