package X;

/* renamed from: X.0VxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818680VxH {
    public static volatile boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0078 A[Catch: Exception -> 0x0092, all -> 0x00b8, LOOP:1: B:15:0x0072->B:17:0x0078, LOOP_END, TryCatch #1 {Exception -> 0x0092, blocks: (B:6:0x0016, B:8:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0059, B:14:0x0063, B:15:0x0072, B:17:0x0078, B:19:0x008b, B:18:0x0086), top: B:28:0x0016, outer: #0 }] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            boolean r0 = X.C818680VxH.LIZ
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            X.C818680VxH.LIZ = r0
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.element = r0
            r6 = 443(0x1bb, float:6.21E-43)
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            java.lang.String r2 = "bdp_miniapp_ab_test"
            java.lang.Class<X.0jBe> r1 = X.C1275470jBe.class
            r0 = 0
            java.lang.Object r0 = r3.getValueSafely(r2, r1, r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            X.0jBe r0 = (X.C1275470jBe) r0     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            java.lang.String r2 = r0.LIZJ     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            kotlin.text.Regex r1 = new kotlin.text.Regex     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            java.lang.String r0 = ","
            r1.<init>(r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            r0 = 0
            java.util.List r2 = r1.split(r2, r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            if (r0 != 0) goto L86
            int r0 = r2.size()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            java.util.ListIterator r1 = r2.listIterator(r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
        L47:
            boolean r0 = r1.hasPrevious()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            if (r0 == 0) goto L86
            java.lang.Object r0 = r1.previous()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            int r0 = r0.length()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            if (r0 == 0) goto L47
            int r0 = r1.nextIndex()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            int r0 = r0 + 1
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r2, r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
        L63:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            r2.<init>(r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
        L72:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            r2.add(r0)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            goto L72
        L86:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            goto L63
        L8b:
            java.util.List r1 = kotlin.jvm.internal.TypeIntrinsics.asMutableList(r2)     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            r5.element = r1     // Catch: java.lang.Exception -> L92 java.lang.Throwable -> Lb8
            goto La0
        L92:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.le.ta.all4.ttw15"
            java.lang.String r2 = "ru"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb8
            T r1 = r5.element
        La0:
            java.util.List r1 = (java.util.List) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.add(r0)
            X.0Uqo r0 = new X.0Uqo
            r0.<init>()
            com.ss.android.ugc.aweme.ttwebview.TTWebViewTask.c = r0
            X.0VxI r0 = new X.0VxI
            r0.<init>()
            com.ss.android.ugc.aweme.ttwebview.TTWebViewTask.d = r0
            return
        Lb8:
            r2 = move-exception
            T r1 = r5.element
            java.util.List r1 = (java.util.List) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.add(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C818680VxH.LIZ():void");
    }
}
