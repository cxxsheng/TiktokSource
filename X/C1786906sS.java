package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import defpackage.v2;

/* renamed from: X.06sS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1786906sS extends FrameLayout implements InterfaceC1902640zVD {
    public View a;
    public C827160WQd b;

    @Override // X.InterfaceC1902640zVD
    public final void LJ() {
        UIUtils.detachFromParent(this.b);
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJIILL() {
        KeyEvent.Callback callback = this.a;
        if (callback instanceof Animatable) {
            ((Animatable) callback).stop();
        }
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJIJ() {
        if (this.a == null) {
            this.a = LIZ(getContext());
        }
        KeyEvent.Callback callback = this.a;
        if ((callback instanceof Animatable) && ((Animatable) callback).isRunning()) {
            ((Animatable) this.a).stop();
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        addView(this.a);
        UIUtils.setViewVisibility(this.a, 0);
        KeyEvent.Callback callback2 = this.a;
        if (callback2 instanceof Animatable) {
            ((Animatable) callback2).start();
        }
    }

    public C1786906sS(Context context) {
        super(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        View viewLIZ = LIZ(context);
        this.a = viewLIZ;
        addView(viewLIZ);
    }

    public final View LIZ(Context context) {
        int screenHeight = UIUtils.getScreenHeight(context) - ((int) UIUtils.dip2Px(getContext(), 120.0f));
        int screenWidth = UIUtils.getScreenWidth(context);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(screenWidth, screenHeight));
        ProgressBar progressBar = new ProgressBar(context);
        int iDip2Px = (int) UIUtils.dip2Px(context, 40.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDip2Px, iDip2Px);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressBar, layoutParams);
        frameLayout.addView(progressBar);
        return frameLayout;
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJIJJ(C827160WQd c827160WQd) {
        this.b = c827160WQd;
        int screenHeight = UIUtils.getScreenHeight(getContext()) - ((int) UIUtils.dip2Px(getContext(), 120.0f));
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
