package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.sharer.panelmodel.view.WrapSizeLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0dhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1064880dhz extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        C1064890di0 c1064890di0;
        C1069070dok c1069070dok;
        Map<QPresenter, QModel> map;
        boolean z = qModel instanceof C1069070dok;
        QModel qModel2 = null;
        if (z && (c1069070dok = (C1069070dok) qModel) != null && (map = c1069070dok.j) != null) {
            qModel2 = (QModel) ((LinkedHashMap) map).get(this);
        }
        if (!(qModel2 instanceof C1064890di0) || (c1064890di0 = (C1064890di0) qModel2) == null || !z) {
            return;
        }
        WrapSizeLinearLayout wrapSizeLinearLayout = (WrapSizeLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x2j);
        if (c1064890di0.n != -1) {
            wrapSizeLinearLayout.setBackground(getQContext().context().getResources().getDrawable(c1064890di0.n));
        }
        wrapSizeLinearLayout.setMaxHeight(c1064890di0.q);
        wrapSizeLinearLayout.setMinHeight(c1064890di0.r);
        wrapSizeLinearLayout.setMaxWidth(c1064890di0.o);
        wrapSizeLinearLayout.setMinWidth(c1064890di0.p);
    }
}
