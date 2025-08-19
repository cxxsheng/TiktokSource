package Y;

import X.C1457905gU;
import X.C2307071FCc;
import X.C2307081FCd;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ARunnableS11S1201000_50 implements Runnable {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS11S1201000_50 aRunnableS11S1201000_50) throws Resources.NotFoundException {
        C2307071FCc c2307071FCc = (C2307071FCc) aRunnableS11S1201000_50.l1;
        Integer num = (Integer) aRunnableS11S1201000_50.l2;
        int i = aRunnableS11S1201000_50.i3;
        String string = aRunnableS11S1201000_50.s0;
        c2307071FCc.getClass();
        int iIntValue = num.intValue();
        c2307071FCc.LJII = iIntValue;
        if (iIntValue <= 0 && i == 1) {
            FragmentActivity fragmentActivity = c2307071FCc.LJFF;
            String string2 = fragmentActivity.getResources().getString(R.string.__res_0x7f1173e8);
            CukaieToast.LJ.getClass();
            new CukaieToast(fragmentActivity, string2, 0, 3).LIZ();
            return;
        }
        if (!TextUtils.isEmpty(string)) {
            int i2 = c2307071FCc.LJII;
            Intrinsics.checkNotNullParameter(string, "string");
            c2307071FCc.LJII = i2;
        }
        C1457905gU c1457905gU = c2307071FCc.LIZ;
        if (c1457905gU == null) {
            return;
        }
        c1457905gU.setMaxTextCount(c2307071FCc.LJII);
    }

    public static final void run$1(ARunnableS11S1201000_50 aRunnableS11S1201000_50) throws Resources.NotFoundException {
        C2307081FCd c2307081FCd = (C2307081FCd) aRunnableS11S1201000_50.l1;
        Integer num = (Integer) aRunnableS11S1201000_50.l2;
        int i = aRunnableS11S1201000_50.i3;
        String string = aRunnableS11S1201000_50.s0;
        c2307081FCd.getClass();
        int iIntValue = num.intValue();
        c2307081FCd.LJII = iIntValue;
        if (iIntValue <= 0 && i == 1) {
            FragmentActivity fragmentActivity = c2307081FCd.LJFF;
            String string2 = fragmentActivity.getResources().getString(R.string.__res_0x7f1173e8);
            CukaieToast.LJ.getClass();
            new CukaieToast(fragmentActivity, string2, 0, 3).LIZ();
            return;
        }
        if (!TextUtils.isEmpty(string)) {
            int i2 = c2307081FCd.LJII;
            Intrinsics.checkNotNullParameter(string, "string");
            c2307081FCd.LJII = i2;
        }
        C1457905gU c1457905gU = c2307081FCd.LIZ;
        if (c1457905gU == null) {
            return;
        }
        c1457905gU.setMaxTextCount(c2307081FCd.LJII);
    }

    public ARunnableS11S1201000_50(int i, Object obj, Object obj2, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.l2 = obj2;
        this.i3 = i;
        this.s0 = str;
    }
}
