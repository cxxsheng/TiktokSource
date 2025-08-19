package X;

/* renamed from: X.0tfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678470tfe {
    public static final C1678470tfe LIZ = new C1678470tfe();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0tfb, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List r12, kotlin.jvm.functions.Function0 r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$1
            if (r0 == 0) goto Lbb
            r6 = r15
            com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$1 r6 = (com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbb
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r9 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 2
            r10 = 1
            r4 = 0
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3 = 6
            if (r0 == 0) goto L51
            if (r0 == r10) goto L78
            if (r0 != r5) goto Ld0
            java.lang.Object r13 = r6.L$1
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            java.lang.Object r14 = r6.L$0
            java.lang.String r14 = (java.lang.String) r14
            kotlin.ResultKt.throwOnFailure(r9)
        L31:
            java.lang.Number r9 = (java.lang.Number) r9
            int r1 = r9.intValue()
            java.lang.Object r0 = r13.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc2
            java.util.concurrent.locks.ReentrantLock r0 = X.C2304261F1h.LIZ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            X.C2304261F1h.LIZJ(r3, r0, r14)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            return r0
        L51:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r0 = X.C2304261F1h.LIZIZ(r3, r14)
            if (r0 == 0) goto L5b
            return r0
        L5b:
            X.0tfb r2 = new X.0tfb
            r2.<init>()
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$feature$1 r0 = new com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$feature$1
            r0.<init>(r2, r14, r12, r4)
            r6.L$0 = r14
            r6.L$1 = r13
            r6.L$2 = r2
            r6.label = r10
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r9 != r7) goto L87
            return r7
        L78:
            java.lang.Object r2 = r6.L$2
            X.0tfb r2 = (X.C1678440tfb) r2
            java.lang.Object r13 = r6.L$1
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            java.lang.Object r14 = r6.L$0
            java.lang.String r14 = (java.lang.String) r14
            kotlin.ResultKt.throwOnFailure(r9)
        L87:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            java.lang.Object r0 = r13.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La3
            java.util.concurrent.locks.ReentrantLock r0 = X.C2304261F1h.LIZ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            X.C2304261F1h.LIZJ(r3, r0, r14)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            return r0
        La3:
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$color$1 r0 = new com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$color$1
            r0.<init>(r2, r14, r9, r4)
            r6.L$0 = r14
            r6.L$1 = r13
            r6.L$2 = r4
            r6.label = r5
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r9 != r7) goto L31
            return r7
        Lbb:
            com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$1 r6 = new com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$1
            r6.<init>(r11, r15)
            goto L12
        Lc2:
            java.util.concurrent.locks.ReentrantLock r0 = X.C2304261F1h.LIZ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            X.C2304261F1h.LIZJ(r3, r0, r14)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            return r0
        Ld0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1678470tfe.LIZ(java.util.List, kotlin.jvm.functions.Function0, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
