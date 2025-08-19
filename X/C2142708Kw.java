package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2142708Kw extends FrameLayout implements IBulletViewProvider.IBulletTitleBar {
    public final Map<Integer, View> a;

    public final View LIZ(int i) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) linkedHashMap.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return null;
            }
            linkedHashMap.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public View getTitleBarRoot() {
        return this;
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public ImageView getBackView() {
        return (ImageView) LIZ(R.id.iv_back);
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public ImageView getCloseAllView() {
        return (ImageView) LIZ(R.id.mq__res_0x7f0a55e3);
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public ImageView getMoreButtonView() {
        return (ImageView) LIZ(R.id.mf9);
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public ImageView getReportView() {
        return (ImageView) LIZ(R.id.nf0);
    }

    public final FrameLayout getRightCustomLayout() {
        FrameLayout title_bar_right_custom_layout = (FrameLayout) LIZ(R.id._0nf_res_0x7f0aad83);
        Intrinsics.checkNotNullExpressionValue(title_bar_right_custom_layout, "title_bar_right_custom_layout");
        return title_bar_right_custom_layout;
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public ImageView getShareView() {
        return (ImageView) LIZ(R.id.kcj);
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public TextView getTitleView() {
        return (TextView) LIZ(R.id.tv_title);
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public void setTitleBarBackgroundColor(int i) {
        LIZ(R.id._0rg_res_0x7f0aae24).setBackgroundColor(i);
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar
    public void setDefaultTitle(CharSequence defaultTitle) {
        Intrinsics.checkNotNullParameter(defaultTitle, "defaultTitle");
        TextView titleView = getTitleView();
        if (titleView != null) {
            CharSequence text = titleView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "text");
            if (text.length() == 0) {
                titleView.setText(defaultTitle);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2142708Kw(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        C1542350q86.LIZ(context, R.layout.__res_0x7f0d350d, this, true);
        setTitleBarBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0605be));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.vie3.SifTitleBar", "com_bytedance_android_sif_views_SifTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRightBtnVisibility(View view) {
        ((ImageView) LIZ(R.id.nf0)).setVisibility(8);
        ((ImageView) LIZ(R.id.kcj)).setVisibility(8);
        ((ImageView) LIZ(R.id.mf9)).setVisibility(8);
        LIZ(R.id._0nf_res_0x7f0aad83).setVisibility(8);
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
