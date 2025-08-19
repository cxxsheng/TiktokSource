package androidx.appcompat.widget;

import X.C0XNL;
import X.C1CIK;
import X.C839580Wpt;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class AppCompatSeekBar extends SeekBar {
    public final C839580Wpt mAppCompatSeekBarHelper;

    public boolean androidx_appcompat_widget_AppCompatSeekBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return androidx_appcompat_widget_AppCompatSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.mAppCompatSeekBarHelper.LJ;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C839580Wpt c839580Wpt = this.mAppCompatSeekBarHelper;
        Drawable drawable = c839580Wpt.LJ;
        if (drawable != null && drawable.isStateful() && drawable.setState(c839580Wpt.LIZLLL.getDrawableState())) {
            c839580Wpt.LIZLLL.invalidateDrawable(drawable);
        }
    }

    public AppCompatSeekBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mAppCompatSeekBarHelper.LIZLLL(canvas);
    }

    public AppCompatSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.__res_0x7f040bfc);
    }

    public static boolean androidx_appcompat_widget_AppCompatSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppCompatSeekBar appCompatSeekBar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appCompatSeekBar.androidx_appcompat_widget_AppCompatSeekBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appCompatSeekBar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AppCompatSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1CIK.LIZ(getContext());
        C839580Wpt c839580Wpt = new C839580Wpt(this);
        this.mAppCompatSeekBarHelper = c839580Wpt;
        c839580Wpt.LIZ(attributeSet, i);
    }
}
