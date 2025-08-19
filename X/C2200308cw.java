package X;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import defpackage.v2;

/* renamed from: X.08cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2200308cw extends LinearLayout {
    public int a;

    public int getOverflow() {
        return this.a;
    }

    private Rect getBoundRectForOverflow() {
        int i;
        if (this.a == 3 || !(getContext() instanceof LynxContext)) {
            return null;
        }
        LynxContext lynxContext = (LynxContext) getContext();
        int width = getWidth();
        int height = getHeight();
        DisplayMetrics screenMetrics = lynxContext.getScreenMetrics();
        int i2 = 0;
        if ((getOverflow() & 1) != 0) {
            int i3 = screenMetrics.widthPixels;
            i = -i3;
            width += i3 * 2;
        } else {
            i = 0;
        }
        if ((getOverflow() & 2) != 0) {
            int i4 = screenMetrics.heightPixels;
            i2 = -i4;
            height += i4 * 2;
        }
        return new Rect(i, i2, width + i, height + i2);
    }

    public C2200308cw(LynxContext lynxContext) {
        super(lynxContext);
    }

    public void setOverflow(int i) {
        this.a = i;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.BarItemLinearLayout", "com_bytedance_ies_xelement_viewpager_BarItemLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.a != 0) {
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).setClipChildren(false);
            }
            setClipChildren(false);
            ViewCompat.setClipBounds(this, getBoundRectForOverflow());
            if (getChildAt(0) != null) {
                ViewCompat.setClipBounds(getChildAt(0), getBoundRectForOverflow());
            }
        }
    }
}
