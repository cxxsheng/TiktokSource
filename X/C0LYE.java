package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYE, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYE extends FrameLayout {
    public boolean a;
    public int b;
    public int c;

    public final boolean getNeedMatchWidth() {
        return this.a;
    }

    public final int getPresetHeight() {
        return this.c;
    }

    public final int getPresetWidth() {
        return this.b;
    }

    public final void LIZ() {
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addView(C895340Yxd.LIZ(context));
    }

    public final BulletContainerView getBulletContainerView() {
        if (getChildCount() <= 0) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BulletContainerView)) {
            return null;
        }
        return (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    public final void setNeedMatchWidth(boolean z) {
        this.a = z;
    }

    public final void setPresetHeight(int i) {
        this.c = i;
    }

    public final void setPresetWidth(int i) {
        this.b = i;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (this.a) {
            getLayoutParams().width = (int) UIUtils.dip2Px(getContext(), newConfig.screenWidthDp);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LYE(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        addView(C895340Yxd.LIZ(context));
        addView(new View(context), new FrameLayout.LayoutParams(-1, 1));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ly.BulletWrapperView", "com_ss_android_ugc_aweme_challenge_lynx_BulletWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        int measuredHeight;
        super.onMeasure(i, i2);
        if (getMeasuredWidth() == 0 || getMeasuredHeight() == 0) {
            if (this.b != 0 || this.c != 0) {
                if (getMeasuredWidth() != 0) {
                    measuredWidth = getMeasuredWidth();
                } else {
                    measuredWidth = this.b;
                }
                if (getMeasuredHeight() != 0) {
                    measuredHeight = getMeasuredHeight();
                } else {
                    measuredHeight = this.c;
                }
                setMeasuredDimension(measuredWidth, measuredHeight);
            }
        }
    }
}
