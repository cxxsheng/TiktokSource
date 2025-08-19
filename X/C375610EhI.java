package X;

import Y.AConsumerS96S0100000_8;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.GroupMemberTagPageModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.ImFansGroupActiveApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375610EhI implements C0LU6<String> {
    public final String LIZ;
    public final Integer LIZIZ;
    public Disposable LIZJ;

    @Override // X.C0LU6
    public final void onInit() {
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
    public final void onRelease() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C0LU6
    public final Object LIZLLL(List list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    public C375610EhI(String conversationId, Integer num) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = num;
    }

    @Override // X.C0LU6
    public final Object LJ(String str, List<? extends String> list, Continuation<? super C0LUF<String>> continuation) {
        return new C0LUF(str, CollectionsKt__CollectionsKt.emptyList(), false, 0L);
    }

    public final Object LJI(int i, long j, Continuation continuation) {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ImFansGroupActiveApi.LIZ.getClass();
        this.LIZJ = ImFansGroupActiveApi.Companion.LIZ().getFansGroupActiveInfoPage(this.LIZ, Boxing.boxLong(j), null, null, null, null, null, null, null, this.LIZIZ, Boxing.boxInt(i), Boxing.boxInt(1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new Function1<GroupMemberTagPageModel, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.InactiveMemberSecUidDataSource$requestInactiveMember$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GroupMemberTagPageModel groupMemberTagPageModel) {
                GroupMemberTagPageModel groupMemberTagPageModel2 = groupMemberTagPageModel;
                Continuation<GroupMemberTagPageModel> continuation2 = safeContinuation;
                Result.m1866constructorimpl(groupMemberTagPageModel2);
                continuation2.resumeWith(groupMemberTagPageModel2);
                return Unit.INSTANCE;
            }
        }, 10), new AConsumerS96S0100000_8(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.InactiveMemberSecUidDataSource$requestInactiveMember$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Continuation<GroupMemberTagPageModel> continuation2 = safeContinuation;
                Intrinsics.checkNotNull(th2);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
                return Unit.INSTANCE;
            }
        }, 10));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0EhI] */
    @Override // X.C0LU6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(int r10, long r11, kotlin.coroutines.Continuation r13) {
        /*
            r9 = this;
            r6 = r11
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.InactiveMemberSecUidDataSource$onLoad$1
            if (r0 == 0) goto L23
            r3 = r13
            com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.InactiveMemberSecUidDataSource$onLoad$1 r3 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.InactiveMemberSecUidDataSource$onLoad$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L23
            int r2 = r2 - r1
            r3.label = r2
        L13:
            java.lang.Object r2 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r5 = 1
            if (r0 == 0) goto L31
            if (r0 != r5) goto L29
            long r6 = r3.J$0
            goto L3f
        L23:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.InactiveMemberSecUidDataSource$onLoad$1 r3 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.InactiveMemberSecUidDataSource$onLoad$1
            r3.<init>(r9, r13)
            goto L13
        L29:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L31:
            kotlin.ResultKt.throwOnFailure(r2)
            r3.J$0 = r6     // Catch: java.lang.Exception -> L98
            r3.label = r5     // Catch: java.lang.Exception -> L98
            java.lang.Object r2 = r9.LJI(r10, r6, r3)     // Catch: java.lang.Exception -> L98
            if (r2 != r1) goto L42
            return r1
        L3f:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L98
        L42:
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.GroupMemberTagPageModel r2 = (com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.GroupMemberTagPageModel) r2     // Catch: java.lang.Exception -> L98
            if (r2 == 0) goto L6b
            java.util.List r0 = r2.LJLIIL()
            if (r0 == 0) goto L6b
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r1 = r0.iterator()
        L55:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r1.next()
            X.0EhE r0 = (X.C375570EhE) r0
            java.lang.String r0 = r0.LIZ()
            if (r0 == 0) goto L55
            r4.add(r0)
            goto L55
        L6b:
            r4 = 0
        L6c:
            X.0LUA r3 = new X.0LUA
            if (r4 != 0) goto L74
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L74:
            if (r2 == 0) goto L96
            java.lang.Integer r0 = r2.getHasMore()
            if (r0 == 0) goto L96
            int r0 = r0.intValue()
            if (r0 != r5) goto L96
        L82:
            if (r2 == 0) goto L93
            java.lang.Long r0 = r2.getNextCursor()
            if (r0 == 0) goto L93
            long r6 = r0.longValue()
        L8e:
            r8 = 0
            r3.<init>(r4, r5, r6, r8)
            return r3
        L93:
            r6 = 0
            goto L8e
        L96:
            r5 = 0
            goto L82
        L98:
            r8 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.gr.im.bu.set.rem10.dat3.InactiveMemberSecUidDataSource"
            java.lang.String r2 = "olo"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_SETTING
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "InactiveMemberDataSource requestInactiveMember error: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            X.0LUA r3 = new X.0LUA
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
            r5 = 1
            r3.<init>(r4, r5, r6, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C375610EhI.LJFF(int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0LU6
    public final Object LIZ(int i, String str, long j, Continuation continuation) {
        return new C0LUF(str, CollectionsKt__CollectionsKt.emptyList(), false, 0L);
    }
}
