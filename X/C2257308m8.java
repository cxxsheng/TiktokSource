package X;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08m8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2257308m8 extends PopupWindow {
    public final Activity LIZ;
    public final View LIZIZ;
    public final DmtTextView LIZJ;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!isShowing() || this.LIZ.isFinishing()) {
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2257308m8(FragmentActivity activity) throws Throwable {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d3756, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(new ColorDrawable(0));
        this.LIZJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._12i_res_0x7f0ab63d);
    }

    public final void LIZ(View view) {
        if (view != null && !this.LIZ.isFinishing() && view.getWindowToken() != null && !isShowing() && !this.LIZ.isFinishing()) {
            this.LIZIZ.measure(0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, view, (-(this.LIZIZ.getMeasuredWidth() - view.getWidth())) / 2, ((-view.getHeight()) - this.LIZIZ.getMeasuredHeight()) - ((int) UIUtils.dip2Px(this.LIZ, 17.0f)));
        }
    }
}
