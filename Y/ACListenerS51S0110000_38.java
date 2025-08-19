package Y;

import X.C10ZV;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther;
import com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment;

/* loaded from: classes33.dex */
public class ACListenerS51S0110000_38 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS51S0110000_38(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }

    public static final void onClick$0(ACListenerS51S0110000_38 aCListenerS51S0110000_38, DialogInterface dialogInterface, int i) {
        ((PandaHeaderFunctionFollowOther) aCListenerS51S0110000_38.l0).LJLJI(aCListenerS51S0110000_38.z1);
    }

    public static final void onClick$1(ACListenerS51S0110000_38 aCListenerS51S0110000_38, DialogInterface dialogInterface, int i) {
        ProfileSetSchoolFragment profileSetSchoolFragment = (ProfileSetSchoolFragment) aCListenerS51S0110000_38.l0;
        profileSetSchoolFragment.isShowingAlertDialog = false;
        if (aCListenerS51S0110000_38.z1) {
            profileSetSchoolFragment.dismiss();
        }
    }

    public static final void onClick$2(ACListenerS51S0110000_38 aCListenerS51S0110000_38, DialogInterface dialogInterface, int i) {
        ((C10ZV) aCListenerS51S0110000_38.l0).LJIIIZ(aCListenerS51S0110000_38.z1);
    }
}
