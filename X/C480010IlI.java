package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480010IlI {
    public final C480020IlJ LIZ;
    public final String LIZIZ;

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r2 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r4 = this;
            X.0IlJ r1 = r4.LIZ
            java.lang.String r0 = r1.LIZ
            int r0 = r0.length()
            if (r0 != 0) goto L4c
            r0 = 1
        Lb:
            r3 = 0
            if (r0 == 0) goto L21
            java.lang.String r2 = "mpid is empty!"
        L10:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "postJson->"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L21:
            java.lang.String r0 = r1.LIZIZ
            int r0 = r0.length()
            if (r0 != 0) goto L2c
            java.lang.String r2 = "session is empty!"
            goto L10
        L2c:
            X.0IlL r0 = r1.LIZLLL
            java.lang.String r0 = r0.LIZIZ
            int r0 = r0.length()
            if (r0 != 0) goto L4e
            java.lang.String r2 = "value is empty!"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "rankitem -> "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 == 0) goto L4e
            goto L10
        L4c:
            r0 = 0
            goto Lb
        L4e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C480010IlI.LIZ():java.lang.String");
    }

    public C480010IlI(C480020IlJ postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
        this.LIZIZ = "application/json; encoding=utf-8";
    }
}
