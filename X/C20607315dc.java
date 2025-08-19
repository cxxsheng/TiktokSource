package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthInterUserView;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthOperationView;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthSubjectView;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthViewMode;
import com.ss.android.ugc.aweme.openplatform.ui.AuthPageDialog;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20607315dc implements InterfaceC20608615dp {
    public final /* synthetic */ AuthPageDialog LIZ;

    @Override // X.InterfaceC20608615dp
    public final Integer LJI() {
        return Integer.valueOf(R.color.TextReverse3);
    }

    public C20607315dc(AuthPageDialog authPageDialog) {
        this.LIZ = authPageDialog;
    }

    @Override // X.InterfaceC20608615dp
    public final void LIZIZ(int i) {
        this.LIZ.showAuthInfoDialog(i);
    }

    @Override // X.InterfaceC20608615dp
    public final void LIZJ(final View view) {
        AuthJsbType authJsbType;
        final AuthPageDialog authPageDialog = this.LIZ;
        AuthLevelViewModel authLevelViewModel = authPageDialog.authLeveModel;
        if (authLevelViewModel != null) {
            authJsbType = authLevelViewModel.b;
        } else {
            authJsbType = null;
        }
        if (authJsbType == AuthJsbType.AUTH_NORMAL && !authPageDialog.isHorizontal && view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15df
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    int measuredHeight = view.getMeasuredHeight() - authPageDialog.getPortraitMaxHeight();
                    if (measuredHeight > 0) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                            layoutParams.height = 0;
                        }
                        View view2 = view;
                        C552300Leb.LIZLLL(view2, view2.getMeasuredHeight() - measuredHeight);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC20608615dp
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_w);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_n);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
            C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 8) {
            View view2 = new View(view.getContext());
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823"));
            view2.setVisibility(0);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, (int) UIUtils.dip2Px(view.getContext(), 0.5f));
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_y)).addView(view2, layoutParams);
            layoutParams.bottomToTop = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId();
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (int) UIUtils.dip2Px(view.getContext(), 16.0f));
        }
        LIZJ(view);
    }

    @Override // X.InterfaceC20608615dp
    public final View LIZ(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2724, viewGroup, false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        AuthPageDialog authPageDialog = this.LIZ;
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(authPageDialog.getContext(), 8.0f));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08161823"));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundDrawable(gradientDrawable);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC20608615dp
    public final void LJ(DuxButton dmtButton, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(dmtButton, "dmtButton");
        dmtButton.setEnabled(z);
        dmtButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.ConstTextInverse));
        if (z) {
            i = R.drawable.__res_0x7f084ad4;
        } else {
            i = R.drawable.__res_0x7f084ad7;
        }
        dmtButton.setBackgroundResource(i);
    }

    @Override // X.InterfaceC20608615dp
    public final DmtTextView LJII(LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        DmtTextView dmtTextView = new DmtTextView(viewGroup.getContext());
        dmtTextView.setText(this.LIZ.getString(R.string.__res_0x7f11650f));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF04498D"));
        dmtTextView.setTextSize(14.0f);
        dmtTextView.setGravity(17);
        return dmtTextView;
    }

    @Override // X.InterfaceC20608615dp
    public final View LJIIIIZZ(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2724, viewGroup, false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 8.0f));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08161823"));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(gradientDrawable);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC20608615dp
    public final void LJIIIZ(boolean z, ImageView authPrivacyCheckBox) {
        Intrinsics.checkNotNullParameter(authPrivacyCheckBox, "authPrivacyCheckBox");
        if (z) {
            authPrivacyCheckBox.setImageResource(R.drawable.__res_0x7f084aca);
            return;
        }
        try {
            Context context = authPrivacyCheckBox.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableLIZJ = C12ZW.LIZJ(context, R.drawable.__res_0x7f084acc);
            if (drawableLIZJ == null) {
                return;
            }
            authPrivacyCheckBox.setImageDrawable(drawableLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AuthPageDialog$showAuthPage$1$fragment$1", "updatePrivacyConfirmCheckBox", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC20608615dp
    public final View LJFF(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        ConstraintLayout.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d273b, viewGroup, false);
        AuthPageDialog authPageDialog = this.LIZ;
        AuthOperationView authOperationView = (AuthOperationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_t);
        AuthSubjectView authSubjectView = (AuthSubjectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a___res_0x7f0a0c98);
        AuthInterUserView authInterUserView = (AuthInterUserView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_n);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_2);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_v);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_y);
        AuthViewMode authViewMode = AuthViewMode.MODE_NEW_A_HALF;
        authOperationView.setMode(authViewMode);
        authOperationView.setAlwaysLight(true);
        authSubjectView.setMode(authViewMode);
        authSubjectView.setAlwaysLight(true);
        authInterUserView.setMode(authViewMode);
        authInterUserView.setAlwaysLight(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(authSubjectView.getAuthRightIconIV(), new ACListenerS40S0100000_2(this, 3297));
        AuthLevelViewModel authLevelViewModel = authPageDialog.authLeveModel;
        AuthJsbType authJsbType = null;
        if (authLevelViewModel != null) {
            authJsbType = authLevelViewModel.b;
        }
        if (authJsbType == AuthJsbType.AUTH_NORMAL && !authPageDialog.isHorizontal && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_x)) != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams2.height = -2;
        }
        int iDip2Px = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 20.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 16.0f);
        authOperationView.setPadding(iDip2Px, authOperationView.getPaddingTop(), iDip2Px, authOperationView.getPaddingBottom());
        textView.setPadding(iDip2Px, textView.getPaddingTop(), iDip2Px, textView.getPaddingBottom());
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(iDip2Px, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getPaddingTop(), iDip2Px, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getPaddingBottom());
        authSubjectView.setPadding(iDip2Px, authSubjectView.getPaddingTop(), iDip2Px, authSubjectView.getPaddingBottom());
        C1214150hak.LJIIIIZZ(authSubjectView, iDip2Px);
        C1214150hak.LJIIIIZZ(authInterUserView, iDip2Px2);
        C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 24.0f));
        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
            layoutParams.goneTopMargin = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 24.0f);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_z)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_v)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ww__res_0x7f0a95c6)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC20608615dp
    public final C20605215dH LIZLLL(C1GKG scopeBean, LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(scopeBean, "scopeBean");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNull(context);
        C20605215dH c20605215dH = new C20605215dH(context);
        c20605215dH.setAlwaysLight(true);
        c20605215dH.setMode(AuthViewMode.MODE_NEW_A_HALF);
        c20605215dH.setPadding(c20605215dH.getPaddingLeft(), (int) UIUtils.dip2Px(c20605215dH.getContext(), 16.0f), c20605215dH.getPaddingRight(), c20605215dH.getPaddingBottom());
        return c20605215dH;
    }
}
