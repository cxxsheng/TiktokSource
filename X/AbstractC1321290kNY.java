package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1321290kNY extends FeedKtAsyncPresenter {
    public final int q = R.id.kk0;
    public final int r = R.color.__res_0x7f0601ad;
    public final int s = 13;

    /* renamed from: t, reason: collision with root package name */
    public final int f3168t = R.id.z0q;
    public final int u = R.color.__res_0x7f0601ad;
    public final int v = 13;
    public final int w = R.id.hqf;
    public final String x = "";
    public final int y = R.color.__res_0x7f060097;
    public final int z = 11;
    public final int A = R.id.f_a;
    public final int B = R.color.__res_0x7f060198;
    public final int C = 13;
    public final int D = R.id.kj8;
    public final int E = 16;
    public final int F = 16;
    public final int G = R.id.z0k;
    public final int H = R.drawable.__res_0x7f0814b7;
    public final int I = 16;

    /* renamed from: J, reason: collision with root package name */
    public final int f3167J = 16;

    public abstract String LJJJJLI();

    public abstract int LJJJJZ();

    public Integer LJJJLL() {
        return null;
    }

    public Integer LJJLI() {
        return null;
    }

    public boolean LJJLIIIJ() {
        return false;
    }

    public abstract void LJJLIIIJILLIZJL(EventMapBuilder eventMapBuilder);

    public String LJJJJLL() {
        return this.x;
    }

    public int LJJJLIIL() {
        return this.D;
    }

    public int LJJJZ() {
        return this.q;
    }

    public int LJJL() {
        return this.G;
    }

    public int LJJLIIIIJ() {
        return this.f3168t;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String aid;
        Long l;
        Intrinsics.checkNotNullParameter(view, "view");
        LeftBottomBarHelper.LIZ(getQuery(), LJJJLIIL(), Integer.valueOf(this.E), Integer.valueOf(this.F), LJJJJZ(), LJJJLL());
        LeftBottomBarHelper.LIZ(getQuery(), LJJL(), Integer.valueOf(this.I), Integer.valueOf(this.f3167J), this.H, LJJLI());
        AsyncQuery query = getQuery();
        int iLJJJZ = LJJJZ();
        int i = this.r;
        Intrinsics.checkNotNullParameter(query, "query");
        query.LJIIJ(iLJJJZ).LJJIIJZLJL(i);
        LeftBottomBarHelper.LIZJ(getQuery(), LJJJZ(), this.s);
        getQuery().LJIIJ(this.A);
        AsyncQuery query2 = getQuery();
        int i2 = this.A;
        int i3 = this.B;
        Intrinsics.checkNotNullParameter(query2, "query");
        query2.LJIIJ(i2).LJJIIJZLJL(i3);
        LeftBottomBarHelper.LIZJ(getQuery(), this.A, this.C);
        AsyncQuery query3 = getQuery();
        int iLJJLIIIIJ = LJJLIIIIJ();
        int i4 = this.u;
        Intrinsics.checkNotNullParameter(query3, "query");
        query3.LJIIJ(iLJJLIIIIJ).LJJIIJZLJL(i4);
        LeftBottomBarHelper.LIZJ(getQuery(), LJJLIIIIJ(), this.v);
        if (LJJLIIIJ()) {
            LeftBottomBarHelper.LIZIZ(getQuery(), this.w, LJJJJLL(), getQContext().context(), this.z, this.y);
        } else {
            getQuery().LJIIJ(this.w).LJJIJLIJ(8);
        }
        if (!TextUtils.isEmpty(LJJJJLI())) {
            String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(LJJLIIIIJ()).LJJIJL());
            String strLJJIIZ = C16EO.LJJIIZ(this.i, LJJIJLIJ());
            String str = "";
            if (strLJJIIZ == null) {
                strLJJIIZ = "";
            }
            String str2 = this.h;
            if (str2 != null) {
                str = str2;
            }
            String strLJJJJLI = LJJJJLI();
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                l = awemeLJJIJLIJ2.authorUserId;
            } else {
                l = null;
            }
            C1320800kMl.LJ(str, strLJJJJLI, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, new ALambdaS912S0100000_28(this, 113));
        }
    }
}
