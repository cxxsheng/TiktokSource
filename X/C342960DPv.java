package X;

import Y.AObjectS147S0100000_7;
import Y.AObjectS68S0200000_7;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.commentfeed.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;

/* renamed from: X.0DPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342960DPv extends QPresenter {
    public C342950DPu a;
    public VerticalViewPager b;
    public MatchPurchaseParams c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MatchPurchaseParams matchPurchaseParams;
        C342950DPu c342950DPu = (C342950DPu) getQContext().vmOfActivity(C342950DPu.class);
        this.a = c342950DPu;
        if (qModel instanceof MatchPurchaseParams) {
            matchPurchaseParams = (MatchPurchaseParams) qModel;
        } else {
            matchPurchaseParams = null;
        }
        this.c = matchPurchaseParams;
        if (c342950DPu != null) {
            c342950DPu.Yk1(matchPurchaseParams);
        }
        this.b = (VerticalViewPager) getQuery().find(R.id.o0i).view();
        C342950DPu c342950DPu2 = this.a;
        if (c342950DPu2 != null) {
            c342950DPu2.d.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS68S0200000_7(c342950DPu2, this, 2));
            c342950DPu2.c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 82), true);
        }
    }
}
