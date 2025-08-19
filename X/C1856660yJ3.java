package X;

import com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData;
import java.util.List;

/* renamed from: X.0yJ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856660yJ3 implements InterfaceC1856640yJ1 {
    public final /* synthetic */ List<ExternalContactData> LIZ;

    public C1856660yJ3(List<ExternalContactData> list) {
        this.LIZ = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0071 -> B:11:0x0036). Please report as a decompilation issue!!! */
    @Override // X.InterfaceC1856640yJ1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r8, java.util.List r9, java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getExternalDataSource$1$loadData$1
            if (r0 == 0) goto L83
            r5 = r11
            com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getExternalDataSource$1$loadData$1 r5 = (com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getExternalDataSource$1$loadData$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L83
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L74
            if (r0 != r4) goto L8a
            int r8 = r5.I$0
            java.lang.Object r2 = r5.L$4
            java.lang.Object r0 = r5.L$3
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r3 = r5.L$2
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r10 = r5.L$1
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r9 = r5.L$0
            java.util.List r9 = (java.util.List) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L36:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L47
            boolean r1 = r3.contains(r2)
            if (r1 != 0) goto L47
            r3.add(r2)
        L47:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L89
            java.lang.Object r2 = r0.next()
            int r1 = r3.size()
            if (r1 >= r8) goto L89
            com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData r2 = (com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData) r2
            com.ss.android.ugc.aweme.im.service.model.IMContact r2 = r2.toIMContact()
            if (r2 == 0) goto L47
            r5.L$0 = r9
            r5.L$1 = r10
            r5.L$2 = r3
            r5.L$3 = r0
            r5.L$4 = r2
            r5.I$0 = r8
            r5.label = r4
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt.LIZ(r2, r9, r10, r5)
            if (r1 != r6) goto L36
            return r6
        L74:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List<com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData> r0 = r7.LIZ
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
            goto L47
        L83:
            com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getExternalDataSource$1$loadData$1 r5 = new com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getExternalDataSource$1$loadData$1
            r5.<init>(r7, r11)
            goto L12
        L89:
            return r3
        L8a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1856660yJ3.LIZ(int, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
