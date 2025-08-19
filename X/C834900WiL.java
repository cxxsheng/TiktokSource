package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0WiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834900WiL extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    public Runnable a;

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z) {
    }

    static {
        new DecelerateInterpolator();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.a;
        if (runnable != null) {
            TimonTransmit.android_view_View_post(this, runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.a;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnable);
        }
    }

    public void setContentHeight(int i) {
        requestLayout();
    }

    public void setTabSelected(int i) {
        throw null;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.__res_0x7f0400c8, R.attr.__res_0x7f04017b, R.attr.__res_0x7f04017c, R.attr.__res_0x7f0403f8, R.attr.contentInsetEnd, R.attr.__res_0x7f04042b, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.__res_0x7f04042f, R.attr.__res_0x7f0404a3, R.attr.elevation, R.attr.__res_0x7f0404fc, R.attr.__res_0x7f040637, R.attr.__res_0x7f040645, R.attr.__res_0x7f040660, R.attr.__res_0x7f040661, R.attr.__res_0x7f04068a, R.attr.__res_0x7f0406fe, R.attr.__res_0x7f040786, R.attr.__res_0x7f040890, R.attr.__res_0x7f04092d, R.attr.__res_0x7f040a05, R.attr.__res_0x7f040a3a, R.attr.__res_0x7f040a3b, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040d24, R.attr.__res_0x7f040d27, R.attr.__res_0x7f040dde}, R.attr.__res_0x7f0400ea, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(13, 0);
        Resources resources = context.getResources();
        if (!context.getResources().getBoolean(R.bool.__res_0x7f050000)) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R.dimen.__res_0x7f07000f));
        }
        typedArrayObtainStyledAttributes.recycle();
        setContentHeight(layoutDimension);
        context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070010);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            z = true;
        } else {
            z = false;
        }
        setFillViewport(z);
        throw null;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        view.getClass();
        throw null;
    }
}
