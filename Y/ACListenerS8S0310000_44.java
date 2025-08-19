package Y;

import X.C19MP;
import android.content.DialogInterface;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.BottomBarDiversionController;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionHelper;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class ACListenerS8S0310000_44 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static final void onClick$0(ACListenerS8S0310000_44 aCListenerS8S0310000_44, DialogInterface dialogInterface, int i) {
        Aweme aweme = (Aweme) aCListenerS8S0310000_44.l0;
        boolean z = ((Ref.BooleanRef) aCListenerS8S0310000_44.l1).element;
        boolean z2 = aCListenerS8S0310000_44.z3;
        C19MP c19mp = (C19MP) aCListenerS8S0310000_44.l2;
        Keva.getRepo("diversion_xg_repo").storeBoolean("diversion_checked", z);
        XiGuaDiversionCacheHelper.LJ(z);
        if (z) {
            BottomBarDiversionController.LIZLLL(1, 1);
            XiGuaDiversionCacheHelper.LIZLLL(1);
        } else if (z2) {
            BottomBarDiversionController.LIZLLL(1, 0);
            XiGuaDiversionCacheHelper.LIZLLL(0);
        }
        c19mp.LJIJJ(aweme, true, z);
        XiGuaDiversionHelper.LJ(z2);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS8S0310000_44 aCListenerS8S0310000_44, DialogInterface dialogInterface, int i) {
        Aweme aweme = (Aweme) aCListenerS8S0310000_44.l0;
        boolean z = ((Ref.BooleanRef) aCListenerS8S0310000_44.l1).element;
        boolean z2 = aCListenerS8S0310000_44.z3;
        C19MP c19mp = (C19MP) aCListenerS8S0310000_44.l2;
        Keva.getRepo("diversion_xg_repo").storeBoolean("diversion_checked", z);
        XiGuaDiversionCacheHelper.LJ(z);
        if (z) {
            BottomBarDiversionController.LIZLLL(1, 2);
            XiGuaDiversionCacheHelper.LIZLLL(2);
        } else if (z2) {
            BottomBarDiversionController.LIZLLL(1, 0);
            XiGuaDiversionCacheHelper.LIZLLL(0);
        }
        c19mp.LJ(aweme, true, z);
        XiGuaDiversionHelper.LJ(z2);
        dialogInterface.dismiss();
    }

    public ACListenerS8S0310000_44(Aweme aweme, Ref.BooleanRef booleanRef, boolean z, C19MP c19mp, int i) {
        this.$t = i;
        this.l0 = aweme;
        this.l1 = booleanRef;
        this.z3 = z;
        this.l2 = c19mp;
    }
}
