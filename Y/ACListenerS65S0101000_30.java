package Y;

import X.C1486070ofK;
import X.C929680aBv;
import X.InterfaceC1415590mpe;
import X.InterfaceC1417500msj;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.recharge.model.RechargeVerifyTraceStep;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes25.dex */
public class ACListenerS65S0101000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS65S0101000_30(int i, Object obj, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }

    public static final void onClick$0(ACListenerS65S0101000_30 aCListenerS65S0101000_30, DialogInterface dialogInterface, int i) {
        InterfaceC1415590mpe interfaceC1415590mpe = (InterfaceC1415590mpe) aCListenerS65S0101000_30.l0;
        if (interfaceC1415590mpe != null) {
            interfaceC1415590mpe.LIZ(0);
        }
        C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_CANCEL_CLICK, aCListenerS65S0101000_30.i1, "", "", "", MapsKt__MapsKt.emptyMap());
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS65S0101000_30 aCListenerS65S0101000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIZ().verifyForStartLive((Activity) aCListenerS65S0101000_30.l0, aCListenerS65S0101000_30.i1, "2", (Bundle) null, (InterfaceC1417500msj) null);
    }
}
