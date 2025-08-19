package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D6I, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D6I {
    public C1D6K LIZ;
    public String LIZIZ;
    public final C2254471D5u LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1D6K LIZ() {
        /*
            r8 = this;
            X.1D6K r0 = r8.LIZ
            java.lang.String r4 = ""
            r7 = 1
            if (r0 == 0) goto L2d
            X.1D5u r0 = r8.LIZJ
            X.1D5v r0 = r0.LIZ
            X.1D6S r0 = r0.LIZIZ
            boolean r0 = r0.LIZ
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r8.LIZIZ
            X.1D6N r0 = X.C1D6N.LIZJ
            X.1D6Q r0 = r0.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1D6Z r0 = r0.LIZLLL
            java.lang.String r0 = r0.getUid()
            if (r0 != 0) goto L25
            r0 = r4
        L25:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lb6
        L2d:
            X.1D5u r6 = r8.LIZJ
            java.lang.String r0 = "ruleConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.1D5v r0 = r6.LIZ
            X.1D6S r0 = r0.LIZIZ
            boolean r0 = r0.LIZ
            if (r0 == 0) goto Lc5
            X.1D6N r0 = X.C1D6N.LIZJ
            X.1D6Q r0 = r0.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1D6Z r0 = r0.LIZLLL
            java.lang.String r5 = r0.getUid()
            if (r5 != 0) goto L4e
            r5 = r4
        L4e:
            int r0 = r5.length()
            if (r0 != 0) goto L56
            java.lang.String r5 = "unlogin"
        L56:
            X.1D5v r0 = r6.LIZ
            java.lang.String r2 = r0.LIZ
            java.lang.String r0 = "beatId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "beat_biz_"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.1D6O r3 = X.C20466914w4.LIZ(r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r5)
            java.lang.String r0 = "_"
            r2.append(r0)
            java.lang.String r1 = r6.LIZIZ
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r7 = r7 ^ r0
            if (r7 == 0) goto Lc0
            if (r1 == 0) goto Lc0
        L8a:
            r2.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "$this$withKeyPrefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.1D6K r0 = new X.1D6K
            r0.<init>(r3, r1)
            r8.LIZ = r0
            X.1D6N r0 = X.C1D6N.LIZJ
            X.1D6Q r0 = r0.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1D6Z r0 = r0.LIZLLL
            java.lang.String r0 = r0.getUid()
            if (r0 == 0) goto Lb4
            r4 = r0
        Lb4:
            r8.LIZIZ = r4
        Lb6:
            X.1D6K r1 = r8.LIZ
            if (r1 != 0) goto Lbf
            java.lang.String r0 = "_kv"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        Lbf:
            return r1
        Lc0:
            X.1D5Q r0 = r6.LIZJ
            java.lang.String r1 = r0.LIZ
            goto L8a
        Lc5:
            java.lang.String r5 = "did"
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1D6I.LIZ():X.1D6K");
    }

    public C1D6I(C2254471D5u config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZJ = config;
        this.LIZIZ = "";
    }
}
