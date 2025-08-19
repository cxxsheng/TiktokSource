package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N28, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N28 implements InterfaceC590800Mzb {
    public final View a;
    public View b;

    @Override // X.InterfaceC590800Mzb
    public final View LLLJL() {
        ViewParent parent;
        View view = this.b;
        if (view != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.b);
        }
        View view2 = this.b;
        this.b = null;
        return view2;
    }

    public C0N28(View vhView) {
        Intrinsics.checkNotNullParameter(vhView, "vhView");
        this.a = vhView;
    }

    @Override // X.InterfaceC590800Mzb
    public final void c(LottieAnimationView view, FrameLayout.LayoutParams lp) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lp, "lp");
        LLLJL();
        this.b = view;
        View view2 = this.a;
        if (view2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) view2;
        } else {
            viewGroup = null;
        }
        if (viewGroup instanceof ConstraintLayout) {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(lp.width, lp.height);
            layoutParams.setMargins(lp.leftMargin, lp.topMargin, lp.rightMargin, lp.bottomMargin);
            int i = lp.gravity;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 5) {
                        layoutParams.rightToRight = 0;
                    }
                } else {
                    layoutParams.leftToLeft = 0;
                }
            } else {
                layoutParams.leftToLeft = 0;
                layoutParams.rightToRight = 0;
            }
            int i3 = i & 112;
            if (i3 != 16) {
                if (i3 != 48) {
                    if (i3 == 80) {
                        layoutParams.bottomToBottom = 0;
                    }
                } else {
                    layoutParams.topToTop = 0;
                }
            } else {
                layoutParams.topToTop = 0;
                layoutParams.bottomToBottom = 0;
            }
            viewGroup.addView(view, layoutParams);
        }
        if (viewGroup instanceof FrameLayout) {
            viewGroup.addView(view, lp);
        }
    }
}
