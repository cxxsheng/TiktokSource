package X;

import com.GlobalProxyLancet;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0EcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372490EcG {
    public final MutableStateFlow<C370430EXm> LIZ;
    public final StateFlow<C370430EXm> LIZIZ;
    public final CoroutineScope LIZJ;

    public C372490EcG() {
        MutableStateFlow<C370430EXm> MutableStateFlow = StateFlowKt.MutableStateFlow(new C370430EXm(0));
        this.LIZ = MutableStateFlow;
        this.LIZIZ = FlowKt.asStateFlow(MutableStateFlow);
        this.LIZJ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, androidx.compose.runtime.snapshots.SnapshotStateList r19, kotlin.coroutines.Continuation r20) {
        /*
            r14 = this;
            r3 = r20
            r7 = r15
            r8 = r16
            r9 = r17
            r10 = r18
            r11 = r19
            boolean r0 = r3 instanceof com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$1
            if (r0 == 0) goto L94
            r5 = r3
            com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$1 r5 = (com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L94
            int r2 = r2 - r1
            r5.label = r2
        L1d:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L5e
            if (r0 != r4) goto L9a
            java.lang.Object r11 = r5.L$5
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r10 = r5.L$4
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r5.L$3
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r5.L$2
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r5.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r12 = r5.L$0
            X.0EcG r12 = (X.C372490EcG) r12
            kotlin.ResultKt.throwOnFailure(r1)
        L45:
            if (r1 == 0) goto L4b
            r0 = 0
            r11.add(r0, r1)
        L4b:
            kotlinx.coroutines.CoroutineScope r0 = r12.LIZJ
            r13 = 0
            com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$3 r6 = new com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$3
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r4 = 3
            r1 = r13
            r2 = r13
            r3 = r6
            r5 = r13
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5e:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.flow.MutableStateFlow<X.0EXm> r3 = r14.LIZ
        L63:
            java.lang.Object r2 = r3.getValue()
            r0 = r2
            X.0EXm r0 = (X.C370430EXm) r0
            java.lang.Boolean r1 = r0.LIZIZ
            X.0EXm r0 = new X.0EXm
            r0.<init>(r4, r1)
            boolean r0 = r3.compareAndSet(r2, r0)
            if (r0 == 0) goto L63
            com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService r0 = X.C384570Evk.LIZ
            r1 = 0
            if (r0 == 0) goto L92
            r5.L$0 = r14
            r5.L$1 = r7
            r5.L$2 = r8
            r5.L$3 = r9
            r5.L$4 = r10
            r5.L$5 = r11
            r5.label = r4
            r0.LJJIFFI()
            if (r6 != 0) goto L90
            return r6
        L90:
            r12 = r14
            goto L45
        L92:
            r12 = r14
            goto L4b
        L94:
            com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$1 r5 = new com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel$sendFeedback$1
            r5.<init>(r14, r3)
            goto L1d
        L9a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C372490EcG.LIZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.snapshots.SnapshotStateList, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
