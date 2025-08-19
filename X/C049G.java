package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import defpackage.v2;

/* renamed from: X.049G, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C049G extends FrameLayout implements InterfaceC1902640zVD {
    public C049F a;
    public C827160WQd b;

    @Override // X.InterfaceC1902640zVD
    public final void LJ() {
        UIUtils.detachFromParent(this.b);
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJIILL() {
        C049F c049f = this.a;
        if (c049f != null) {
            c049f.stop();
        }
        C049F c049f2 = this.a;
        if (c049f2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, c049f2);
        }
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJIJ() {
        if (this.a == null) {
            this.a = new C049F(getContext());
        }
        ViewParent parent = this.a.getParent();
        if (parent != null) {
            if (parent != this) {
                this.a.stop();
                UIUtils.detachFromParent(this.a);
            }
        } else {
            addView(this.a);
        }
        UIUtils.setViewVisibility(this.a, 0);
        C049F c049f = this.a;
        if (c049f instanceof Animatable) {
            c049f.start();
        }
    }

    public C049G(Context context) {
        super(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        C049F c049f = new C049F(context);
        this.a = c049f;
        addView(c049f);
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJIJJ(C827160WQd c827160WQd) {
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 120.0f);
        this.b = c827160WQd;
        int screenHeight = UIUtils.getScreenHeight(getContext()) - iDip2Px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, new ViewGroup.LayoutParams(UIUtils.getScreenWidth(getContext()), screenHeight));
        UIUtils.detachFromParent(this.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        UIUtils.setViewVisibility(this.b, 0);
        addView(this.b);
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
}
