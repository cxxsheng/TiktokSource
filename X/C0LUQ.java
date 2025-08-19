package X;

/* renamed from: X.0LUQ, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0LUQ<DataType> implements C0LUP<DataType> {
    public abstract Object LIZIZ(String str);

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    @Override // X.C0LUP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r16, java.lang.String r17, long r18, kotlin.coroutines.Continuation r20) {
        /*
            r15 = this;
            r3 = r20
            r6 = r17
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableSearchSource$onSearch$1
            r5 = r15
            if (r0 == 0) goto L59
            r4 = r3
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableSearchSource$onSearch$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableSearchSource$onSearch$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L59
            int r2 = r2 - r1
            r4.label = r2
        L17:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L4b
            if (r1 != r0) goto L75
            java.lang.Object r6 = r4.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r11 = r3.m1875unboximpl()
        L31:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r11)
            if (r0 == 0) goto L5f
            X.0LUF r5 = new X.0LUF
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
            r8 = 0
            r9 = 0
            java.lang.Throwable r11 = kotlin.Result.m1869exceptionOrNullimpl(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            r5.<init>(r6, r7, r8, r9, r11)
            return r5
        L4b:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r6
            r4.label = r0
            java.lang.Object r11 = r5.LIZIZ(r6)
            if (r11 != r2) goto L31
            return r2
        L59:
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableSearchSource$onSearch$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableSearchSource$onSearch$1
            r4.<init>(r5, r3)
            goto L17
        L5f:
            X.0LUF r9 = new X.0LUF
            boolean r0 = kotlin.Result.m1872isFailureimpl(r11)
            if (r0 == 0) goto L68
            r11 = 0
        L68:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            java.util.List r11 = (java.util.List) r11
            r12 = 0
            r13 = 0
            r10 = r6
            r9.<init>(r10, r11, r12, r13)
            return r9
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LUQ.LIZ(int, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
