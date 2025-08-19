package X;

/* renamed from: X.15SH, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SH {
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d A[PHI: r1
      0x006d: PHI (r1v1 long) = (r1v0 long), (r1v6 long), (r1v6 long) binds: [B:32:0x006a, B:10:0x0021, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072 A[PHI: r1 r3
      0x0072: PHI (r1v2 long) = (r1v1 long), (r1v5 long), (r1v5 long) binds: [B:35:0x006f, B:15:0x0031, B:17:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r3v1 long) = (r3v0 long), (r3v4 long), (r3v4 long) binds: [B:35:0x006f, B:15:0x0031, B:17:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C20564915Si LIZIZ(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r12, com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r13, java.lang.String r14) {
        /*
            java.lang.String r0 = "checkedStat"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            long r10 = r12.getId()
            r7 = 0
            if (r13 == 0) goto L68
            java.lang.String r0 = r13.getProductId()
            if (r0 == 0) goto L68
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L68
            long r1 = r0.longValue()
        L1d:
            java.lang.String r0 = r13.getReferKolId()
            if (r0 == 0) goto L6d
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L6d
            long r3 = r0.longValue()
        L2d:
            java.lang.String r0 = r13.getShopId()
            if (r0 == 0) goto L72
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L72
            long r5 = r0.longValue()
        L3d:
            java.lang.String r0 = r13.getReferKolId()
            if (r0 == 0) goto L4d
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L4d
            long r7 = r0.longValue()
        L4d:
            X.0DMN r0 = X.C0DMN.LIZ
            r0.getClass()
            boolean r12 = X.C0DMN.LIZIZ()
            if (r13 == 0) goto L5f
            r0 = 0
            java.lang.String r13 = r13.getExtraStr(r0)
            if (r13 != 0) goto L61
        L5f:
            java.lang.String r13 = ""
        L61:
            X.15Si r0 = new X.15Si
            r9 = r14
            r0.<init>(r1, r3, r5, r7, r9, r10, r12, r13)
            return r0
        L68:
            r1 = 0
            if (r13 == 0) goto L6d
            goto L1d
        L6d:
            r3 = 0
            if (r13 == 0) goto L72
            goto L2d
        L72:
            r5 = 0
            if (r13 == 0) goto L4d
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15SH.LIZIZ(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, com.bytedance.android.shopping.anchorv3.comment.model.CommentParams, java.lang.String):X.15Si");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa A[PHI: r8
      0x00aa: PHI (r8v1 long) = (r8v0 long), (r8v4 long), (r8v4 long) binds: [B:33:0x00a7, B:17:0x0045, B:19:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C20564415Sd LIZ(com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r29, java.lang.String r30, long r31, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r33, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r34, long r35, java.util.List r37, java.lang.String r38, boolean r39, int r40, long r41) {
        /*
            java.lang.String r0 = "checkedStat"
            r3 = r33
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "checkedTag"
            r2 = r34
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r1 = "extra"
            r0 = r38
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            if (r29 == 0) goto Laf
            java.lang.String r1 = r29.getProductId()
            if (r1 == 0) goto Laf
            java.lang.Long r1 = kotlin.text.StringsKt.toLongOrNull(r1)
            if (r1 == 0) goto Laf
            long r4 = r1.longValue()
        L27:
            long r16 = r3.getId()
            long r18 = r2.getId()
            if (r29 == 0) goto La5
            java.lang.String r1 = r29.getShopId()
            if (r1 == 0) goto La5
            java.lang.Long r1 = kotlin.text.StringsKt.toLongOrNull(r1)
            if (r1 == 0) goto La5
            long r8 = r1.longValue()
        L41:
            java.lang.String r1 = r29.getReferKolId()
            if (r1 == 0) goto Laa
            java.lang.Long r1 = kotlin.text.StringsKt.toLongOrNull(r1)
            if (r1 == 0) goto Laa
            long r6 = r1.longValue()
        L51:
            java.lang.String r1 = r29.getReferKolId()
            if (r1 == 0) goto L60
            java.lang.Long r1 = kotlin.text.StringsKt.toLongOrNull(r1)
            if (r1 == 0) goto L60
            r1.longValue()
        L60:
            X.0DMN r1 = X.C0DMN.LIZ
            r1.getClass()
            boolean r11 = X.C0DMN.LIZIZ()
            r1 = 1
            X.15SO[] r3 = new X.C15SO[r1]
            X.15SO r2 = new X.15SO
            r2.<init>()
            r2.LIZIZ()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2.LIZ(r1)
            r1 = 0
            r3[r1] = r2
            java.util.List r26 = kotlin.collections.CollectionsKt.mutableListOf(r3)
            if (r29 == 0) goto La2
            int r23 = r29.getShowOrderStat()
        L86:
            boolean r22 = X.C0DS6.LIZ()
            X.15Sd r3 = new X.15Sd
            r29 = 2048(0x800, float:2.87E-42)
            r20 = r40
            r24 = r39
            r21 = r37
            r14 = r31
            r10 = r30
            r27 = r41
            r12 = r35
            r25 = r0
            r3.<init>(r4, r6, r8, r10, r11, r12, r14, r16, r18, r20, r21, r22, r23, r24, r25, r26, r27, r29)
            return r3
        La2:
            r23 = 0
            goto L86
        La5:
            r8 = 0
            if (r29 == 0) goto Laa
            goto L41
        Laa:
            r6 = 0
            if (r29 == 0) goto L60
            goto L51
        Laf:
            r4 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15SH.LIZ(com.bytedance.android.shopping.anchorv3.comment.model.CommentParams, java.lang.String, long, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, long, java.util.List, java.lang.String, boolean, int, long):X.15Sd");
    }
}
