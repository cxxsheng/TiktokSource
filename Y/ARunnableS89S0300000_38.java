package Y;

import X.C1069280dp5;
import X.C10XR;
import X.C10ZV;
import X.C1668590tPi;
import X.C19309610Zn;
import X.C19442610vF;
import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes33.dex */
public class ARunnableS89S0300000_38 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS89S0300000_38 aRunnableS89S0300000_38) {
        FollowAndMessageBlock followAndMessageBlock = (FollowAndMessageBlock) aRunnableS89S0300000_38.l0;
        User user = (User) aRunnableS89S0300000_38.l1;
        C19309610Zn c19309610Zn = (C19309610Zn) aRunnableS89S0300000_38.l2;
        followAndMessageBlock.getClass();
        followAndMessageBlock.LJIIIZ(user, c19309610Zn.LIZ);
    }

    public static final void run$2(ARunnableS89S0300000_38 aRunnableS89S0300000_38) {
        C19442610vF c19442610vF = (C19442610vF) aRunnableS89S0300000_38.l0;
        User user = (User) aRunnableS89S0300000_38.l1;
        C19309610Zn c19309610Zn = (C19309610Zn) aRunnableS89S0300000_38.l2;
        c19442610vF.getClass();
        c19442610vF.LJIIIZ(user, c19309610Zn.LIZ);
    }

    public static final void run$1(ARunnableS89S0300000_38 aRunnableS89S0300000_38) {
        C10ZV c10zv = (C10ZV) aRunnableS89S0300000_38.l0;
        Activity activity = (Activity) aRunnableS89S0300000_38.l1;
        View view = (View) aRunnableS89S0300000_38.l2;
        c10zv.getClass();
        C1668590tPi c1668590tPi = new C1668590tPi(activity);
        c1668590tPi.LJIIJJI = R.string.__res_0x7f111e9e;
        c1668590tPi.LJIJI = true;
        c1668590tPi.LJ = false;
        c1668590tPi.LJIL = false;
        C10XR c10xr = new C10XR(c1668590tPi);
        c10zv.R = c10xr;
        c10xr.LJIIIZ();
        int iLJ = c10zv.R.LJ();
        int width = view.getWidth();
        if (C1069280dp5.LIZ(c10zv.LJIILIIL())) {
            c10zv.R.LJIIL(view, 48, iLJ - (width / 2.0f), -(iLJ - width));
        } else if (iLJ > width) {
            c10zv.R.LJIIL(view, 48, (iLJ - (width / 2.0f)) - UnitUtils.dp2px(24.0d), -(iLJ - width));
        } else {
            c10zv.R.LJIILIIL(view, 48, true);
        }
    }

    public ARunnableS89S0300000_38(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
