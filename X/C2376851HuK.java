package X;

/* renamed from: X.1HuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376851HuK implements C1A6Y, Cloneable {
    public final String a;
    public final String b;

    @Override // X.C1A6Y
    public final String getName() {
        return this.a;
    }

    @Override // X.C1A6Y
    public final String getValue() {
        return this.b;
    }

    public final Object clone() {
        return super.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        C2376821HuH c2376821HuH;
        if (this instanceof InterfaceC2376891HuO) {
            c2376821HuH = ((InterfaceC2376891HuO) this).getBuffer();
        } else {
            c2376821HuH = new C2376821HuH(64);
            String name = getName();
            String value = getValue();
            int length = name.length() + 2;
            if (value != null) {
                length += value.length();
            }
            int length2 = c2376821HuH.LIZ.length;
            int i = c2376821HuH.LIZIZ;
            if (length > length2 - i) {
                c2376821HuH.LIZJ(i + length);
            }
            c2376821HuH.LIZIZ(name);
            c2376821HuH.LIZIZ(": ");
            if (value != null) {
                c2376821HuH.LIZIZ(value);
            }
        }
        return c2376821HuH.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    @Override // X.C1A6Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1A6V[] getElements() {
        /*
            r10 = this;
            java.lang.String r1 = r10.b
            r6 = 0
            if (r1 == 0) goto La0
            X.1HuH r5 = new X.1HuH
            int r0 = r1.length()
            r5.<init>(r0)
            r5.LIZIZ(r1)
            X.1HuN r4 = new X.1HuN
            int r0 = r1.length()
            r4.<init>(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L1f:
            int r1 = r4.LIZIZ
            int r0 = r4.LIZ
            if (r1 < r0) goto L32
            int r0 = r3.size()
            X.1A6V[] r0 = new X.C1A6V[r0]
            java.lang.Object[] r0 = r3.toArray(r0)
            X.1A6V[] r0 = (X.C1A6V[]) r0
            return r0
        L32:
            X.1HuM r2 = X.C2376841HuJ.LIZ(r5, r4)
            int r9 = r4.LIZIZ
            int r7 = r4.LIZ
            if (r9 >= r7) goto L55
            int r1 = r9 + (-1)
            char[] r0 = r5.LIZ
            char r0 = r0[r1]
            r8 = 44
            if (r0 == r8) goto L55
        L46:
            if (r9 >= r7) goto L57
            char[] r0 = r5.LIZ
            char r0 = r0[r9]
            boolean r0 = X.C2376831HuI.LIZ(r0)
            if (r0 == 0) goto L57
            int r9 = r9 + 1
            goto L46
        L55:
            r0 = 0
            goto L62
        L57:
            r4.LIZ(r9)
            int r1 = r4.LIZIZ
            int r0 = r4.LIZ
            if (r1 < r0) goto L77
            X.02Gx[] r0 = new X.InterfaceC603602Gx[r6]
        L62:
            java.lang.String r7 = r2.a
            java.lang.String r2 = r2.b
            X.1HuL r1 = new X.1HuL
            r1.<init>(r7, r2, r0)
            int r0 = r7.length()
            if (r0 != 0) goto L73
            if (r2 == 0) goto L1f
        L73:
            r3.add(r1)
            goto L1f
        L77:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L7c:
            int r1 = r4.LIZIZ
            int r0 = r4.LIZ
            if (r1 >= r0) goto L93
            X.1HuM r0 = X.C2376841HuJ.LIZ(r5, r4)
            r7.add(r0)
            int r0 = r4.LIZIZ
            int r1 = r0 + (-1)
            char[] r0 = r5.LIZ
            char r0 = r0[r1]
            if (r0 != r8) goto L7c
        L93:
            int r0 = r7.size()
            X.02Gx[] r0 = new X.InterfaceC603602Gx[r0]
            java.lang.Object[] r0 = r7.toArray(r0)
            X.02Gx[] r0 = (X.InterfaceC603602Gx[]) r0
            goto L62
        La0:
            X.1A6V[] r0 = new X.C1A6V[r6]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2376851HuK.getElements():X.1A6V[]");
    }

    public C2376851HuK(String str, String str2) {
        if (str != null) {
            this.a = str;
            this.b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
