package androidx.core.widget;

import X.C0XNL;
import Y.ARunnableS387S0100000_51;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ContentLoadingProgressBar extends ProgressBar {
    public long a;
    public boolean b;
    public boolean c;
    public final ARunnableS387S0100000_51 d;
    public final ARunnableS387S0100000_51 e;

    public void hide() {
        TimonTransmit.android_view_View_post(this, new ARunnableS387S0100000_51(this, 0));
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.d);
        TimonTransmit.android_view_View_removeCallbacks(this, this.e);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.d);
        TimonTransmit.android_view_View_removeCallbacks(this, this.e);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = -1L;
        this.d = new ARunnableS387S0100000_51(this, 1);
        this.e = new ARunnableS387S0100000_51(this, 2);
    }
}
