package Y;

import X.InterfaceC21185817oj;
import android.view.View;
import com.bytedance.android.live.recharge.exchange.saas.CashExchangeDialog;
import com.bytedance.android.live.recharge.exchange.saas.CashExchangeDialogNew;

/* loaded from: classes39.dex */
public class ACListenerS2S0200200_43 implements View.OnClickListener {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

    public static final void onClick$0(ACListenerS2S0200200_43 aCListenerS2S0200200_43, View view) {
        CashExchangeDialog.bindData$lambda$0(aCListenerS2S0200200_43.j2, aCListenerS2S0200200_43.j3, (CashExchangeDialog) aCListenerS2S0200200_43.l0, (InterfaceC21185817oj) aCListenerS2S0200200_43.l1, view);
    }

    public static final void onClick$1(ACListenerS2S0200200_43 aCListenerS2S0200200_43, View view) {
        CashExchangeDialog.bindData$lambda$1(aCListenerS2S0200200_43.j2, aCListenerS2S0200200_43.j3, (CashExchangeDialog) aCListenerS2S0200200_43.l0, (InterfaceC21185817oj) aCListenerS2S0200200_43.l1, view);
    }

    public static final void onClick$2(ACListenerS2S0200200_43 aCListenerS2S0200200_43, View view) {
        CashExchangeDialogNew.bindData$lambda$0(aCListenerS2S0200200_43.j2, aCListenerS2S0200200_43.j3, (CashExchangeDialogNew) aCListenerS2S0200200_43.l0, (InterfaceC21185817oj) aCListenerS2S0200200_43.l1, view);
    }

    public static final void onClick$3(ACListenerS2S0200200_43 aCListenerS2S0200200_43, View view) {
        CashExchangeDialogNew.bindData$lambda$1((InterfaceC21185817oj) aCListenerS2S0200200_43.l0, aCListenerS2S0200200_43.j2, aCListenerS2S0200200_43.j3, (CashExchangeDialogNew) aCListenerS2S0200200_43.l1, view);
    }

    public static final void onClick$4(ACListenerS2S0200200_43 aCListenerS2S0200200_43, View view) {
        CashExchangeDialogNew.bindData$lambda$2(aCListenerS2S0200200_43.j2, aCListenerS2S0200200_43.j3, (CashExchangeDialogNew) aCListenerS2S0200200_43.l0, (InterfaceC21185817oj) aCListenerS2S0200200_43.l1, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public ACListenerS2S0200200_43(long j, long j2, CashExchangeDialog cashExchangeDialog, InterfaceC21185817oj interfaceC21185817oj, int i) {
        this.$t = i;
        this.j2 = j;
        this.j3 = j2;
        this.l0 = cashExchangeDialog;
        this.l1 = interfaceC21185817oj;
    }

    public ACListenerS2S0200200_43(long j, long j2, InterfaceC21185817oj interfaceC21185817oj, CashExchangeDialogNew cashExchangeDialogNew, int i) {
        this.$t = i;
        switch (i) {
            case 2:
            case 4:
                this.j2 = j;
                this.j3 = j2;
                this.l0 = cashExchangeDialogNew;
                this.l1 = interfaceC21185817oj;
                break;
            case 3:
            default:
                this.l0 = interfaceC21185817oj;
                this.j2 = j;
                this.j3 = j2;
                this.l1 = cashExchangeDialogNew;
                break;
        }
    }
}
