package X;

import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0q9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543360q9j extends BaseBulletTitleBarProvider {
    public C2142808Kx LJ;

    @Override // com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider, com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final IBulletViewProvider.IBulletTitleBar provideTitleBar() {
        C2142808Kx c2142808Kx = new C2142808Kx(getContext());
        this.LJ = c2142808Kx;
        return c2142808Kx;
    }

    @Override // com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider
    public final void LIZJ(BDXPageModel bDXPageModel) {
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
        super.LIZJ(bDXPageModel);
        LIZLLL(bDXPageModel);
    }

    public final void LIZLLL(BDXPageModel bDXPageModel) {
        if (bDXPageModel.getNavBarColor().getValue() != null) {
            Integer value = bDXPageModel.getNavBarColor().getValue();
            if (value != null) {
                LIZIZ().getTitleBarRoot().setBackgroundColor(value.intValue());
            }
        } else {
            LIZIZ().getTitleBarRoot().setBackgroundResource(R.drawable.__res_0x7f0852d7);
        }
        TextView titleView = LIZIZ().getTitleView();
        if (titleView != null) {
            titleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06170e));
        }
        Integer value2 = bDXPageModel.getTitleColor().getValue();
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
            backView.setImageResource(R.drawable.__res_0x7f0852e3);
        }
        ImageView closeAllView = LIZIZ().getCloseAllView();
        if (closeAllView != null) {
            closeAllView.setImageResource(R.drawable.__res_0x7f0852e6);
        }
        ImageView shareView = LIZIZ().getShareView();
        if (shareView != null) {
            shareView.setImageResource(R.drawable.__res_0x7f0852ee);
        }
        ImageView reportView = LIZIZ().getReportView();
        if (reportView != null) {
            reportView.setImageResource(R.drawable.__res_0x7f0852eb);
        }
        ImageView moreButtonView = LIZIZ().getMoreButtonView();
        if (moreButtonView != null) {
            moreButtonView.setImageResource(R.drawable.__res_0x7f0852e8);
        }
    }
}
