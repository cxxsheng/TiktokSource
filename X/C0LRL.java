package X;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRL, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0LRL<DATA> implements InterfaceC546900LQf<DATA>, InterfaceC547080LQx<DATA> {
    public final Function0<Unit> a;

    @Override // X.InterfaceC546900LQf
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC546900LQf
    public final void LIZJ() {
    }

    @Override // X.InterfaceC546900LQf
    public boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC546900LQf
    public final Object LJ(DATA data, List<? extends DATA> list, List<? extends DATA> list2, List<? extends DATA> list3, boolean z, Continuation<? super Boolean> continuation) {
        return LIZ(this, data, z, continuation);
    }

    public C0LRL(Function0<Unit> onFileNotExist) {
        Intrinsics.checkNotNullParameter(onFileNotExist, "onFileNotExist");
        this.a = onFileNotExist;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object LIZ(X.C0LRL r8, java.lang.Object r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof com.bytedance.creativex.mediaimport.view.internal.validator.ExistsPreValidator$preCheck$1
            if (r0 == 0) goto L5f
            r7 = r11
            com.bytedance.creativex.mediaimport.view.internal.validator.ExistsPreValidator$preCheck$1 r7 = (com.bytedance.creativex.mediaimport.view.internal.validator.ExistsPreValidator$preCheck$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5f
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L3d
            if (r0 != r5) goto L6a
            boolean r10 = r7.Z$0
            java.lang.Object r8 = r7.L$0
            X.0LRL r8 = (X.C0LRL) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L65
            if (r10 == 0) goto L37
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r8.a
            r0.invoke()
        L37:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L3d:
            kotlin.ResultKt.throwOnFailure(r1)
            android.net.Uri r4 = r8.Nq0(r9)
            java.lang.String r3 = r8.n71(r9)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.creativex.mediaimport.view.internal.validator.ExistsPreValidator$preCheck$2 r1 = new com.bytedance.creativex.mediaimport.view.internal.validator.ExistsPreValidator$preCheck$2
            r0 = 0
            r1.<init>(r3, r4, r0)
            r7.L$0 = r8
            r7.Z$0 = r10
            r7.label = r5
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r7)
            if (r1 != r6) goto L28
            return r6
        L5f:
            com.bytedance.creativex.mediaimport.view.internal.validator.ExistsPreValidator$preCheck$1 r7 = new com.bytedance.creativex.mediaimport.view.internal.validator.ExistsPreValidator$preCheck$1
            r7.<init>(r8, r11)
            goto L12
        L65:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r0
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LRL.LIZ(X.0LRL, java.lang.Object, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
