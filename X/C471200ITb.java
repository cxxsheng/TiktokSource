package X;

/* renamed from: X.0ITb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471200ITb {
    public static final C471200ITb LIZJ = new C471200ITb("main", true);
    public static final C471200ITb LIZLLL = new C471200ITb("background", false);
    public static final C471200ITb LJ = new C471200ITb("utility", false);
    public String LIZ;
    public Object LIZIZ;

    static {
        new C471200ITb("userInteractive", false);
        new C471200ITb("userInitiated", false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C471200ITb(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.<init>()
            java.lang.String r0 = ""
            r5.LIZ = r0
            r5.LIZ = r6
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ITd> r2 = X.C471190ITa.LIZ
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r1 = r6.toLowerCase(r3)
            java.lang.String r0 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r4 = r2.get(r1)
            if (r4 != 0) goto L3e
            java.lang.String r4 = r6.toLowerCase(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            int r0 = r4.hashCode()
            r3 = 0
            switch(r0) {
                case -1332194002: goto L4c;
                case -288953984: goto L5b;
                case -114978452: goto L6a;
                case 3343801: goto L7a;
                case 1544803905: goto L88;
                case 2090935863: goto L95;
                default: goto L30;
            }
        L30:
            if (r7 == 0) goto L46
            X.0ITZ r4 = new X.0ITZ
            r4.<init>(r6, r3)
        L37:
            java.lang.Object r0 = r2.putIfAbsent(r1, r4)
            if (r0 == 0) goto L3e
            r4 = r0
        L3e:
            java.lang.String r0 = "handlerCache.getOrPut(na…ter(name)\n        }\n    }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r5.LIZIZ = r4
            return
        L46:
            X.0XHO r4 = new X.0XHO
            r4.<init>(r6, r3)
            goto L37
        L4c:
            java.lang.String r0 = "background"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L30
            r0 = 10
            X.0ITd r4 = X.C471190ITa.LIZ(r0, r6, r7)
            goto L37
        L5b:
            java.lang.String r0 = "userinitiated"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L30
            r0 = -4
            X.0ITd r4 = X.C471190ITa.LIZ(r0, r6, r7)
            goto L37
        L6a:
            java.lang.String r0 = "utility"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L30
            r0 = 19
            X.0ITd r4 = X.C471190ITa.LIZ(r0, r6, r7)
            goto L37
        L7a:
            java.lang.String r0 = "main"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L30
            X.0ITY r4 = new X.0ITY
            r4.<init>()
            goto L37
        L88:
            java.lang.String r0 = "default"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L30
            X.0ITd r4 = X.C471190ITa.LIZ(r3, r6, r7)
            goto L37
        L95:
            java.lang.String r0 = "userinteractive"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L30
            r0 = -8
            X.0ITd r4 = X.C471190ITa.LIZ(r0, r6, r7)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C471200ITb.<init>(java.lang.String, boolean):void");
    }
}
