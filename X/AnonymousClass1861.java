package X;

/* JADX INFO: Add missing generic type declarations: [K] */
/* renamed from: X.1861, reason: invalid class name */
/* loaded from: classes39.dex */
public class AnonymousClass1861<K> extends AbstractC212705185s<K> {
    public final K a;
    public int b;
    public final /* synthetic */ AnonymousClass1862 c;

    @Override // X.InterfaceC212706185t
    public final K getElement() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // X.InterfaceC212706185t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getCount() {
        /*
            r5 = this;
            int r4 = r5.b
            r3 = -1
            if (r4 == r3) goto L17
            X.1862 r2 = r5.c
            int r0 = r2.LIZJ
            if (r4 >= r0) goto L17
            K r1 = r5.a
            java.lang.Object[] r0 = r2.LIZ
            r0 = r0[r4]
            boolean r0 = com.google.common.base.Objects.equal(r1, r0)
            if (r0 != 0) goto L21
        L17:
            X.1862 r1 = r5.c
            K r0 = r5.a
            int r0 = r1.LIZJ(r0)
            r5.b = r0
        L21:
            int r1 = r5.b
            if (r1 != r3) goto L27
            r0 = 0
            return r0
        L27:
            X.1862 r0 = r5.c
            int[] r0 = r0.LIZIZ
            r0 = r0[r1]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1861.getCount():int");
    }

    public AnonymousClass1861(AnonymousClass1862 anonymousClass1862, int i) {
        this.c = anonymousClass1862;
        this.a = (K) anonymousClass1862.LIZ[i];
        this.b = i;
    }
}
