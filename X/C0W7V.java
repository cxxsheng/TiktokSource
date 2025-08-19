package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.v2;

/* renamed from: X.0W7V, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0W7V extends AppBarLayout implements C0W7W {
    public boolean a;
    public boolean b;

    @Override // X.C0W7W
    public abstract /* synthetic */ CoordinatorLayout.Behavior getBehavior();

    public void setIsEnableTabbarDrag(boolean z) {
        this.a = z;
    }

    public void setScrollEnable(boolean z) {
        this.b = z;
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.BaseCustomAppBarLayout", "com_bytedance_ies_xelement_viewpager_BaseCustomAppBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C0W7V(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        this.b = true;
    }
}
