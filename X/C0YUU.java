package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.SearchAdBottomBar;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YUU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YUU extends BaseSearchBottomPresenter {
    public Boolean LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public final void LJIIJ() {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public final void LJIILIIL() {
        this.LJIIJ = false;
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public final int LJFF() {
        if (LJII()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f060040);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f060035);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public final void LJIIL() {
        if (!AccountProxyService.userService().isLogin()) {
            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            Context context = this.LJ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            loginParamBuilder.setActivity((Activity) context);
            loginParamBuilder.setEnterFrom("general_search");
            loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0YUV
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i, int i2, Object obj) {
                    if (i == 1 && i2 == 1) {
                        C0YUU c0yuu = this.a;
                        c0yuu.getClass();
                        C0YUC.LIZ(c0yuu.LJI, c0yuu.LJIIL, Boolean.FALSE, new C0YUW(c0yuu));
                    }
                }
            });
            iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
            return;
        }
        C0YUC.LIZ(this.LJI, this.LJIIL, Boolean.FALSE, new C0YUW(this));
    }

    public final void LJIJ() {
        String clickedButtonColor;
        SearchAdBottomBar searchAdBottomBar = this.LIZ;
        DmtTextView bottomBarText = searchAdBottomBar.getBottomBarText();
        if (bottomBarText != null) {
            bottomBarText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        }
        DmtTextView bottomBarTitle = searchAdBottomBar.getBottomBarTitle();
        if (bottomBarTitle != null) {
            bottomBarTitle.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        }
        SimpleDraweeView bottomBarIcon = searchAdBottomBar.getBottomBarIcon();
        if (bottomBarIcon != null) {
            bottomBarIcon.setImageResource(LJ(true));
        }
        DmtTextView bottomBarText2 = searchAdBottomBar.getBottomBarText();
        if (bottomBarText2 != null) {
            bottomBarText2.setText(this.LJIILIIL);
        }
        AwemeRawAd awemeRawAd = this.LJI;
        if (awemeRawAd != null && (clickedButtonColor = awemeRawAd.getClickedButtonColor()) != null) {
            searchAdBottomBar.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(clickedButtonColor));
        }
        this.LJIIL = Boolean.TRUE;
        AwemeRawAd awemeRawAd2 = this.LJI;
        if (awemeRawAd2 != null) {
            awemeRawAd2.setAppointmentStatus(true);
        }
    }

    public final void LJIJI() {
        SearchAdBottomBar searchAdBottomBar = this.LIZ;
        DmtTextView bottomBarText = searchAdBottomBar.getBottomBarText();
        if (bottomBarText != null) {
            bottomBarText.setTextColor(this.LJIILL);
        }
        DmtTextView bottomBarTitle = searchAdBottomBar.getBottomBarTitle();
        if (bottomBarTitle != null) {
            bottomBarTitle.setTextColor(this.LJIILL);
        }
        SimpleDraweeView bottomBarIcon = searchAdBottomBar.getBottomBarIcon();
        if (bottomBarIcon != null) {
            bottomBarIcon.setImageResource(LJ(false));
        }
        searchAdBottomBar.setBackgroundColor(this.LJFF);
        DmtTextView bottomBarText2 = searchAdBottomBar.getBottomBarText();
        if (bottomBarText2 != null) {
            bottomBarText2.setText(this.LJIILJJIL);
        }
        this.LJIIL = Boolean.FALSE;
        AwemeRawAd awemeRawAd = this.LJI;
        if (awemeRawAd != null) {
            awemeRawAd.setAppointmentStatus(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public final int LJ(boolean z) {
        if (z) {
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f081f80);
            numValueOf.intValue();
            if (LJII()) {
                return numValueOf.intValue();
            }
            return R.drawable.__res_0x7f081f81;
        }
        return R.drawable.__res_0x7f081f7f;
    }

    public final void onAppointmentEvent(C0YUX event) {
        String liveGroupId;
        Intrinsics.checkNotNullParameter(event, "event");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
        if (awemeRawAdLIZIZ == null || (liveGroupId = awemeRawAdLIZIZ.getLiveGroupId()) == null || event.LIZIZ != Long.parseLong(liveGroupId) || Intrinsics.areEqual(Boolean.valueOf(event.LIZ), this.LJIIL)) {
            return;
        }
        if (event.LIZ) {
            LJIJ();
        } else {
            LJIJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YUU(SearchAdBottomBar searchAdBottomBar, Aweme aweme) throws Resources.NotFoundException {
        Boolean boolValueOf;
        String str;
        String clickedBtnText;
        String buttonText;
        super(searchAdBottomBar, aweme);
        Intrinsics.checkNotNullParameter(searchAdBottomBar, "searchAdBottomBar");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LJIIL = Boolean.FALSE;
        String string = this.LJ.getResources().getString(R.string.__res_0x7f1177d7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LJIILIIL = string;
        String string2 = this.LJ.getResources().getString(R.string.__res_0x7f1177d7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.LJIILJJIL = string2;
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.ConstTextInverse);
        AwemeRawAd awemeRawAd = this.LJI;
        if (awemeRawAd != null) {
            boolValueOf = Boolean.valueOf(awemeRawAd.getAppointmentStatus());
        } else {
            boolValueOf = null;
        }
        this.LJIIL = boolValueOf;
        AwemeRawAd awemeRawAd2 = this.LJI;
        if (awemeRawAd2 != null && (buttonText = awemeRawAd2.getButtonText()) != null) {
            this.LJIILJJIL = buttonText;
        }
        AwemeRawAd awemeRawAd3 = this.LJI;
        if (awemeRawAd3 != null && (clickedBtnText = awemeRawAd3.getClickedBtnText()) != null) {
            this.LJIILIIL = clickedBtnText;
        }
        ImageView bottomBarArrow = searchAdBottomBar.getBottomBarArrow();
        if (bottomBarArrow != null) {
            bottomBarArrow.setVisibility(8);
        }
        DmtTextView bottomBarTitle = searchAdBottomBar.getBottomBarTitle();
        if (bottomBarTitle != null) {
            bottomBarTitle.setVisibility(0);
        }
        DmtTextView bottomBarText = searchAdBottomBar.getBottomBarText();
        if (bottomBarText != null) {
            if (Intrinsics.areEqual(this.LJIIL, Boolean.TRUE)) {
                str = this.LJIILIIL;
            } else {
                str = this.LJIILJJIL;
            }
            bottomBarText.setText(str);
        }
        if (Intrinsics.areEqual(this.LJIIL, Boolean.TRUE)) {
            this.LJFF = LJFF();
        }
    }
}
