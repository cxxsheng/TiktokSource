package Y;

import android.view.View;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragmentV2;

/* loaded from: classes48.dex */
public class ACListenerS40S1100000_51 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void onClick$0(ACListenerS40S1100000_51 aCListenerS40S1100000_51, View view) {
        ((ProfileEditNicknameFragment) aCListenerS40S1100000_51.l1).lambda$doPreventEdit$6(aCListenerS40S1100000_51.s0, view);
    }

    public static final void onClick$1(ACListenerS40S1100000_51 aCListenerS40S1100000_51, View view) {
        ((ProfileEditNicknameFragmentV2) aCListenerS40S1100000_51.l1).lambda$doPreventEdit$6(aCListenerS40S1100000_51.s0, view);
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
        }
    }

    public ACListenerS40S1100000_51(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
