package Y;

import android.view.View;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog;

/* loaded from: classes39.dex */
public class ACListenerS265S0000000_43 implements View.OnClickListener {
    public final int $t;

    public static final void onClick$2(ACListenerS265S0000000_43 aCListenerS265S0000000_43, View view) {
    }

    public static final void onClick$3(ACListenerS265S0000000_43 aCListenerS265S0000000_43, View view) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                MultiAnchorTeamPkUserInviteDialog.initViews$lambda$16(view);
                break;
            case 1:
                view.setVisibility(8);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public ACListenerS265S0000000_43(int i) {
        this.$t = i;
    }
}
