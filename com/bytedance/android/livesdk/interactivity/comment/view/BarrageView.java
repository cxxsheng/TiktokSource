package com.bytedance.android.livesdk.interactivity.comment.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.RelativeLayout;
import android.widget.ToggleButton;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class BarrageView extends RelativeLayout {
    public View a;
    public View b;
    public View c;
    public View d;
    public Animation e;
    public boolean f;

    private int getLayoutId() {
        return R.layout.__res_0x7f0d420d;
    }

    public View getDanmuContainer() {
        return this.a;
    }

    public View getDanmuInput() {
        return this.b;
    }

    public final void LIZ() {
        if (!this.f) {
            return;
        }
        LIZIZ(false);
        this.b.setSelected(false);
        ((TransitionDrawable) this.a.getBackground()).reverseTransition(100);
        ((TransitionDrawable) this.b.getBackground()).reverseTransition(100);
        this.b.animate().translationXBy(-UIUtils.dip2Px(getContext(), 18.0f)).setDuration(100L).start();
        this.f = false;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.v.BarrageView", "com_bytedance_android_livesdk_interactivity_comment_view_BarrageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(boolean z) {
        int i;
        View view = this.c;
        int i2 = 8;
        int i3 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        View view2 = this.d;
        if (z) {
            i2 = 0;
        }
        view2.setVisibility(i2);
        View view3 = this.b;
        if (z) {
            i3 = 4;
        }
        view3.setVisibility(i3);
        if (z) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.e = rotateAnimation;
            rotateAnimation.setRepeatCount(-1);
            this.e.setDuration(400L);
            this.c.startAnimation(this.e);
            return;
        }
        this.c.clearAnimation();
        this.e = null;
    }

    public final void LIZJ(boolean z) {
        this.b.setSelected(true);
        if (z) {
            ((TransitionDrawable) this.a.getBackground()).startTransition(100);
            ((TransitionDrawable) this.b.getBackground()).startTransition(100);
            this.b.animate().translationXBy(UIUtils.dip2Px(getContext(), 18.0f)).setDuration(100L).start();
        } else {
            ((TransitionDrawable) this.a.getBackground()).startTransition(0);
            ((TransitionDrawable) this.b.getBackground()).startTransition(0);
            this.b.setTranslationX(UIUtils.dip2Px(getContext(), 18.0f));
        }
        this.f = true;
    }

    public BarrageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        RelativeLayout.inflate(getContext(), getLayoutId(), this);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.foh);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fof);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.foi);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.foj);
        LiveAccessibilityHelper.LIZLLL(this, new AccessibilityDelegateCompat() { // from class: X.0X0q
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                String str;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setCheckable(true);
                accessibilityNodeInfoCompat.setChecked(this.a.b.isSelected());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("弹幕已");
                if (this.a.b.isSelected()) {
                    str = "开";
                } else {
                    str = "关";
                }
                sb.append(str);
                accessibilityNodeInfoCompat.setContentDescription(StringBuilderCache.release(sb));
                accessibilityNodeInfoCompat.setClassName(ToggleButton.class.getName());
            }
        });
    }
}
