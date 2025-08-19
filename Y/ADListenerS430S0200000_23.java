package Y;

import X.C1000580c2H;
import X.C1006000cB1;
import X.C978470bSc;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ADListenerS430S0200000_23 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS430S0200000_23 aDListenerS430S0200000_23, DialogInterface dialogInterface) {
        Function0<Unit> function0 = ((C1000580c2H) aDListenerS430S0200000_23.l0).c.LIZIZ;
        if (function0 != null) {
            function0.invoke();
        }
        ((Function0) aDListenerS430S0200000_23.l1).invoke();
    }

    public static final void onDismiss$1(ADListenerS430S0200000_23 aDListenerS430S0200000_23, DialogInterface dialogInterface) {
        C1006000cB1 c1006000cB1 = (C1006000cB1) aDListenerS430S0200000_23.l0;
        C978470bSc c978470bSc = (C978470bSc) aDListenerS430S0200000_23.l1;
        if (c1006000cB1.M) {
            c978470bSc.LIZJ("click_method", "0", NearbyMonitorParameterType.CATEGORY);
            c978470bSc.LJ();
        }
        c1006000cB1.M = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ADListenerS430S0200000_23(Object obj, C1000580c2H c1000580c2H, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = c1000580c2H;
    }
}
