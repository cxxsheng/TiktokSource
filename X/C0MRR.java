package X;

import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: X.0MRR, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0MRR<DataType> implements C0LU6<DataType> {
    public abstract Object LJI(Continuation<? super Result<? extends List<? extends DataType>>> continuation);

    @Override // X.C0LU6
    public final void onInit() {
    }

    @Override // X.C0LU6
    public void onRelease() {
    }

    @Override // X.C0LU6
    public final Unit LIZIZ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Unit LIZJ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public Object LIZLLL(List list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public Object LJ(String str, List<? extends DataType> list, Continuation<? super C0LUF<DataType>> continuation) throws Exception {
        C0MQB.LIZIZ();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    @Override // X.C0LU6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(int r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableDataSource$onLoad$1
            if (r0 == 0) goto L4e
            r4 = r15
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableDataSource$onLoad$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableDataSource$onLoad$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L42
            if (r1 != r0) goto L69
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r4 = r3.m1875unboximpl()
        L28:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto L54
            X.0LUA r5 = new X.0LUA
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            r7 = 0
            r8 = 0
            java.lang.Throwable r10 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            r5.<init>(r6, r7, r8, r10)
            return r5
        L42:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r0
            java.lang.Object r4 = r11.LJI(r4)
            if (r4 != r2) goto L28
            return r2
        L4e:
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableDataSource$onLoad$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableDataSource$onLoad$1
            r4.<init>(r11, r15)
            goto L12
        L54:
            X.0LUA r3 = new X.0LUA
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto L5d
            r4 = 0
        L5d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.util.List r4 = (java.util.List) r4
            r2 = 0
            r0 = 0
            r3.<init>(r4, r2, r0)
            return r3
        L69:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MRR.LJFF(int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0LU6
    public Object LIZ(int i, String str, long j, Continuation continuation) throws Exception {
        C0MQB.LIZ();
        throw null;
    }
}
