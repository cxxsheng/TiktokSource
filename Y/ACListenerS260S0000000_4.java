package Y;

import android.view.View;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes45.dex */
public class ACListenerS260S0000000_4 implements View.OnClickListener {
    public final int $t;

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

    public ACListenerS260S0000000_4(int i) {
        this.$t = i;
    }

    public static final void onClick$0(ACListenerS260S0000000_4 aCListenerS260S0000000_4, View view) {
        SplashAdLogger.COMMON.d("SplashLoadMaskHelper", "on fake splash clicked");
    }

    public static final void onClick$1(ACListenerS260S0000000_4 aCListenerS260S0000000_4, View view) {
        DmtToast.makeNeutralToast(view.getContext(), R.string.__res_0x7f11705b).show();
    }
}
