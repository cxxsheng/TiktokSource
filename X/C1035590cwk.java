package X;

import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.LinkedHashMap;

/* renamed from: X.0cwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1035590cwk extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x2k);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.content);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingLeft(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingRight(), (int) UIUtils.dip2Px(getQContext().context(), 12.0f));
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        if (!(qModel2 instanceof C1064640dhb)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new LinearLayout.LayoutParams(-1, -2));
    }
}
