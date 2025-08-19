package X;

/* renamed from: X.0yIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856570yIu implements InterfaceC1856640yJ1 {
    public final /* synthetic */ C1856530yIq LIZ;

    public C1856570yIu(C1856530yIq c1856530yIq) {
        this.LIZ = c1856530yIq;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0089 -> B:17:0x004a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a0 -> B:12:0x0039). Please report as a decompilation issue!!! */
    @Override // X.InterfaceC1856640yJ1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r10, java.util.List r11, java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getShareContactStoreSource$1$loadData$1
            if (r0 == 0) goto Lb8
            r7 = r13
            com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getShareContactStoreSource$1$loadData$1 r7 = (com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getShareContactStoreSource$1$loadData$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb8
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r4 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 2
            r5 = 1
            if (r0 == 0) goto La3
            if (r0 == r5) goto L72
            if (r0 != r6) goto Lbf
            int r10 = r7.I$0
            java.lang.Object r0 = r7.L$4
            java.lang.Object r3 = r7.L$3
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r2 = r7.L$2
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r12 = r7.L$1
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r11 = r7.L$0
            java.util.List r11 = (java.util.List) r11
            kotlin.ResultKt.throwOnFailure(r4)
        L39:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r1 = r4.booleanValue()
            if (r1 == 0) goto L4a
            boolean r1 = r2.contains(r0)
            if (r1 != 0) goto L4a
            r2.add(r0)
        L4a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r1 = r3.next()
            int r0 = r2.size()
            if (r0 >= r10) goto Lcd
            r0 = r1
            X.0Lr3 r0 = (X.C560020Lr3) r0
            r7.L$0 = r11
            r7.L$1 = r12
            r7.L$2 = r2
            r7.L$3 = r3
            r7.L$4 = r1
            r7.I$0 = r10
            r7.label = r5
            java.lang.Object r4 = com.ss.android.ugc.aweme.im.share.sharelist.data.TypeConvertorToolKt.LIZIZ(r0, r7)
            if (r4 != r8) goto L87
            return r8
        L72:
            int r10 = r7.I$0
            java.lang.Object r3 = r7.L$3
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r2 = r7.L$2
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r12 = r7.L$1
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r11 = r7.L$0
            java.util.List r11 = (java.util.List) r11
            kotlin.ResultKt.throwOnFailure(r4)
        L87:
            com.ss.android.ugc.aweme.im.service.model.IMContact r4 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r4
            if (r4 == 0) goto L4a
            r7.L$0 = r11
            r7.L$1 = r12
            r7.L$2 = r2
            r7.L$3 = r3
            r7.L$4 = r4
            r7.I$0 = r10
            r7.label = r6
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt.LIZ(r4, r11, r12, r7)
            if (r1 != r8) goto La0
            return r8
        La0:
            r0 = r4
            r4 = r1
            goto L39
        La3:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0yIq r0 = r9.LIZ
            java.util.List r0 = r0.LJ()
            if (r0 == 0) goto Lc9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r0.iterator()
            goto L4a
        Lb8:
            com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getShareContactStoreSource$1$loadData$1 r7 = new com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getShareContactStoreSource$1$loadData$1
            r7.<init>(r9, r13)
            goto L12
        Lbf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc7:
            if (r2 != 0) goto Lcd
        Lc9:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        Lcd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1856570yIu.LIZ(int, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
