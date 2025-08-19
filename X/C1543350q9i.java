package X;

import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543350q9i extends BaseBulletTitleBarProvider {
    public C2142708Kw LJ;

    @Override // com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider, com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final IBulletViewProvider.IBulletTitleBar provideTitleBar() {
        C2142708Kw c2142708Kw = new C2142708Kw(getContext());
        this.LJ = c2142708Kw;
        return c2142708Kw;
    }

    @Override // com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider
    public final void LIZJ(BDXPageModel uiModel) {
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        ImageView shareView = LIZIZ().getShareView();
        if (shareView != null) {
            shareView.setVisibility(8);
        }
        ImageView reportView = LIZIZ().getReportView();
        if (reportView != null) {
            reportView.setVisibility(8);
        }
        ImageView moreButtonView = LIZIZ().getMoreButtonView();
        if (moreButtonView != null) {
            moreButtonView.setVisibility(8);
        }
        super.LIZJ(uiModel);
        LIZLLL(uiModel);
    }

    public final void LIZLLL(BDXPageModel uiModel) {
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        if (uiModel.getNavBarColor().getValue() != null) {
            Integer value = uiModel.getNavBarColor().getValue();
            if (value != null) {
                LIZIZ().getTitleBarRoot().setBackgroundColor(value.intValue());
            }
        } else {
            LIZIZ().getTitleBarRoot().setBackgroundResource(R.drawable.__res_0x7f085ba9);
        }
        TextView titleView = LIZIZ().getTitleView();
        if (titleView != null) {
            titleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a67));
        }
        Integer value2 = uiModel.getTitleColor().getValue();
        if (value2 != null) {
            int iIntValue = value2.intValue();
            TextView titleView2 = LIZIZ().getTitleView();
            if (titleView2 != null) {
                titleView2.setTextColor(iIntValue);
            }
        }
        TextView titleView3 = LIZIZ().getTitleView();
        if (titleView3 != null) {
            titleView3.setVisibility(0);
        }
        ImageView backView = LIZIZ().getBackView();
        if (backView != null) {
            backView.setImageResource(R.drawable.__res_0x7f085bb5);
        }
        ImageView closeAllView = LIZIZ().getCloseAllView();
        if (closeAllView != null) {
            closeAllView.setImageResource(R.drawable.__res_0x7f085bb8);
        }
        ImageView shareView = LIZIZ().getShareView();
        if (shareView != null) {
            shareView.setImageResource(R.drawable.__res_0x7f085bc0);
        }
        ImageView reportView = LIZIZ().getReportView();
        if (reportView != null) {
            reportView.setImageResource(R.drawable.__res_0x7f085bbd);
        }
        ImageView moreButtonView = LIZIZ().getMoreButtonView();
        if (moreButtonView != null) {
            moreButtonView.setImageResource(R.drawable.__res_0x7f085bba);
        }
    }
}
