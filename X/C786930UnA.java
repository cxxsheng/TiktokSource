package X;

/* renamed from: X.0UnA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786930UnA {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075 A[PHI: r2
      0x0075: PHI (r2v1 java.util.ArrayList) = (r2v0 java.util.ArrayList), (r2v4 java.util.ArrayList) binds: [B:9:0x0039, B:25:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set LIZ(com.ss.android.ugc.aweme.comment.CommentActionParams r5) {
        /*
            java.lang.String r0 = "actionParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            X.0Un5 r0 = X.C786880Un5.LIZ
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List<X.0UnB> r0 = X.C786880Un5.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
        L19:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r1 = r3.next()
            X.0UnB r1 = (X.InterfaceC786940UnB) r1
            boolean r0 = r1.LIZ(r5)
            if (r0 == 0) goto L19
            java.util.List r0 = r1.whiteList()
            r2.addAll(r0)
            goto L19
        L33:
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 != 0) goto L75
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r5.LJIIL
            r2 = 0
            if (r0 == 0) goto L89
            java.lang.String r3 = r0.getLongPanelStrategy()
        L44:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r5.LJIIL
            if (r0 == 0) goto L4c
            java.util.List r2 = r0.getCustomLongPanelConfig()
        L4c:
            java.lang.String r1 = "custom"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L58
            if (r2 != 0) goto L58
            java.lang.String r3 = "default"
        L58:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 != 0) goto L73
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = X.C786880Un5.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r2 = r0.get(r3)
            java.util.List r2 = (java.util.List) r2
            if (r2 != 0) goto L73
            X.0Un9 r0 = new X.0Un9
            r0.<init>()
            java.util.List r2 = r0.whiteList()
        L73:
            if (r2 == 0) goto L8b
        L75:
            java.util.Iterator r1 = r2.iterator()
        L79:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r1.next()
            if (r0 == 0) goto L79
            r4.add(r0)
            goto L79
        L89:
            r3 = r2
            goto L44
        L8b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C786930UnA.LIZ(com.ss.android.ugc.aweme.comment.CommentActionParams):java.util.Set");
    }
}
