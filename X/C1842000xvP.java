package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;

/* renamed from: X.0xvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842000xvP implements C0LU6<C1842040xvT> {
    public int LIZ;
    public int LIZIZ;

    @Override // X.C0LU6
    public final void onInit() {
    }

    @Override // X.C0LU6
    public final void onRelease() {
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
    public final Object LIZLLL(List list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Object LJ(String str, List<? extends C1842040xvT> list, Continuation<? super C0LUF<C1842040xvT>> continuation) {
        return new C0LUF(str, CollectionsKt__CollectionsKt.emptyList(), false, 0L);
    }

    @Override // X.C0LU6
    public final Object LJFF(int i, long j, Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 + 1;
            int i4 = ((int) j) + i3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 31532);
            sb.append(this.LIZ);
            sb.append("刷i=");
            sb.append(i2);
            sb.append("(cursor=");
            sb.append(j);
            sb.append(", pageSize=");
            sb.append(i);
            sb.append("): id=");
            sb.append(i4);
            arrayList.add(new C1842040xvT(i4, StringBuilderCache.release(sb)));
            i2 = i3;
        }
        boolean z = true;
        int i5 = this.LIZ + 1;
        this.LIZ = i5;
        if (i5 >= 5) {
            z = false;
        }
        return new C0LUA(arrayList, z, i + j, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    @Override // X.C0LU6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r12, java.lang.String r13, long r14, kotlin.coroutines.Continuation r16) {
        /*
            r11 = this;
            r3 = r16
            r6 = r13
            r9 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.picker.data.mock.TestDataSource1$onSearch$1
            if (r0 == 0) goto L82
            r4 = r3
            com.ss.android.ugc.aweme.im.picker.data.mock.TestDataSource1$onSearch$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.mock.TestDataSource1$onSearch$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L82
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L6a
            if (r1 != r0) goto L88
            int r12 = r4.I$0
            long r9 = r4.J$0
            java.lang.Object r6 = r4.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r4 = r4.L$0
            X.0xvP r4 = (X.C1842000xvP) r4
            kotlin.ResultKt.throwOnFailure(r3)
        L32:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r3 = 0
        L38:
            X.0xvT r2 = new X.0xvT
            int r3 = r3 + 1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "普通搜索的假数据: id="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r3, r0)
            r7.add(r2)
            r0 = 20
            if (r3 < r0) goto L38
            X.0LUF r5 = new X.0LUF
            int r0 = r4.LIZIZ
            int r1 = r0 + 1
            r4.LIZIZ = r1
            r0 = 5
            if (r1 >= r0) goto L68
            r8 = 1
        L62:
            long r0 = (long) r12
            long r9 = r9 + r0
            r5.<init>(r6, r7, r8, r9)
            return r5
        L68:
            r8 = 0
            goto L62
        L6a:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r11
            r4.L$1 = r6
            r4.J$0 = r9
            r4.I$0 = r12
            r4.label = r0
            r0 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
            if (r0 != r2) goto L80
            return r2
        L80:
            r4 = r11
            goto L32
        L82:
            com.ss.android.ugc.aweme.im.picker.data.mock.TestDataSource1$onSearch$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.mock.TestDataSource1$onSearch$1
            r4.<init>(r11, r3)
            goto L16
        L88:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1842000xvP.LIZ(int, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
