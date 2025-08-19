package Y;

import X.AnonymousClass1027;
import X.AnonymousClass1028;
import X.C19253410Dx;
import X.C855730Xaq;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction;
import io.reactivex.functions.Action;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class AActionS598S0100000_38 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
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
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public static final void run$2(AActionS598S0100000_38 aActionS598S0100000_38) {
        ((Function0) aActionS598S0100000_38.l0).invoke();
    }

    public static final void run$3(AActionS598S0100000_38 aActionS598S0100000_38) {
        ((Function0) aActionS598S0100000_38.l0).invoke();
    }

    public static final void run$4(AActionS598S0100000_38 aActionS598S0100000_38) {
        ((ProfileMoreTaIsFriendAction) aActionS598S0100000_38.l0).f = false;
    }

    public static final void run$0(AActionS598S0100000_38 aActionS598S0100000_38) {
        if (AnonymousClass1028.LIZ[((FavoritesMaintainAction) aActionS598S0100000_38.l0).ordinal()] == 1) {
            C19253410Dx.LJFF(null, true);
            C855730Xaq.LIZJ.LJFF(Boolean.TRUE);
        }
    }

    public static final void run$5(AActionS598S0100000_38 aActionS598S0100000_38) {
        ProfileCoverPreviewActivity profileCoverPreviewActivity = (ProfileCoverPreviewActivity) aActionS598S0100000_38.l0;
        profileCoverPreviewActivity.getClass();
        DmtToast.makeNeutralToast(profileCoverPreviewActivity, R.string.__res_0x7f117775).show();
    }

    public static final void run$1(AActionS598S0100000_38 aActionS598S0100000_38) {
        int i = AnonymousClass1027.LIZ[((FavoritesMaintainAction) aActionS598S0100000_38.l0).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C19253410Dx.LIZ.getClass();
                    MonitorUtils.monitorEvent("collects_update", C19253410Dx.LIZ(null, true), null, C19253410Dx.LIZJ(null));
                    C855730Xaq.LIZJ.LJFF(Boolean.TRUE);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C19253410Dx.LIZ.getClass();
            MonitorUtils.monitorEvent("collects_delete", C19253410Dx.LIZ(null, true), null, C19253410Dx.LIZJ(null));
            C855730Xaq.LIZJ.LJFF(null);
            return;
        }
        C19253410Dx.LJFF(null, true);
        C855730Xaq.LIZJ.LJFF(Boolean.TRUE);
    }

    public AActionS598S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
