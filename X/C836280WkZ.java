package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836280WkZ extends PopupWindow {
    public final Context LIZ;
    public final View LIZIZ;
    public final RunnableC836310Wkc LIZJ;
    public int LIZLLL;
    public final FrameLayout LJ;
    public AnimatorSet LJFF;
    public Animator LJI;
    public final int LJII;
    public int LJIIIIZZ;

    public final void LIZJ() {
        Context context = this.LIZ;
        if (context != null && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.dismiss();
                return;
            }
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZ(this);
            }
            super.dismiss();
        }
    }

    public final void LIZ() {
        Context context = this.LIZ;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        View view = this.LIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, view, this.LJIIIIZZ, -(view.getHeight() + this.LIZLLL + this.LJII), 51);
        TimonTransmit.android_view_View_post(this.LJ, new Runnable() { // from class: X.0Wka
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C836280WkZ c836280WkZ = this.a;
                c836280WkZ.getClass();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(c836280WkZ.LJ, "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(c836280WkZ.LJ, "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(c836280WkZ.LJ, "alpha", 0.0f, 1.0f));
                animatorSet.setDuration(300L);
                c836280WkZ.LJFF = animatorSet;
                animatorSet.start();
            }
        });
        TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LIZJ);
        TimonTransmit.android_view_View_postDelayed(getContentView(), this.LIZJ, 5000);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.LJ, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.LJ, "scaleY", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.LJ, "alpha", 1.0f, 0.0f));
        animatorSet.setDuration(300L);
        this.LJI = animatorSet;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0Wkb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ();
            }
        });
        animatorSet.start();
    }

    public static void LIZIZ(final C836280WkZ c836280WkZ) {
        View view = c836280WkZ.LIZIZ;
        if (view != null) {
            if (view.getHeight() > 0) {
                c836280WkZ.LIZ();
            } else {
                TimonTransmit.android_view_View_post(c836280WkZ.LIZIZ, new Runnable() { // from class: X.0Wkd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ();
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Wkc] */
    public C836280WkZ(FragmentActivity context, String str, View anchorView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.LIZ = context;
        this.LIZIZ = anchorView;
        this.LIZJ = new Runnable() { // from class: X.0Wkc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
            }
        };
        this.LJII = (int) UIUtils.dip2Px(context, -8.0f);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d05e4, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        dmtTextView.setFontType(FontName.MEDIUM);
        dmtTextView.setText(str);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i52);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJ = frameLayout;
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(new ColorDrawable(0));
        viewInflate.measure(0, 0);
        this.LIZLLL = viewInflate.getMeasuredHeight();
        viewInflate.getMeasuredWidth();
        float fDip2Px = UIUtils.dip2Px(context, 10.0f);
        int measuredWidth = getContentView().getMeasuredWidth();
        int measuredHeight = getContentView().getMeasuredHeight();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.mmr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.mmu);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
        int screenWidth = UIUtils.getScreenWidth(context);
        int width = iArr[0] + (anchorView.getWidth() / 2);
        this.LJIIIIZZ = 0;
        int i = measuredWidth / 2;
        float f = width;
        if (i + fDip2Px > f) {
            this.LJIIIIZZ = (int) (fDip2Px - iArr[0]);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().width = (int) (f - fDip2Px);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = measuredWidth - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().width;
        } else {
            float f2 = width + i;
            float f3 = screenWidth - fDip2Px;
            if (f2 > f3) {
                this.LJIIIIZZ = (int) (f3 - (iArr[0] + measuredWidth));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = (int) (f3 - f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().width = measuredWidth - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width;
            } else {
                this.LJIIIIZZ = (anchorView.getWidth() - measuredWidth) / 2;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().width = i;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = i;
            }
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().height = measuredHeight;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().height = measuredHeight;
        getContentView().measure(0, 0);
        this.LIZLLL = getContentView().getMeasuredHeight();
        getContentView().getMeasuredWidth();
        frameLayout.setPivotX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getMeasuredWidth());
        frameLayout.setPivotY(measuredHeight);
    }
}
