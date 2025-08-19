package X;

import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0efD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101600efD implements C0LU9<String> {
    public final GroupMemberCommonDataSource LIZ;

    public C1101600efD(GroupMemberCommonDataSource allMemberDataSource) {
        Intrinsics.checkNotNullParameter(allMemberDataSource, "allMemberDataSource");
        this.LIZ = allMemberDataSource;
    }

    @Override // X.C0LU9
    public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU9
    public final Object LIZLLL(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.filter.NotInAllMemberListFilter$filter$1
            if (r0 == 0) goto L3f
            r4 = r7
            com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.filter.NotInAllMemberListFilter$filter$1 r4 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.filter.NotInAllMemberListFilter$filter$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L45
            java.lang.Object r6 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            java.util.Map r3 = (java.util.Map) r3
            boolean r0 = r3.containsKey(r6)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource r0 = r5.LIZ
            r4.L$0 = r6
            r4.label = r1
            java.lang.Object r3 = r0.LJII(r4)
            if (r3 != r2) goto L24
            return r2
        L3f:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.filter.NotInAllMemberListFilter$filter$1 r4 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.filter.NotInAllMemberListFilter$filter$1
            r4.<init>(r5, r7)
            goto L12
        L45:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1101600efD.LJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0LU9
    public final Object LIZJ(C0LUJ c0luj, List<? extends String> list, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU9
    public final /* bridge */ /* synthetic */ Object LIZ(C0LUJ c0luj, String str, Continuation continuation) {
        return LJ(str, continuation);
    }
}
