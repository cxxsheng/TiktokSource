package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1318004z1 extends FrameLayout {
    public final DmtTextView a;

    public final void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void setTextBgResource(int i) {
        this.a.setBackgroundResource(i);
    }

    public final void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public final void setTextBgColor(int i) {
        Drawable background = this.a.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background).setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.EnterpriseTransformView", "com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1318004z1(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2b0a, this).setPadding(0, (int) UIUtils.dip2Px(context, 0.0f), 0, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._05f_res_0x7f0ab06b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = dmtTextView;
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f084f43);
        ProfileLargeFontModeUtil.LIZ.getClass();
        dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(12));
        dmtTextView.setPadding(PandaViewUtils.LJIIL(4.0f), PandaViewUtils.LJIIL(1.5f), PandaViewUtils.LJIIL(4.0f), PandaViewUtils.LJIIL(1.5f));
    }
}
