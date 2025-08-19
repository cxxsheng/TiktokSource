package Y;

import X.C1440650nU4;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;

/* loaded from: classes6.dex */
public class ACListenerS70S1100000_13 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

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

    public ACListenerS70S1100000_13(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$0(ACListenerS70S1100000_13 aCListenerS70S1100000_13, DialogInterface dialogInterface, int i) {
        SmartRouter.buildRoute((FragmentActivity) aCListenerS70S1100000_13.l1, aCListenerS70S1100000_13.s0).open();
    }

    public static final void onClick$1(ACListenerS70S1100000_13 aCListenerS70S1100000_13, DialogInterface dialogInterface, int i) {
        C1440650nU4 c1440650nU4 = new C1440650nU4(aCListenerS70S1100000_13.s0);
        if (TextUtils.isEmpty(aCListenerS70S1100000_13.s0)) {
            c1440650nU4 = new C1440650nU4(((MyPandaFragment) aCListenerS70S1100000_13.l1).s);
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((MyPandaFragment) aCListenerS70S1100000_13.l1).getActivity(), "//webview");
        smartRouteBuildRoute.withParam("url", c1440650nU4.LJ());
        smartRouteBuildRoute.open();
    }
}
