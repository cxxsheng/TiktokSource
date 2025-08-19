package Y;

import android.content.DialogInterface;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment;

/* loaded from: classes48.dex */
public class ACListenerS79S1100000_51 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void onClick$0(ACListenerS79S1100000_51 aCListenerS79S1100000_51, DialogInterface dialogInterface, int i) {
        ((ProfileEditSignatureFragment) aCListenerS79S1100000_51.l1).lambda$showRiskInfoDialog$16(aCListenerS79S1100000_51.s0, dialogInterface, i);
    }

    public static final void onClick$1(ACListenerS79S1100000_51 aCListenerS79S1100000_51, DialogInterface dialogInterface, int i) {
        ((ProfileEditSignatureFragment) aCListenerS79S1100000_51.l1).lambda$showRiskInfoDialog$17(aCListenerS79S1100000_51.s0, dialogInterface, i);
    }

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

    public ACListenerS79S1100000_51(ProfileEditSignatureFragment profileEditSignatureFragment, String str, int i) {
        this.$t = i;
        this.l1 = profileEditSignatureFragment;
        this.s0 = str;
    }
}
