package com.bytedance.android.live.profit.privilege.service;

import X.InterfaceC1628390sMs;
import X.InterfaceC1642330sjM;
import com.bytedance.android.live.revenue.core.util.AsyncService;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PrivilegePreloadService extends AsyncService {
    public final InterfaceC1642330sjM d;
    public final InterfaceC1628390sMs e;
    public final CompositeDisposable f;

    @Override // com.bytedance.android.live.revenue.core.util.AsyncService, X.C07VH
    public final void onStop() {
        super.onStop();
        this.f.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0sMW] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0A6f, java.lang.Object] */
    @Override // com.bytedance.android.live.revenue.core.util.AsyncService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService$onStartAsync$1
            if (r0 == 0) goto L9c
            r5 = r10
            com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService$onStartAsync$1 r5 = (com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService$onStartAsync$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r3 = r5.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            java.lang.String r4 = "PrivilegePreloadService"
            r1 = 1
            if (r0 == 0) goto L85
            if (r0 != r1) goto La3
            java.lang.Object r5 = r5.L$0
            com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService r5 = (com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService) r5
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            X.0sMs r1 = r5.e
            X.09hD r0 = X.C2481609hD.LIZIZ
            r0.getClass()
            com.bytedance.live.kmp.message.MessageDescriptorImpl r0 = X.C2481609hD.LJJIJLIJ
            java.lang.String r8 = r0.getName()
            io.reactivex.subjects.PublishSubject r7 = io.reactivex.subjects.PublishSubject.create()
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            X.0A6f r6 = new X.0A6f
            r6.<init>()
            X.0sMX r3 = r1.LJIIL()
            if (r3 == 0) goto L7f
            X.0sMW r2 = new X.0sMW
            r2.<init>()
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 3
            r1.<init>(r2, r0)
            io.reactivex.Observable r2 = r7.doOnSubscribe(r1)
            Y.AActionS73S1200000_32 r1 = new Y.AActionS73S1200000_32
            r0 = 0
            r1.<init>(r3, r6, r8, r0)
            io.reactivex.Observable r3 = r2.doOnDispose(r1)
            if (r3 == 0) goto L7f
            Y.AObjectS323S0100000_32 r2 = new Y.AObjectS323S0100000_32
            r0 = 0
            r2.<init>(r5, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 52
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
            if (r1 == 0) goto L7f
            io.reactivex.disposables.CompositeDisposable r0 = r5.f
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L7c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7f:
            java.lang.String r0 = "failed to listen message"
            com.bytedance.android.live.core.log.ALogger.e(r4, r0)
            goto L7c
        L85:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.String r0 = "service starting"
            com.bytedance.android.live.core.log.ALogger.w(r4, r0)
            X.0sMs r0 = r9.e
            r5.L$0 = r9
            r5.label = r1
            java.lang.Object r0 = r0.LIZ(r5)
            if (r0 != r2) goto L9a
            return r2
        L9a:
            r5 = r9
            goto L28
        L9c:
            com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService$onStartAsync$1 r5 = new com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService$onStartAsync$1
            r5.<init>(r9, r10)
            goto L12
        La3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public PrivilegePreloadService(InterfaceC1642330sjM roomDataService, InterfaceC1628390sMs messageManagerService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        this.d = roomDataService;
        this.e = messageManagerService;
        this.f = new CompositeDisposable();
    }
}
