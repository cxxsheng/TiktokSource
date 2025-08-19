package X;

import android.app.Activity;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10aB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19312010aB implements InterfaceC19314010aV {
    public final /* synthetic */ InterfaceC19312310aE LIZ;
    public final /* synthetic */ C19311510a6 LIZIZ;
    public final /* synthetic */ AddMateExtraParams LIZJ;
    public final /* synthetic */ InterfaceC19311910aA<AddMateResponse> LIZLLL;
    public final /* synthetic */ Activity LJ;

    public final void LIZIZ() {
        RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel.triggerAddMatePanel.onShow");
        InterfaceC19312310aE interfaceC19312310aE = this.LIZ;
        if (interfaceC19312310aE != null) {
            interfaceC19312310aE.onDialogShow();
        }
    }

    @Override // X.InterfaceC19314010aV
    public final void onDismiss() {
        RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel.triggerAddMatePanel.onDismiss");
        InterfaceC19312310aE interfaceC19312310aE = this.LIZ;
        if (interfaceC19312310aE != null) {
            interfaceC19312310aE.onDialogDismiss();
        }
    }

    @Override // X.InterfaceC19314010aV
    public final void LIZ(C19312210aD dialogSubmitResult) {
        Intrinsics.checkNotNullParameter(dialogSubmitResult, "dialogSubmitResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerAddMatePanel.triggerAddMatePanel.onSubmit: dialogSubmitResult=");
        sb.append(dialogSubmitResult);
        RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb));
        C19311510a6 c19311510a6 = this.LIZIZ;
        String str = dialogSubmitResult.LIZJ;
        if (str == null) {
            str = "";
        }
        c19311510a6.LIZLLL = str;
        c19311510a6.LJ = TuplesKt.to(dialogSubmitResult.LIZ, Integer.valueOf(dialogSubmitResult.LIZIZ));
        c19311510a6.LJFF = dialogSubmitResult.LIZLLL;
        c19311510a6.LJI = dialogSubmitResult.LJ;
        final AddMateExtraParams addMateExtraParams = this.LIZJ;
        final InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA = this.LIZLLL;
        final Activity activity = this.LJ;
        MateOperator.LIZJ(c19311510a6, addMateExtraParams, new InterfaceC19311910aA<AddMateResponse>() { // from class: X.10a9
            public long LIZ;

            @Override // X.InterfaceC19311910aA
            public final void LIZIZ() {
                RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel.onSubmit.addOrAcceptMate.onRequestStart");
                InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA2 = interfaceC19311910aA;
                if (interfaceC19311910aA2 != null) {
                    interfaceC19311910aA2.LIZIZ();
                }
                this.LIZ = SystemClock.elapsedRealtime();
            }

            @Override // X.InterfaceC19311910aA
            public final void onRequestFailed(Throwable th) {
                String message;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("triggerAddMatePanel.onSubmit.addOrAcceptMate.onRequestFailed: error=");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb2.append(message);
                RelationLog.LIZ("Social_Relation_MateOperator", StringBuilderCache.release(sb2));
                InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA2 = interfaceC19311910aA;
                if (interfaceC19311910aA2 != null) {
                    interfaceC19311910aA2.onRequestFailed(th);
                }
            }

            @Override // X.InterfaceC19311910aA
            public final void LIZ(OperateMateResponse operateMateResponse) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("triggerAddMatePanel.onSubmit.addOrAcceptMate.onRequestSuccess: response=");
                sb2.append(operateMateResponse);
                RelationLog.i("Social_Relation_MateOperator", StringBuilderCache.release(sb2));
                InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA2 = interfaceC19311910aA;
                if (interfaceC19311910aA2 != null) {
                    interfaceC19311910aA2.LIZ(operateMateResponse);
                }
                if (SystemClock.elapsedRealtime() - this.LIZ <= 500) {
                    RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel.onSubmit.addOrAcceptMate.onRequestSuccess: showing OBD dialog");
                    C118W c118w = C118W.LIZIZ;
                    FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    AddMateExtraParams addMateExtraParams2 = addMateExtraParams;
                    c118w.LIZJ(supportFragmentManager, addMateExtraParams2.LJIIIIZZ, addMateExtraParams2.LJIIIZ);
                    return;
                }
                RelationLog.i("Social_Relation_MateOperator", "triggerAddMatePanel.onSubmit.addOrAcceptMate.onRequestSuccess: not showing OBD dialog, time elapsed > 500ms");
            }
        });
    }

    public C19312010aB(Activity activity, AddMateExtraParams addMateExtraParams, C19311510a6 c19311510a6, InterfaceC19312310aE interfaceC19312310aE, InterfaceC19311910aA interfaceC19311910aA) {
        this.LIZ = interfaceC19312310aE;
        this.LIZIZ = c19311510a6;
        this.LIZJ = addMateExtraParams;
        this.LIZLLL = interfaceC19311910aA;
        this.LJ = activity;
    }
}
