package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.10aC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19312110aC implements InterfaceC19314010aV {
    public final /* synthetic */ InterfaceC19312310aE LIZ;
    public final /* synthetic */ C19311510a6 LIZIZ;
    public final /* synthetic */ AddMateExtraParams LIZJ;
    public final /* synthetic */ Ref.BooleanRef LIZLLL;

    public final void LIZIZ() {
        RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel.triggerRemarkPanel.onShow");
        InterfaceC19312310aE interfaceC19312310aE = this.LIZ;
        if (interfaceC19312310aE != null) {
            interfaceC19312310aE.onDialogShow();
        }
        MateOperator.LJIIIZ(this.LIZIZ.LIZIZ, this.LIZJ, "show", "");
    }

    @Override // X.InterfaceC19314010aV
    public final void onDismiss() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerAddMatePanel.triggerRemarkPanel.onDismiss, isConfirm=");
        sb.append(this.LIZLLL.element);
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        InterfaceC19312310aE interfaceC19312310aE = this.LIZ;
        if (interfaceC19312310aE != null) {
            interfaceC19312310aE.onDialogDismiss();
        }
        if (!this.LIZLLL.element) {
            MateOperator.LJIIIZ(this.LIZIZ.LIZIZ, this.LIZJ, "click", "cancel");
        }
    }

    @Override // X.InterfaceC19314010aV
    public final void LIZ(C19312210aD dialogSubmitResult) {
        Intrinsics.checkNotNullParameter(dialogSubmitResult, "dialogSubmitResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerAddMatePanel.triggerRemarkPanel.onSubmit: dialogSubmitResult=");
        sb.append(dialogSubmitResult);
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        C19311510a6 c19311510a6 = this.LIZIZ;
        c19311510a6.LJ = TuplesKt.to(dialogSubmitResult.LIZ, Integer.valueOf(dialogSubmitResult.LIZIZ));
        MateOperator.LJIIL(c19311510a6, this.LIZJ, null);
        MateOperator.LJIIIZ(this.LIZIZ.LIZIZ, this.LIZJ, "click", "confirm");
        this.LIZLLL.element = true;
    }

    public C19312110aC(InterfaceC19312310aE interfaceC19312310aE, C19311510a6 c19311510a6, AddMateExtraParams addMateExtraParams, Ref.BooleanRef booleanRef) {
        this.LIZ = interfaceC19312310aE;
        this.LIZIZ = c19311510a6;
        this.LIZJ = addMateExtraParams;
        this.LIZLLL = booleanRef;
    }
}
