package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.09Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2380109Ee extends NestedScrollView {
    public View a;
    public float b;
    public final Rect c;

    @Override // android.view.View
    public final void onFinishInflate() {
        setOverScrollMode(2);
        if (getChildAt(0) != null) {
            this.a = getChildAt(0);
        }
        super.onFinishInflate();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                int i = (int) (this.b - y);
                int measuredHeight = this.a.getMeasuredHeight() - getHeight();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                if ((iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY == 0 || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY == measuredHeight) && this.b != 0.0f) {
                    if (this.c.isEmpty()) {
                        this.c.set(this.a.getLeft(), this.a.getTop(), this.a.getRight(), this.a.getBottom());
                    }
                    View view = this.a;
                    int i2 = (int) (i * 0.4375f);
                    view.layout(view.getLeft(), this.a.getTop() - i2, this.a.getRight(), this.a.getBottom() - i2);
                }
                this.b = y;
            }
        } else if (!this.c.isEmpty()) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.a.getTop(), this.c.top);
            translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
            translateAnimation.setDuration(350L);
            this.a.startAnimation(translateAnimation);
            View view2 = this.a;
            Rect rect = this.c;
            view2.layout(rect.left, rect.top, rect.right, rect.bottom);
            this.c.setEmpty();
            this.b = 0.0f;
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.com.vie3.StretchScrollView", "com_bytedance_ies_dmt_ui_common_views_StretchScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2380109Ee(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
    }

    public C2380109Ee(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new Rect();
    }
}
