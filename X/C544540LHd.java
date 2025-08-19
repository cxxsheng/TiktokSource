package X;

/* renamed from: X.0LHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544540LHd {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZ(java.lang.String r9, java.util.List r10, X.InterfaceC544550LHe r11, kotlin.coroutines.Continuation r12) {
        /*
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.openplatform.commonability.handler.IAbilityHandler$getUids$1
            if (r0 == 0) goto L62
            r3 = r12
            com.ss.android.ugc.aweme.openplatform.commonability.handler.IAbilityHandler$getUids$1 r3 = (com.ss.android.ugc.aweme.openplatform.commonability.handler.IAbilityHandler$getUids$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L62
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r8 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r5 = 0
            java.lang.String r6 = "IAbilityHandler"
            r1 = 1
            if (r0 == 0) goto L39
            if (r0 != r1) goto La3
            java.lang.Object r11 = r3.L$1
            X.0LHe r11 = (X.InterfaceC544550LHe) r11
            java.lang.Object r10 = r3.L$0
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.throwOnFailure(r8)
        L2d:
            java.util.HashMap r8 = (java.util.HashMap) r8
            r7 = 20001(0x4e21, float:2.8027E-41)
            if (r8 != 0) goto L68
            java.lang.String r0 = "Unknown,openid parse error"
            r11.LIZ(r7, r0, r5)
            return r5
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L4f
            java.lang.String r0 = "openid is empty"
            X.C535900KtF.LIZJ(r6, r0, r5)
            r1 = 20002(0x4e22, float:2.8029E-41)
            java.lang.String r0 = "Params parsing error, media resource type difference you pass"
            r11.LIZ(r1, r0, r5)
            return r5
        L4f:
            kotlin.Lazy<com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager> r0 = com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager.LIZ
            com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager r0 = X.C528110Kgg.LIZ()
            r3.L$0 = r10
            r3.L$1 = r11
            r3.label = r1
            java.lang.Object r8 = r0.LIZIZ(r9, r10, r3)
            if (r8 != r2) goto L2d
            return r2
        L62:
            com.ss.android.ugc.aweme.openplatform.commonability.handler.IAbilityHandler$getUids$1 r3 = new com.ss.android.ugc.aweme.openplatform.commonability.handler.IAbilityHandler$getUids$1
            r3.<init>(r12)
            goto L12
        L68:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.Iterator r3 = r10.iterator()
        L71:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r2 = r3.next()
            java.lang.Object r1 = r8.get(r2)
            X.0Kgh r1 = (X.C528120Kgh) r1
            if (r1 == 0) goto L97
            int r0 = r1.LIZ
            if (r0 != 0) goto L97
            java.lang.String r0 = r1.LIZIZ
            if (r0 == 0) goto L97
            int r0 = r0.length()
            if (r0 == 0) goto L97
            java.lang.String r0 = r1.LIZIZ
            r4.put(r2, r0)
            goto L71
        L97:
            java.lang.String r0 = "openid to secUid error"
            X.C535900KtF.LIZJ(r6, r0, r5)
            java.lang.String r0 = "Unknown,fetch user error"
            r11.LIZ(r7, r0, r5)
            return r5
        La2:
            return r4
        La3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C544540LHd.LIZ(java.lang.String, java.util.List, X.0LHe, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
