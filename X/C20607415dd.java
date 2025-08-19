package X;

import Y.ACListenerS40S0100000_2;
import Y.ADListenerS722S0100000_42;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthInterUserView;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthOperationView;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthSubjectView;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthViewMode;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20607415dd implements InterfaceC20608615dp {
    public final /* synthetic */ AwemeAuthorizedActivity LIZ;

    @Override // X.InterfaceC20608615dp
    public final void LIZJ(View view) {
    }

    @Override // X.InterfaceC20608615dp
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC20608615dp
    public final Integer LJI() {
        return Integer.valueOf(R.color.__res_0x7f060198);
    }

    public C20607415dd(AwemeAuthorizedActivity awemeAuthorizedActivity) {
        this.LIZ = awemeAuthorizedActivity;
    }

    @Override // X.InterfaceC20608615dp
    public final void LIZIZ(int i) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
        duxAlertDialogBuilder.title(R.string.__res_0x7f1164fd);
        duxAlertDialogBuilder.message(R.string.__res_0x7f11650a);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "知道了", new DialogInterface.OnClickListener() { // from class: X.15de
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCancelable(true);
        duxAlertDialogLIZ.setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogLIZ, new ADListenerS722S0100000_42(this.LIZ, 14));
        if (!this.LIZ.isFinishing()) {
            AuthLevelViewModel authLevelViewModel = this.LIZ.authLevelViewModel;
            if (authLevelViewModel != null) {
                authLevelViewModel.yl1("aweme_auth_question_info_push_show", null, false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
        }
    }

    @Override // X.InterfaceC20608615dp
    public final View LIZ(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2734, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f084ad0);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC20608615dp
    public final View LJIIIIZZ(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2734, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f084ad0);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC20608615dp
    public final void LJIIIZ(boolean z, ImageView authPrivacyCheckBox) {
        int i;
        Intrinsics.checkNotNullParameter(authPrivacyCheckBox, "authPrivacyCheckBox");
        if (z) {
            i = R.drawable.__res_0x7f084aca;
        } else {
            i = R.drawable.__res_0x7f084acc;
        }
        authPrivacyCheckBox.setImageResource(i);
    }

    @Override // X.InterfaceC20608615dp
    public final void LJ(DuxButton dmtButton, boolean z) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(dmtButton, "dmtButton");
        dmtButton.setEnabled(z);
        if (z) {
            i = R.drawable.__res_0x7f084ad4;
        } else {
            i = R.drawable.__res_0x7f084ad5;
        }
        dmtButton.setBackgroundResource(i);
        Resources resources = this.LIZ.getResources();
        if (z) {
            i2 = R.color.ConstTextInverse;
        } else {
            i2 = R.color.__res_0x7f060187;
        }
        dmtButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
    }

    @Override // X.InterfaceC20608615dp
    public final DmtTextView LJII(LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        DmtTextView dmtTextView = new DmtTextView(viewGroup.getContext());
        dmtTextView.setText(this.LIZ.getString(R.string.__res_0x7f11650f));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f0601f2));
        dmtTextView.setTextSize(14.0f);
        dmtTextView.setGravity(17);
        return dmtTextView;
    }

    @Override // X.InterfaceC20608615dp
    public final View LJFF(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d273b, viewGroup, false);
        AuthOperationView authOperationView = (AuthOperationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_t);
        AuthSubjectView authSubjectView = (AuthSubjectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a___res_0x7f0a0c98);
        AuthInterUserView authInterUserView = (AuthInterUserView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_n);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_w);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_v);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_y);
        AuthViewMode authViewMode = AuthViewMode.MODE_NEW_A;
        authOperationView.setMode(authViewMode);
        authSubjectView.setMode(authViewMode);
        authInterUserView.setMode(authViewMode);
        int iDip2Px = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 32.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 48.0f);
        authOperationView.setPadding(iDip2Px, authOperationView.getPaddingTop(), iDip2Px, authOperationView.getPaddingBottom());
        textView.setPadding(iDip2Px, textView.getPaddingTop(), iDip2Px, textView.getPaddingBottom());
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(iDip2Px, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingTop(), iDip2Px, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingBottom());
        authSubjectView.setPadding(iDip2Px, authSubjectView.getPaddingTop(), iDip2Px, authSubjectView.getPaddingBottom());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(authSubjectView.getAuthRightIconIV(), new ACListenerS40S0100000_2(this, 3284));
        ViewGroup.LayoutParams layoutParams = authSubjectView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iDip2Px;
        C1214150hak.LJIIIIZZ(authInterUserView, iDip2Px2);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = 0;
        layoutParams3.goneTopMargin = iDip2Px;
        C1214150hak.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_1), iDip2Px2);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC20608615dp
    public final C20605215dH LIZLLL(C1GKG scopeBean, LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(scopeBean, "scopeBean");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20605215dH c20605215dH = new C20605215dH(context);
        c20605215dH.setMode(AuthViewMode.MODE_NEW_A);
        c20605215dH.setPadding(c20605215dH.getPaddingLeft(), (int) UIUtils.dip2Px(c20605215dH.getContext(), 16.0f), c20605215dH.getPaddingRight(), c20605215dH.getPaddingBottom());
        return c20605215dH;
    }
}
