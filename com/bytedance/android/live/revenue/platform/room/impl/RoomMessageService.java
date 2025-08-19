package com.bytedance.android.live.revenue.platform.room.impl;

import X.AbstractC1443570nYm;
import X.C0AHR;
import X.C1443580nYn;
import X.C1628370sMq;
import X.InterfaceC1628180sMX;
import X.InterfaceC1628390sMs;
import X.InterfaceC1628400sMt;
import X.InterfaceC1628430sMw;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import com.bytedance.android.live.revenue.core.util.AsyncService;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomMessageService extends AsyncService implements InterfaceC1641580si9, InterfaceC1628400sMt {
    public final InterfaceC1628390sMs d;
    public final C1628370sMq e;

    @Override // X.InterfaceC1641580si9
    public final Observable X40() {
        return this.e.X40();
    }

    @Override // com.bytedance.android.live.revenue.core.util.AsyncService, X.C07VH
    public final void onStop() {
        super.onStop();
        BehaviorSubject<AbstractC1443570nYm<InterfaceC1628180sMX>> behaviorSubject = this.e.a;
        C1443580nYn c1443580nYn = C1443580nYn.LIZ;
        behaviorSubject.onNext(c1443580nYn);
        this.e.a.onComplete();
        this.e.b.onNext(c1443580nYn);
        this.e.b.onComplete();
        this.e.c.clear();
        this.e.d.clear();
    }

    @Override // X.InterfaceC1628400sMt
    public final void EH(Function1<? super InterfaceC1628180sMX, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.e.EH(action);
    }

    @Override // X.InterfaceC1628400sMt
    public final void VS(Function1<? super InterfaceC1628430sMw, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.e.VS(action);
    }

    @Override // X.InterfaceC1641580si9
    public final void addInterceptor(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.e.addInterceptor(interceptor);
    }

    public RoomMessageService(InterfaceC1628390sMs messageManagerService) {
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        this.d = messageManagerService;
        this.e = new C1628370sMq();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    @Override // com.bytedance.android.live.revenue.core.util.AsyncService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService$onStartAsync$1
            if (r0 == 0) goto L5d
            r3 = r6
            com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService$onStartAsync$1 r3 = (com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService$onStartAsync$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5d
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L4b
            if (r0 != r1) goto L63
            java.lang.Object r3 = r3.L$0
            com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService r3 = (com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService) r3
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            X.0sMs r0 = r3.d
            X.0sMX r2 = r0.LJIIL()
            X.0sMq r0 = r3.e
            io.reactivex.subjects.BehaviorSubject<X.0nYm<X.0sMX>> r1 = r0.a
            X.0nYm r0 = X.C1579790r6U.LIZ(r2)
            r1.onNext(r0)
            X.0sMq r0 = r3.e
            io.reactivex.subjects.BehaviorSubject<X.0nYm<X.0sMw>> r1 = r0.b
            X.0sMs r0 = r3.d
            X.0sMw r0 = r0.D61()
            X.0nYm r0 = X.C1579790r6U.LIZ(r0)
            r1.onNext(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4b:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0sMs r0 = r5.d
            r3.L$0 = r5
            r3.label = r1
            java.lang.Object r0 = r0.LIZ(r3)
            if (r0 != r2) goto L5b
            return r2
        L5b:
            r3 = r5
            goto L26
        L5d:
            com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService$onStartAsync$1 r3 = new com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService$onStartAsync$1
            r3.<init>(r5, r6)
            goto L12
        L63:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1641580si9, X.InterfaceC1641590siA
    public final void n6(InterfaceC1638720sdX message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.e.n6(message, z);
    }

    @Override // X.InterfaceC1628450sMy
    public final <T extends InterfaceC1638720sdX> Observable<T> i91(C0AHR<T> desc, boolean z, String str) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return this.e.i91(desc, z, str);
    }
}
