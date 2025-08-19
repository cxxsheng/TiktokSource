package X;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.abtest.AbTestMonitorImage;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.fund.redpacket.widget.CrescentImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709230uTG extends ConstraintLayout {
    public final View a;
    public final DmtTextView b;
    public final CrescentImageView c;
    public final View d;

    public final CrescentImageView getImageView() {
        CrescentImageView imageView = this.c;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        return imageView;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.w.CircleImageViewWithTextLayout", "com_ss_android_ugc_aweme_fund_redpacket_widget_CircleImageViewWithTextLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setImage(AppImageUri imageModel) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        CrescentImageView crescentImageView = this.c;
        imFrescoUtils.getClass();
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            FrescoHelper.LIZIZ(crescentImageView, imageModel, ImFrescoUtils.LIZIZ("CircleImageViewWithTextLayout"));
        } else {
            FrescoHelper.LIZIZ(crescentImageView, imageModel, null);
        }
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.b.setText(text);
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            dmtTextView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            dmtTextView.getPaint().setStrokeWidth(0.5f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1709230uTG(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1cb7, this);
        this.a = viewInflate;
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4sw_res_0x7f0ac7a2);
        this.c = (CrescentImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4ot_res_0x7f0ac6fc);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ytn);
    }
}
