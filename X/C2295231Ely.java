package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import defpackage.v2;

/* renamed from: X.1Ely, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295231Ely extends ViewGroup implements InterfaceC2295241Elz {
    public final boolean a;
    public View b;
    public InterfaceC2295241Elz c;

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
    }

    @Override // X.InterfaceC2295241Elz
    public final void LIZ() {
        InterfaceC2295241Elz interfaceC2295241Elz = this.c;
        if (interfaceC2295241Elz != null) {
            interfaceC2295241Elz.LIZ();
        }
    }

    @Override // X.InterfaceC2295241Elz
    public final void LJJJLIIL() {
        InterfaceC2295241Elz interfaceC2295241Elz = this.c;
        if (interfaceC2295241Elz != null) {
            interfaceC2295241Elz.LJJJLIIL();
        }
    }

    @Override // X.InterfaceC2295241Elz
    public final void reset() {
        InterfaceC2295241Elz interfaceC2295241Elz = this.c;
        if (interfaceC2295241Elz != null) {
            interfaceC2295241Elz.reset();
        }
    }

    @Override // X.InterfaceC2295241Elz
    public final void LIZIZ(int i) {
        InterfaceC2295241Elz interfaceC2295241Elz = this.c;
        if (interfaceC2295241Elz != null) {
            interfaceC2295241Elz.LIZIZ(i);
        }
    }

    @Override // X.InterfaceC2295241Elz
    public final void LIZJ(float f) {
        InterfaceC2295241Elz interfaceC2295241Elz = this.c;
        if (interfaceC2295241Elz != null) {
            interfaceC2295241Elz.LIZJ(f);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        RemoveViewLancet.addHookInfoIfEnabled(this, view);
        super.removeView(view);
    }

    @Override // X.InterfaceC2295241Elz
    public void setErrorText(String str) {
        InterfaceC2295241Elz interfaceC2295241Elz = this.c;
        if (interfaceC2295241Elz != null) {
            interfaceC2295241Elz.setErrorText(str);
        }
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

    public C2295231Ely(Context context, boolean z) {
        super(context);
        this.a = z;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() == 0) {
            return;
        }
        if (getChildCount() <= 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).measure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            return;
        }
        throw new IllegalArgumentException("HeaderFooterContainerView cant have more than one child view");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount() == 0) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
        int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
        if (this.a) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, getMeasuredHeight() - measuredHeight, measuredWidth, getMeasuredHeight());
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, 0, measuredWidth, measuredHeight);
        }
    }
}
