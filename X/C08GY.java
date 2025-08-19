package X;

import Y.AUListenerS0S0107002_4;
import Y.AUListenerS0S0203000_4;
import Y.AUListenerS3S0100001_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.VideoScaleAnimState;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.PreviewVideoPlayVM;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08GY, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08GY extends AbstractC1314280kCF {
    public final C1314260kCD b;
    public ConstraintLayout c;
    public Guideline d;
    public View e;
    public ViewGroup f;
    public ViewGroup g;
    public AppCompatButton h;
    public VideoPinchViewContainer i;
    public FrameLayout j;
    public CoverImageView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public Animator f1281m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final GradientDrawable r;
    public final long s;

    /* renamed from: t, reason: collision with root package name */
    public VideoScaleAnimState f1282t;

    @Override // X.AbstractC1314280kCF
    public final void LIZJ() {
        Animator animator = this.f1281m;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08GY(C1314260kCD fragment) {
        super(R.id.uh9);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = new GradientDrawable();
        this.s = 1000L;
        this.f1282t = VideoScaleAnimState.INITIAL;
    }

    @Override // X.AbstractC1314280kCF
    public final void LJFF(View view) {
        ViewTreeObserver viewTreeObserver;
        MutableLiveData<C2130208Gb> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        VideoPinchViewContainer videoPinchViewContainer = (VideoPinchViewContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4g8_res_0x7f0ac5cb);
        this.i = videoPinchViewContainer;
        if (videoPinchViewContainer != null) {
            videoPinchViewContainer.setBackground(this.r);
        }
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uj1);
        this.k = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uhv);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ull);
        PreviewVideoPlayVM previewVideoPlayVM = (PreviewVideoPlayVM) ViewModelProviders.of(this.b).get(PreviewVideoPlayVM.class);
        if (previewVideoPlayVM != null && (mutableLiveData = previewVideoPlayVM.a) != null) {
            mutableLiveData.observe(this.b, new C03GD(new ALambdaS888S0100000_4(this, 169)));
        }
        View view2 = this.e;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08GW
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int height;
                    int fullScreenHeight;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewTreeObserver viewTreeObserver2;
                    View view3 = this.a.e;
                    if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    C08GY c08gy = this.a;
                    ConstraintLayout constraintLayout = c08gy.c;
                    Guideline guideline = c08gy.d;
                    View view4 = c08gy.e;
                    if (constraintLayout != null && (height = constraintLayout.getHeight()) > 0 && (fullScreenHeight = ScreenUtils.getFullScreenHeight(constraintLayout.getContext())) > 0) {
                        int screenWidth = ScreenUtils.getScreenWidth(constraintLayout.getContext());
                        if (screenWidth > 0 && fullScreenHeight / screenWidth <= 1) {
                            ViewGroup.LayoutParams layoutParams = null;
                            if (view4 != null) {
                                layoutParams = view4.getLayoutParams();
                            }
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(constraintLayout.getContext(), 20.0f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                            }
                        } else {
                            float f = (0.6f * height) / fullScreenHeight;
                            if (f > 0.0f && f < 1.0f && guideline != null) {
                                guideline.setGuidelinePercent(f);
                            }
                        }
                    }
                    final C08GY c08gy2 = this.a;
                    View view5 = c08gy2.e;
                    if (view5 != null) {
                        TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: X.08G6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int iDip2Px;
                                int iDip2Px2;
                                Context context;
                                int screenWidth2;
                                Context context2;
                                int screenHeight;
                                int iDip2Px3;
                                Context context3;
                                Context context4;
                                Drawable background;
                                GradientDrawable gradientDrawable;
                                final C08GY c08gy3 = c08gy2;
                                c08gy3.getClass();
                                ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setDuration(c08gy3.s);
                                valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
                                View view6 = c08gy3.e;
                                Context context5 = null;
                                if (view6 != null) {
                                    iDip2Px = view6.getHeight();
                                } else {
                                    iDip2Px = (int) UIUtils.dip2Px(null, 270.0f);
                                }
                                View view7 = c08gy3.e;
                                if (view7 != null) {
                                    iDip2Px2 = view7.getWidth();
                                } else {
                                    iDip2Px2 = (int) UIUtils.dip2Px(null, 200.0f);
                                }
                                FrameLayout frameLayout = c08gy3.j;
                                if (frameLayout != null) {
                                    screenWidth2 = frameLayout.getWidth();
                                } else {
                                    View view8 = c08gy3.e;
                                    if (view8 != null) {
                                        context = view8.getContext();
                                    } else {
                                        context = null;
                                    }
                                    screenWidth2 = UIUtils.getScreenWidth(context);
                                }
                                FrameLayout frameLayout2 = c08gy3.j;
                                if (frameLayout2 != null) {
                                    screenHeight = frameLayout2.getHeight();
                                } else {
                                    View view9 = c08gy3.e;
                                    if (view9 != null) {
                                        context2 = view9.getContext();
                                    } else {
                                        context2 = null;
                                    }
                                    screenHeight = UIUtils.getScreenHeight(context2);
                                }
                                int i = iDip2Px2 - screenWidth2;
                                int i2 = iDip2Px - screenHeight;
                                int i3 = (screenHeight / 2) - (iDip2Px / 2);
                                View view10 = c08gy3.e;
                                if (view10 != null) {
                                    iDip2Px3 = view10.getTop();
                                } else {
                                    iDip2Px3 = (int) UIUtils.dip2Px(null, 80.0f);
                                }
                                int i4 = iDip2Px3 - i3;
                                View view11 = c08gy3.e;
                                if (view11 != null) {
                                    context3 = view11.getContext();
                                } else {
                                    context3 = null;
                                }
                                float fDip2Px = UIUtils.dip2Px(context3, 6.0f);
                                View view12 = c08gy3.e;
                                if (view12 != null) {
                                    context4 = view12.getContext();
                                } else {
                                    context4 = null;
                                }
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0107002_4(c08gy3, screenHeight, screenWidth2, i, i2, i4, fDip2Px, UIUtils.dip2Px(context4, 1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"), 0));
                                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08G7
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        c08gy3.f1282t = VideoScaleAnimState.COMPLETED;
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        c08gy3.f1282t = VideoScaleAnimState.RUNNING;
                                    }
                                });
                                ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat2.setStartDelay(1000L);
                                valueAnimatorOfFloat2.setDuration(300L);
                                AppCompatButton appCompatButton = c08gy3.h;
                                if (appCompatButton != null) {
                                    background = appCompatButton.getBackground();
                                } else {
                                    background = null;
                                }
                                if (background instanceof GradientDrawable) {
                                    gradientDrawable = (GradientDrawable) background;
                                    if (gradientDrawable != null) {
                                        gradientDrawable.mutate();
                                    }
                                } else {
                                    gradientDrawable = null;
                                }
                                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS0S0203000_4(gradientDrawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#573A3A3A"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), c08gy3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"), 1));
                                ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat3.setStartDelay(c08gy3.s);
                                valueAnimatorOfFloat3.setDuration(500L);
                                valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
                                View view13 = c08gy3.e;
                                if (view13 != null) {
                                    context5 = view13.getContext();
                                }
                                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS3S0100001_4(UIUtils.dip2Px(context5, 10.0f), c08gy3, 3));
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.08G5
                                    public DelegateAnimatorListener _d_p;
                                    public boolean a;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        this.a = true;
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        if (!this.a) {
                                            ViewGroup viewGroup = c08gy3.f;
                                            if (viewGroup != null) {
                                                viewGroup.setVisibility(0);
                                            }
                                            ViewGroup viewGroup2 = c08gy3.g;
                                            if (viewGroup2 != null) {
                                                viewGroup2.setVisibility(0);
                                            }
                                        }
                                    }
                                });
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.setStartDelay(1300L);
                                animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                                animatorSet.start();
                                c08gy3.f1281m = animatorSet;
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZIZ(Context context, LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a41, parent, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a0u);
        this.d = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kel);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a0v);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uj3);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uks);
        this.h = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uh7);
    }
}
