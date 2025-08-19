package Y;

import X.C1000480c27;
import X.C635702Tg;
import android.content.DialogInterface;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.NearbyHalfAnimFullDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ADListenerS709S0100000_23 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
        }
    }

    public ADListenerS709S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS709S0100000_23 aDListenerS709S0100000_23, DialogInterface dialogInterface) {
        ((NearbyHalfAnimFullDialog) aDListenerS709S0100000_23.l0).callback.onDismiss();
    }

    public static final void onDismiss$2(ADListenerS709S0100000_23 aDListenerS709S0100000_23, DialogInterface dialogInterface) {
        Function0 function0 = (Function0) aDListenerS709S0100000_23.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$1(ADListenerS709S0100000_23 aDListenerS709S0100000_23, DialogInterface dialogInterface) {
        C635702Tg.LIZ(((C1000480c27) aDListenerS709S0100000_23.l0).LIZJ.d, null);
        C1000480c27 c1000480c27 = (C1000480c27) aDListenerS709S0100000_23.l0;
        c1000480c27.LIZLLL = null;
        EventBusWrapper.unregister(c1000480c27);
    }
}
