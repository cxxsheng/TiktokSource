package X;

import O.O;
import Y.AConsumerS112S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.dylite_assistant.DyliteAssistantServiceDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.lite.dylite_assistant.view.AssistantWithCommendViewV1;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS276S0300000_1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0ffv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140480ffv extends PopupWindow {
    public final WeakReference<Activity> LIZ;
    public final C1136690fZo LIZIZ;
    public Function0<Unit> LIZJ;
    public Disposable LIZLLL;
    public AnimatorSet LJ;
    public AnimatorSet LJFF;
    public final Lazy LJI;
    public final C1140470ffu LJII;

    public final void LIZ() {
        Long lLIZ;
        C405030Fne c405030FneLJIIL = this.LIZIZ.LJIIL();
        if (c405030FneLJIIL == null || (lLIZ = c405030FneLJIIL.LIZ()) == null || lLIZ.longValue() <= 0) {
            lLIZ = 5L;
        }
        View contentView = getContentView();
        if (contentView != null) {
            TimonTransmit.android_view_View_postDelayed(contentView, (Runnable) this.LJI.getValue(), lLIZ.longValue() * 1000);
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        Function0<Unit> function0 = this.LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
        this.LIZJ = null;
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
        AnimatorSet animatorSet = this.LJ;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LJ;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJ = null;
        AnimatorSet animatorSet3 = this.LJFF;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = this.LJFF;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        this.LJFF = null;
        View contentView = getContentView();
        if (contentView != null) {
            TimonTransmit.android_view_View_removeCallbacks(contentView, (Runnable) this.LJI.getValue());
        }
        setContentView(null);
        Activity activity = this.LIZ.get();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && isShowing()) {
            try {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.dismiss();
                    return;
                }
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZ(this);
                }
                super.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lit.dyl.v.pop.AssistantPopoverV1", "dis", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("AssistantPopoverV1", O.C("dismiss, err msg=", e.getMessage()));
            }
        }
    }

    public final void LIZIZ() {
        if (!isShowing()) {
            return;
        }
        View contentView = getContentView();
        if (contentView != null) {
            contentView.setPivotX(getWidth() / 2);
            contentView.setPivotY(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 107, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_X, 1.0f, 0.0f), ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.0f));
            animatorSet.setDuration(170L);
            animatorSet.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0ffy
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
                }
            });
            animatorSet.start();
            this.LJFF = animatorSet;
        }
        final View iconFrameView = GoldBoosterDowngradeImpl.LIZ().getIconFrameView();
        if (iconFrameView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(iconFrameView, new int[2]);
            iconFrameView.setPivotX(iconFrameView.getWidth() / 2);
            iconFrameView.setPivotY(iconFrameView.getHeight());
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(150L);
            animatorSet2.playTogether(ObjectAnimator.ofFloat(iconFrameView, (Property<View, Float>) View.SCALE_X, 1.0f, 1.1f), ObjectAnimator.ofFloat(iconFrameView, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.8f));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.setDuration(150L);
            animatorSet3.playTogether(ObjectAnimator.ofFloat(iconFrameView, (Property<View, Float>) View.SCALE_X, 1.1f, 0.95f), ObjectAnimator.ofFloat(iconFrameView, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.02f));
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.setDuration(150L);
            animatorSet4.playTogether(ObjectAnimator.ofFloat(iconFrameView, (Property<View, Float>) View.SCALE_X, 0.95f, 1.0f), ObjectAnimator.ofFloat(iconFrameView, (Property<View, Float>) View.SCALE_Y, 1.02f, 1.0f));
            AnimatorSet animatorSet5 = new AnimatorSet();
            animatorSet5.playSequentially(animatorSet2, animatorSet3, animatorSet4);
            animatorSet5.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.08Is
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    iconFrameView.setPivotY(r1.getHeight() / 2);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    iconFrameView.setPivotY(r1.getHeight() / 2);
                }
            });
            animatorSet5.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ffu] */
    public C1140480ffv(FragmentActivity activity, C1136690fZo assistantModel) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        this.LIZ = new WeakReference<>(activity);
        this.LIZIZ = assistantModel;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 213));
        this.LJII = new C05YO() { // from class: X.0ffu
            @Override // X.C05YO
            public final void LIZIZ() {
                View contentView = this.LIZ.getContentView();
                if (contentView != null) {
                    TimonTransmit.android_view_View_removeCallbacks(contentView, (Runnable) this.LIZ.LJI.getValue());
                }
                this.LIZ.LIZIZ();
                C1137850fbg.LIZIZ(this.LIZ.LIZIZ);
            }

            @Override // X.C05YO
            public final void LIZ() {
                String strLJFF;
                boolean zQueryIsShowingOnClicked;
                String strLJ;
                C1140480ffv c1140480ffv = this.LIZ;
                C1137940fbp c1137940fbpLJIIIIZZ = c1140480ffv.LIZIZ.LJIIIIZZ();
                if (c1137940fbpLJIIIIZZ != null) {
                    strLJFF = c1137940fbpLJIIIIZZ.LJFF();
                } else {
                    strLJFF = null;
                }
                if (strLJFF != null && StringsKt__StringsKt.contains((CharSequence) strLJFF, (CharSequence) "feed/money", true)) {
                    zQueryIsShowingOnClicked = DyliteAssistantServiceDowngradeImpl.LIZ().queryIsShowingOnClicked();
                } else {
                    zQueryIsShowingOnClicked = false;
                }
                C1137940fbp c1137940fbpLJIIIIZZ2 = c1140480ffv.LIZIZ.LJIIIIZZ();
                if (c1137940fbpLJIIIIZZ2 != null) {
                    strLJ = c1137940fbpLJIIIIZZ2.LJ();
                } else {
                    strLJ = null;
                }
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                ITaskPage taskPage = iGoldBoosterServiceLIZ.getTaskPage();
                if (taskPage != null && taskPage.isExistTaskPageInstance() && !Intrinsics.areEqual(c1140480ffv.LIZIZ.LJIILJJIL(), Boolean.TRUE)) {
                    c1140480ffv.LIZLLL = iGoldBoosterServiceLIZ.luckyCatFragmentChange().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(iGoldBoosterServiceLIZ, c1140480ffv, 38), 84));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clickPopover, isShowingOnClicked=");
                sb.append(zQueryIsShowingOnClicked);
                sb.append(", expandSchema=");
                sb.append(strLJFF);
                sb.append(", taskKey=");
                sb.append(strLJ);
                ALog.i("AssistantPopoverV1", StringBuilderCache.release(sb));
                Activity activity2 = c1140480ffv.LIZ.get();
                if (activity2 != null) {
                    AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(activity2, strLJFF, null);
                } else {
                    ALog.i("AssistantPopoverV1", "clickPopover, activity is null");
                }
                C1137850fbg.LIZ(this.LIZ.LIZIZ);
            }
        };
        setWidth(ScreenUtils.getScreenWidth(activity) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public final void LIZJ(FragmentActivity activity, View anchorView, Function0 onShow, Function0 onDismiss, Function1 onFailed) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (isShowing()) {
            onFailed.invoke("isShowing");
        } else if (!activity.isFinishing() && !activity.isDestroyed()) {
            this.LIZJ = onDismiss;
            setContentView(new AssistantWithCommendViewV1(activity, this.LJII, this.LIZIZ, "bottom", new ALambdaS276S0300000_1(this, (C1140480ffv) anchorView, (View) onShow, (Function0<Unit>) 8)));
        } else {
            onFailed.invoke("activity is finishing or destroyed");
        }
    }
}
