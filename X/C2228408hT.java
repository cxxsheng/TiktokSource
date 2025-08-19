package X;

import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchUpgrade;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2228408hT extends SearchCardBasePresenter {
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public void Y(SearchCardStaggerModel model) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(model, "model");
        Lazy lazy = VisualSearchUpgrade.LIZ;
        if (VisualSearchUpgrade.LIZ(model.P1) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c47)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(AppCompatResources.getDrawable(getQContext().context(), R.drawable.__res_0x7f085460));
        }
    }
}
