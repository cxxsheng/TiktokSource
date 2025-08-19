package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DPK implements C0DPR, SecKillCountDownTimer.CountDownTimerListener {
    public final C0DPJ a;
    public C0D9Z b;
    public C0DPP c;
    public SecKillCountDownTimer d;
    public int e;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        SecKillCountDownTimer secKillCountDownTimer = this.d;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.removeCountDownListener(this);
        }
        C0DPP c0dpp = this.c;
        if (c0dpp != null) {
            c0dpp.LIZIZ();
        }
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        this.a.LJFF(this.e, j);
    }

    public C0DPK(C0DPJ view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = new C0D9Z(this, null, null, "", "", "", "", "", null, "", null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList());
        this.e = -1;
    }

    @Override // X.C0DPR
    public final void LIZ(boolean z) {
        if (z) {
            ECResultDialogContentVO appointment_result_dialog = ECSettingKeys.getAPPOINTMENT_RESULT_DIALOG();
            C0DPP c0dpp = this.c;
            if (c0dpp != null) {
                c0dpp.LIZIZ();
            }
            if (appointment_result_dialog != null) {
                this.a.LIZLLL(appointment_result_dialog);
                return;
            }
            return;
        }
        this.a.LJIIIIZZ(Integer.valueOf(R.string.__res_0x7f112342), null);
    }

    @Override // X.C0DPR
    public final void LIZIZ(String str, boolean z) {
        C0DPP c0dpp;
        if (z && (c0dpp = this.c) != null) {
            c0dpp.LIZIZ();
        }
        C0DPJ c0dpj = this.a;
        if (str == null) {
            str = "";
        }
        c0dpj.LJIIIIZZ(null, str);
    }
}
