package Y;

import X.C1552250qO4;
import android.content.DialogInterface;
import com.bytedance.ies.web.jsbridge.JsMsg;

/* loaded from: classes26.dex */
public class ACListenerS20S0210000_31 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final void onClick$0(ACListenerS20S0210000_31 aCListenerS20S0210000_31, DialogInterface dialogInterface, int i) {
        ((C1552250qO4) aCListenerS20S0210000_31.l1).LIZ((JsMsg) aCListenerS20S0210000_31.l0, aCListenerS20S0210000_31.z2);
    }

    public static final void onClick$1(ACListenerS20S0210000_31 aCListenerS20S0210000_31, DialogInterface dialogInterface, int i) {
        ((C1552250qO4) aCListenerS20S0210000_31.l1).LIZ((JsMsg) aCListenerS20S0210000_31.l0, !aCListenerS20S0210000_31.z2);
    }

    public ACListenerS20S0210000_31(C1552250qO4 c1552250qO4, JsMsg jsMsg, boolean z, int i) {
        this.$t = i;
        this.l1 = c1552250qO4;
        this.l0 = jsMsg;
        this.z2 = z;
    }
}
