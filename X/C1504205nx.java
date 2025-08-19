package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.watchlater.quick.presenter.AbstractWatchLaterPresenter;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1504205nx extends AbstractWatchLaterPresenter {
    public int h;
    public final IAwemeService g = AwemeService.LJIJI();
    public int i = -1;

    @Override // com.ss.android.ugc.aweme.watchlater.quick.presenter.AbstractWatchLaterPresenter
    public final void T(FragmentActivity act) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<C1499305nA> nextLiveData2;
        Intrinsics.checkNotNullParameter(act, "act");
        C1499105n8 c1499105n8U = U();
        if (c1499105n8U != null && (nextLiveData2 = c1499105n8U.f1189m) != null) {
            nextLiveData2.observe(act, new C1177704cO(new ALambdaS475S0200000_2(this, act, 63)));
        }
        C1499105n8 c1499105n8U2 = U();
        if (c1499105n8U2 != null && (nextLiveData = c1499105n8U2.c) != null) {
            nextLiveData.observe(act, new C1177704cO(new ALambdaS886S0100000_2(this, 427)));
        }
    }
}
