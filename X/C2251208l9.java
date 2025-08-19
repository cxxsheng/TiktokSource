package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UrlModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2251208l9 extends PopupWindow {
    public final View LIZ;
    public final int LIZIZ;
    public final RunnableC2137508Iw LIZJ;
    public int LIZLLL;
    public final FrameLayout LJ;
    public final int LJFF;
    public int LJI;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.LJ, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.LJ, "scaleY", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.LJ, "alpha", 1.0f, 0.0f));
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.08lA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Context context = this.a.getContentView().getContext();
                if (context instanceof AbsActivity) {
                    if (!((AbsActivity) context).isViewValid()) {
                        return;
                    }
                } else if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        return;
                    }
                }
                C2251208l9 c2251208l9 = this.a;
                c2251208l9.getClass();
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    C2251208l9.LIZ(c2251208l9);
                    return;
                }
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZ(c2251208l9);
                }
                C2251208l9.LIZ(c2251208l9);
            }
        });
        animatorSet.start();
    }

    public static void LIZ(C2251208l9 c2251208l9) {
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.08Iw] */
    public C2251208l9(FragmentActivity context, View anchorView, String text, UrlModel urlModel, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = anchorView;
        this.LIZIZ = i;
        this.LIZJ = new Runnable() { // from class: X.08Iw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
            }
        };
        this.LJFF = (int) UIUtils.dip2Px(context, -1.0f);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d270a, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.crc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        dmtTextView.setFontType(FontName.MEDIUM);
        dmtTextView.setText(text);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i52);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        setContentView(viewInflate);
        if (urlModel != null) {
            try {
                com.ss.android.ugc.aweme.base.model.UrlModel urlModel2 = new com.ss.android.ugc.aweme.base.model.UrlModel();
                urlModel2.setUri(urlModel.getUri());
                urlModel2.setUrlList(urlModel.getUrlList());
                FrescoHelper.LJIIL(remoteImageView, urlModel2, new BaseControllerListener<ImageInfo>() { // from class: X.08lB
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str, Throwable th) {
                        super.onFailure(str, th);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final /* bridge */ /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    }
                });
                remoteImageView.setVisibility(0);
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.min31.nin2", "<i", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                e.toString();
            }
        }
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(new ColorDrawable(0));
        viewInflate.measure(0, 0);
        this.LIZLLL = viewInflate.getMeasuredHeight();
        viewInflate.getMeasuredWidth();
        View view = this.LIZ;
        float fDip2Px = UIUtils.dip2Px(context, 10.0f);
        int measuredWidth = getContentView().getMeasuredWidth();
        int measuredHeight = getContentView().getMeasuredHeight();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.mmr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.mmu);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int screenWidth = UIUtils.getScreenWidth(context);
        int width = iArr[0] + (view.getWidth() / 2);
        this.LJI = 0;
        int i2 = measuredWidth / 2;
        float f = width;
        if (i2 + fDip2Px > f) {
            this.LJI = (int) (fDip2Px - iArr[0]);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = (int) (f - fDip2Px);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().width = measuredWidth - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width;
        } else {
            float f2 = width + i2;
            float f3 = screenWidth - fDip2Px;
            if (f2 > f3) {
                this.LJI = (int) (f3 - (iArr[0] + measuredWidth));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().width = (int) (f3 - f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = measuredWidth - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().width;
            } else {
                this.LJI = (view.getWidth() - measuredWidth) / 2;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = i2;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().width = i2;
            }
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().height = measuredHeight;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().height = measuredHeight;
        getContentView().measure(0, 0);
        this.LIZLLL = getContentView().getMeasuredHeight();
        getContentView().getMeasuredWidth();
        this.LJ.setPivotX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getMeasuredWidth());
        this.LJ.setPivotY(measuredHeight);
    }
}
