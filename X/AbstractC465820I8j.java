package X;

import android.text.TextUtils;
import java.util.List;

/* renamed from: X.0I8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC465820I8j implements C0I9F {
    public AbstractC465820I8j LIZ;

    @Override // X.C0I9F
    public abstract String LIZ(String str);

    @Override // X.C0I9F
    public abstract void LIZIZ(String str, String str2);

    public abstract void LIZLLL(String[] strArr);

    public abstract String[] LJFF();

    public void LJ(List<String> list) {
        AbstractC465820I8j abstractC465820I8j = this.LIZ;
        if (abstractC465820I8j != null) {
            abstractC465820I8j.LJ(list);
        }
    }

    @Override // X.C0I9F
    public final String LIZJ(String str, String str2) {
        return (String) LJI(str, str2, new InterfaceC465830I8k<String>() { // from class: X.0I8i
            @Override // X.InterfaceC465830I8k
            public final String getCache() {
                return this.LIZ.LIZ("device_id");
            }

            @Override // X.InterfaceC465830I8k
            public final boolean LIZ(String str3) {
                return !TextUtils.isEmpty(str3);
            }

            @Override // X.InterfaceC465830I8k
            public final void LIZJ(String str3) {
                this.LIZ.LIZIZ("device_id", str3);
            }

            @Override // X.InterfaceC465830I8k
            public final boolean LIZIZ(String str3, String str4) {
                return C440250H8a.LJFF(str3, str4);
            }

            @Override // X.InterfaceC465830I8k
            public final String LIZLLL(String str3, String str4, AbstractC465820I8j abstractC465820I8j) {
                return abstractC465820I8j.LIZJ(str3, str4);
            }
        });
    }

    public final String LJII(String str, String str2) {
        return (String) LJI(str, str2, new InterfaceC465830I8k<String>() { // from class: X.0I8m
            @Override // X.InterfaceC465830I8k
            public final String getCache() {
                return this.LIZ.LIZ("clientudid");
            }

            @Override // X.InterfaceC465830I8k
            public final boolean LIZ(String str3) {
                return C440250H8a.LJII(str3);
            }

            @Override // X.InterfaceC465830I8k
            public final void LIZJ(String str3) {
                this.LIZ.LIZIZ("clientudid", str3);
            }

            @Override // X.InterfaceC465830I8k
            public final boolean LIZIZ(String str3, String str4) {
                return C440250H8a.LJFF(str3, str4);
            }

            @Override // X.InterfaceC465830I8k
            public final String LIZLLL(String str3, String str4, AbstractC465820I8j abstractC465820I8j) {
                return abstractC465820I8j.LJII(str3, str4);
            }
        });
    }

    public final String LJIIIIZZ(String str, String str2) {
        return (String) LJI(str, str2, new InterfaceC465830I8k<String>() { // from class: X.0I8l
            @Override // X.InterfaceC465830I8k
            public final String getCache() {
                return this.LIZ.LIZ("openudid");
            }

            @Override // X.InterfaceC465830I8k
            public final boolean LIZ(String str3) {
                return C440250H8a.LJII(str3);
            }

            @Override // X.InterfaceC465830I8k
            public final void LIZJ(String str3) {
                this.LIZ.LIZIZ("openudid", str3);
            }

            @Override // X.InterfaceC465830I8k
            public final boolean LIZIZ(String str3, String str4) {
                return C440250H8a.LJFF(str3, str4);
            }

            @Override // X.InterfaceC465830I8k
            public final String LIZLLL(String str3, String str4, AbstractC465820I8j abstractC465820I8j) {
                return abstractC465820I8j.LJIIIIZZ(str3, str4);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035 A[PHI: r6
      0x0035: PHI (r6v2 T) = (r6v4 T), (r6v0 T) binds: [B:17:0x0033, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LJI(T r5, T r6, X.InterfaceC465830I8k<T> r7) {
        /*
            r4 = this;
            X.0I8j r3 = r4.LIZ
            java.lang.Object r2 = r7.getCache()
            boolean r1 = r7.LIZ(r5)
            boolean r0 = r7.LIZ(r2)
            if (r1 != 0) goto L13
            if (r0 == 0) goto L13
            r5 = r2
        L13:
            if (r3 == 0) goto L23
            java.lang.Object r1 = r7.LIZLLL(r5, r6, r3)
            boolean r0 = r7.LIZIZ(r1, r2)
            if (r0 != 0) goto L22
            r7.LIZJ(r1)
        L22:
            return r1
        L23:
            if (r1 != 0) goto L39
            if (r0 != 0) goto L39
            boolean r0 = r7.LIZ(r6)
            if (r0 != 0) goto L35
        L2d:
            if (r1 == 0) goto L38
            boolean r0 = r7.LIZIZ(r6, r2)
            if (r0 != 0) goto L38
        L35:
            r7.LIZJ(r6)
        L38:
            return r6
        L39:
            r6 = r5
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC465820I8j.LJI(java.lang.Object, java.lang.Object, X.0I8k):java.lang.Object");
    }
}
