package X;

import com.bytedance.android.live.browser.jsbridge.base.SelectMediaResultModel;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420230mx8 extends AbstractC1412230mkE<C1420240mx9, SelectMediaResultModel> {
    public Disposable a;

    public C1420230mx8() {
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.a = emptyDisposable;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
        this.a.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r13, com.bytedance.ies.web.jsbridge2.CallContext r14) {
        /*
            r12 = this;
            X.0mx9 r13 = (X.C1420240mx9) r13
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            android.content.Context r3 = r14.getContext()
            boolean r0 = r3 instanceof android.app.Activity
            if (r0 == 0) goto Ld4
            android.app.Activity r3 = (android.app.Activity) r3
            if (r3 == 0) goto Ld4
            java.lang.Class<com.bytedance.android.livehostapi.platform.IHostAction> r0 = com.bytedance.android.livehostapi.platform.IHostAction.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livehostapi.platform.IHostAction r2 = (com.bytedance.android.livehostapi.platform.IHostAction) r2
            java.lang.String r4 = r13.LJ()
            java.lang.Integer r0 = r13.LIZJ()
            r9 = 1
            if (r0 == 0) goto L8a
            int r5 = r0.intValue()
        L2f:
            java.lang.Integer r0 = r13.LIZLLL()
            if (r0 == 0) goto L87
            int r6 = r0.intValue()
        L39:
            java.lang.Integer r0 = r13.LIZ()
            if (r0 == 0) goto L83
            int r7 = r0.intValue()
        L43:
            java.lang.String r8 = r13.LIZIZ()
            java.lang.Integer r0 = r13.LJI()
            if (r0 == 0) goto L51
            int r9 = r0.intValue()
        L51:
            java.util.List r0 = r13.LJFF()
            if (r0 == 0) goto L63
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            kotlin.collections.CollectionsKt.toCollection(r0, r10)
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            if (r10 != 0) goto L68
        L63:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L68:
            java.lang.Boolean r1 = r13.LJIIIIZZ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            io.reactivex.Single r1 = r2.selectMedia(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r1 != 0) goto L8c
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "activity is not FragmentActivity"
            r1.<init>(r0)
            r12.finishWithFailure(r1)
            return
        L83:
            r7 = 60000(0xea60, float:8.4078E-41)
            goto L43
        L87:
            r6 = 10240(0x2800, float:1.4349E-41)
            goto L39
        L8a:
            r5 = 1
            goto L2f
        L8c:
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.computation()
            io.reactivex.Single r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS928S0100000_44 r2 = new kotlin.jvm.internal.ALambdaS928S0100000_44
            r0 = 0
            r2.<init>(r13, r0)
            Y.AFunctionS463S0100000_30 r1 = new Y.AFunctionS463S0100000_30
            r0 = 45
            r1.<init>(r2, r0)
            io.reactivex.Single r1 = r3.map(r1)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Single r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS928S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS928S0100000_44
            r0 = 1
            r1.<init>(r12, r0)
            Y.AConsumerS117S0100000_30 r3 = new Y.AConsumerS117S0100000_30
            r0 = 528(0x210, float:7.4E-43)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS914S0100000_30 r2 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 1150(0x47e, float:1.611E-42)
            r2.<init>(r12, r0)
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 528(0x210, float:7.4E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            java.lang.String r0 = "subscribe(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r12.a = r1
            return
        Ld4:
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "activity error"
            r1.<init>(r0)
            r12.finishWithFailure(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1420230mx8.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
