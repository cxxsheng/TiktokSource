package X;

import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528720pm7 extends LruCache<String, C1528710pm6> {
    public C1528720pm7(int i) {
        super(i);
    }

    public final void LIZ(String geckoUrl, C1528710pm6 resLoaderData) {
        Intrinsics.checkNotNullParameter(geckoUrl, "geckoUrl");
        Intrinsics.checkNotNullParameter(resLoaderData, "resLoaderData");
        if (resLoaderData.LJII && resLoaderData.LJI != null) {
            put(geckoUrl, resLoaderData);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0024 A[PHI: r2
      0x0024: PHI (r2v1 int) = (r2v0 int), (r2v5 int) binds: [B:16:0x0021, B:8:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.util.LruCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int sizeOf(java.lang.String r5, X.C1528710pm6 r6) {
        /*
            r4 = this;
            X.0pm6 r6 = (X.C1528710pm6) r6
            r3 = 0
            if (r6 == 0) goto L20
            byte[] r0 = r6.LJI
            if (r0 == 0) goto L20
            int r2 = r0.length
        La:
            java.lang.String r1 = r6.LJIIIZ
            if (r1 == 0) goto L24
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            byte[] r1 = r1.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length
        L1a:
            int r2 = r2 + r0
            if (r6 == 0) goto L1e
            r3 = 2
        L1e:
            int r2 = r2 + r3
            return r2
        L20:
            r2 = 0
            if (r6 == 0) goto L24
            goto La
        L24:
            r0 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1528720pm7.sizeOf(java.lang.Object, java.lang.Object):int");
    }
}
