package Y;

import X.C1621630sBy;
import X.C17Q7;
import X.C21166617ld;
import X.C21198317qk;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes39.dex */
public class ACListenerS210S0000000_43 implements DialogInterface.OnClickListener {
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
                dialogInterface.dismiss();
                break;
            case 5:
                dialogInterface.dismiss();
                break;
            case 6:
                dialogInterface.dismiss();
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                dialogInterface.dismiss();
                break;
            case 10:
                dialogInterface.dismiss();
                break;
        }
    }

    public ACListenerS210S0000000_43(int i) {
        this.$t = i;
    }

    public static final void onClick$7(ACListenerS210S0000000_43 aCListenerS210S0000000_43, DialogInterface dialogInterface, int i) {
        C17Q7.LIZJ(false);
        C21166617ld.LIZIZ("0");
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS210S0000000_43 aCListenerS210S0000000_43, DialogInterface dialogInterface, int i) {
        C17Q7.LIZJ(true);
        C21166617ld.LIZIZ(ProfileManager.VERSION);
        C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119260, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()), 0);
        dialogInterface.dismiss();
    }
}
