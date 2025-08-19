package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040R, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C040R extends ConstraintLayout {
    public final AppCompatImageView a;

    public final void D1(boolean z) {
        int i;
        AppCompatImageView appCompatImageView = this.a;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        appCompatImageView.setVisibility(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupWhoCanShareBlock$SelectWhoCanShareItemView", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupWhoCanShareBlock$SelectWhoCanShareItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C040R(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ConstraintLayout.LayoutParams(-1, -2));
        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
        setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 20.0f);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iDip2Px2, iDip2Px2);
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.endToEnd = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams);
        appCompatImageView.setImageResource(R.drawable.im_poi_select_icon);
        appCompatImageView.setVisibility(8);
        appCompatImageView.setId(R.id.lbn);
        SceneContextHookUtil.setViewInvokePoint(appCompatImageView, "com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupWhoCanShareBlock$SelectWhoCanShareItemView.<init>()");
        this.a = appCompatImageView;
        addView(appCompatImageView);
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setTextSize(2, 15.0f);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary));
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams2.topToTop = 0;
        layoutParams2.bottomToBottom = 0;
        layoutParams2.startToStart = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, layoutParams2);
        appCompatTextView.setText(context.getResources().getText(i));
        addView(appCompatTextView);
    }
}
