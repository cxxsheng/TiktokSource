package X;

import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ByJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309720ByJ extends C0C1L {
    public final String LJFF;
    public int LJI;
    public int LJII;

    @Override // X.C0C1L
    public final String LJIIIZ() {
        if (C308510BwM.LIZJ(this.LJFF) == 1) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119362);
            Intrinsics.checkNotNull(strLJJIII);
            return strLJJIII;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119363);
        Intrinsics.checkNotNull(strLJJIII2);
        return strLJJIII2;
    }

    @Override // X.C0C1L
    public final int LIZLLL() {
        int iLIZJ = C308510BwM.LIZJ(this.LJFF);
        TeamFightContext.j.getClass();
        if (C306630BtK.LJ()) {
            if (iLIZJ == 1) {
                return R.drawable.__res_0x7f086cfc;
            }
            return R.drawable.__res_0x7f086cfa;
        }
        if (iLIZJ == 2) {
            return R.drawable.__res_0x7f086cfb;
        }
        return R.drawable.__res_0x7f086cfd;
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        TeamFightContext.j.getClass();
        if (C306630BtK.LJ()) {
            this.LIZ.updateTeamFightCamp(this.LJII, this.LJI, 0L, this.LJFF);
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119364));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C309720ByJ(InterfaceC310990C0w action, String userId) {
        int i;
        int iLJ;
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LJFF = userId;
        this.LJI = -1;
        if (C308510BwM.LIZJ(userId) == 1) {
            i = 2;
        } else {
            i = 1;
        }
        this.LJI = i;
        this.LJII = userId.length() != 0 ? 1 : 2;
        TeamFightContext.j.getClass();
        if (C306630BtK.LJ()) {
            iLJ = C1621630sBy.LJ(R.color.__res_0x7f061d41);
        } else {
            iLJ = C1621630sBy.LJ(R.color.__res_0x7f061d42);
        }
        this.LJ = iLJ;
    }
}
