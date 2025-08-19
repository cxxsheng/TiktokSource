package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Wlo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837050Wlo {
    public final ViewGroup LIZ;
    public final List<View> LIZIZ;
    public final Activity LIZJ;
    public LinearLayout LIZLLL;
    public final long LJ;
    public final long LJFF;
    public boolean LJI;
    public final int LJII;

    static {
        new Object() { // from class: X.0Wlq
        };
    }

    public final void LIZ() throws Throwable {
        if (!this.LIZIZ.isEmpty()) {
            C1828640xZr c1828640xZr = XrPageZoomLargeExp.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(XrPageZoomLargeExp.LIZIZ(this.LIZJ)), R.layout.__res_0x7f0d451f, this.LIZ, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0tz_res_0x7f0aae9a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.LIZLLL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            int size = this.LIZIZ.size();
            for (int i = 0; i < size; i++) {
                View view = this.LIZIZ.get(i);
                LinearLayout linearLayout = this.LIZLLL;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolContainer");
                    linearLayout = null;
                }
                linearLayout.addView(view);
                if (i == this.LIZIZ.size() - 1) {
                    view.setPadding(0, 0, 0, 0);
                }
            }
            this.LIZIZ.size();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388613;
            this.LIZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
    }

    public final void LIZIZ(boolean z) {
        long j;
        Object next;
        int iDip2Px;
        C837080Wlr c837080Wlr;
        SimpleDraweeView imageView;
        int height;
        if (!this.LJI) {
            return;
        }
        if (z) {
            j = this.LJ;
        } else {
            j = this.LJFF;
        }
        Iterator<View> it = this.LIZIZ.iterator();
        while (true) {
            AppCompatTextView appCompatTextView = null;
            if (!it.hasNext()) {
                break;
            }
            View next2 = it.next();
            Intrinsics.checkNotNull(next2, "null cannot be cast to non-null type com.rocket.android.rtc.ui.chat.toolbar.ChatRoomToolBarItem");
            AppCompatTextView appCompatTextView2 = ((C837080Wlr) next2).a;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvItem");
            } else {
                appCompatTextView = appCompatTextView2;
            }
            appCompatTextView.setVisibility(0);
        }
        LinearLayout linearLayout = this.LIZLLL;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolContainer");
            linearLayout = null;
        }
        linearLayout.measure(0, 0);
        LinearLayout linearLayout2 = this.LIZLLL;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolContainer");
            linearLayout2 = null;
        }
        int measuredHeight = linearLayout2.getMeasuredHeight();
        final LinearLayout linearLayout3 = this.LIZLLL;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolContainer");
            linearLayout3 = null;
        }
        Iterator<T> it2 = this.LIZIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((View) next).getVisibility() == 0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        View view = (View) next;
        if ((view instanceof C837080Wlr) && (c837080Wlr = (C837080Wlr) view) != null && (imageView = c837080Wlr.getImageView()) != null && (height = imageView.getHeight()) > 0) {
            iDip2Px = height + ((int) UIUtils.dip2Px(this.LIZJ, 14.0f));
        } else {
            iDip2Px = this.LJII;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iDip2Px, measuredHeight);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03Xt
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it3) {
                Intrinsics.checkNotNullParameter(it3, "it");
                Object animatedValue = it3.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue).intValue();
                ViewGroup.LayoutParams layoutParams = linearLayout3.getLayoutParams();
                layoutParams.height = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0Wlp
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJI = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C837050Wlo c837050Wlo = this.a;
                c837050Wlo.LJI = false;
                LinearLayout linearLayout4 = c837050Wlo.LIZLLL;
                LinearLayout linearLayout5 = null;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolContainer");
                    linearLayout4 = null;
                }
                linearLayout4.getLayoutParams().width = -2;
                LinearLayout linearLayout6 = this.a.LIZLLL;
                if (linearLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolContainer");
                } else {
                    linearLayout5 = linearLayout6;
                }
                linearLayout5.getLayoutParams().height = -2;
            }
        });
        valueAnimatorOfInt.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C837050Wlo(ViewGroup toolBarContainer, List<? extends View> editToolbarList, Activity context) {
        Intrinsics.checkNotNullParameter(toolBarContainer, "toolBarContainer");
        Intrinsics.checkNotNullParameter(editToolbarList, "editToolbarList");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = toolBarContainer;
        this.LIZIZ = editToolbarList;
        this.LIZJ = context;
        this.LJ = 250L;
        this.LJFF = 1L;
        this.LJII = (int) UIUtils.dip2Px(context, 46.0f);
    }
}
