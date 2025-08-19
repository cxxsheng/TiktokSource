package Y;

import android.content.DialogInterface;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes52.dex */
public class ACListenerS201S0000000_6 implements DialogInterface.OnClickListener {
    public final int $t;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                dialogInterface.dismiss();
                break;
            case 1:
                dialogInterface.dismiss();
                break;
            case 2:
                dialogInterface.dismiss();
                break;
            case 3:
                dialogInterface.dismiss();
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                dialogInterface.dismiss();
                break;
            case 6:
                dialogInterface.dismiss();
                break;
            case 7:
                dialogInterface.dismiss();
                break;
            case 8:
                dialogInterface.dismiss();
                break;
            case 9:
                dialogInterface.dismiss();
                break;
            case 10:
                dialogInterface.dismiss();
                break;
        }
    }

    public ACListenerS201S0000000_6(int i) {
        this.$t = i;
    }

    public static final void onClick$4(ACListenerS201S0000000_6 aCListenerS201S0000000_6, DialogInterface dialogInterface, int i) {
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().W2(false);
        dialogInterface.dismiss();
    }
}
