package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IMatchHotMessage;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.LiveMatchMessageDegradeConfig;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0s3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616200s3D extends FrameLayout implements InterfaceC1609780rsr {
    public IMatchHotMessage A;
    public AnimatorSet B;
    public AnimatorSet C;
    public AnimatorSet D;
    public AnimatorSet E;
    public boolean F;
    public final int G;
    public final int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f3500J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public final int f3501O;
    public long a;
    public final HSImageView b;
    public final HSImageView c;
    public final ViewGroup d;
    public final ViewGroup e;
    public final ImageView f;
    public final ViewGroup g;
    public InterfaceC1616640s3v h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public RunnableC1616250s3I l;

    /* renamed from: m, reason: collision with root package name */
    public RunnableC1616260s3J f3502m;
    public RunnableC1616270s3K n;
    public RunnableC1616380s3V o;
    public RunnableC1616400s3X p;
    public AnimatedDrawable2 q;
    public AnimatedDrawable2 r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f3503t;
    public int u;
    public int v;
    public final long w;
    public final long x;
    public boolean y;
    public PriorityBlockingQueue<IMatchHotMessage> z;

    public final AnimatorSet getComboAnimSet() {
        return this.E;
    }

    public final int getComboCountMarginLeft() {
        return this.M;
    }

    public final int getComboPartMarginLeft() {
        return this.L;
    }

    public final int getComboPartMarginRight() {
        return this.N;
    }

    public final int getContentPartMarginLeft() {
        return this.K;
    }

    public final IMatchHotMessage getCurShowMsg() {
        return this.A;
    }

    public final AnimatorSet getEnterInAnimSet() {
        return this.B;
    }

    public final AnimatorSet getExitAnimatorSets() {
        return this.D;
    }

    public final long getIconIndex() {
        return this.a;
    }

    public final int getImgLoadCount() {
        return this.f3500J;
    }

    public final int getNeedExit() {
        return this.H;
    }

    public final AnimatorSet getScaleAnimatorSets() {
        return this.C;
    }

    public final int getSpreadBgOverlapWidth() {
        return this.f3501O;
    }

    public final int getStatus() {
        return this.I;
    }

    public final int getUnInit() {
        return this.G;
    }

    private final PriorityBlockingQueue<IMatchHotMessage> getQueue() {
        PriorityBlockingQueue<IMatchHotMessage> priorityBlockingQueue = this.z;
        if (priorityBlockingQueue == null) {
            PriorityBlockingQueue<IMatchHotMessage> priorityBlockingQueue2 = new PriorityBlockingQueue<>(11, new Comparator() { // from class: X.0s36
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    IMatchHotMessage msg1 = (IMatchHotMessage) obj;
                    IMatchHotMessage msg2 = (IMatchHotMessage) obj2;
                    Intrinsics.checkNotNullParameter(msg1, "msg1");
                    Intrinsics.checkNotNullParameter(msg2, "msg2");
                    return Intrinsics.compare(msg1.getSequenceId(), msg2.getSequenceId());
                }
            });
            this.z = priorityBlockingQueue2;
            return priorityBlockingQueue2;
        }
        return priorityBlockingQueue;
    }

    @Override // X.InterfaceC1609780rsr
    public final boolean LIZ() {
        LiveMatchMessageDegradeConfig value = C1609750rso.LIZ.getValue();
        if (value == null || !value.getMatchHotDegradeConfig()) {
            return false;
        }
        return true;
    }

    public final void setComboAnimSet(AnimatorSet animatorSet) {
        this.E = animatorSet;
    }

    public final void setCurShowMsg(IMatchHotMessage iMatchHotMessage) {
        this.A = iMatchHotMessage;
    }

    public final void setEnterInAnimSet(AnimatorSet animatorSet) {
        this.B = animatorSet;
    }

    public final void setExitAnimatorSets(AnimatorSet animatorSet) {
        this.D = animatorSet;
    }

    public final void setIconIndex(long j) {
        this.a = j;
    }

    public final void setImgLoadCount(int i) {
        this.f3500J = i;
    }

    public final void setRunning(boolean z) {
        this.F = z;
    }

    public final void setScaleAnimatorSets(AnimatorSet animatorSet) {
        this.C = animatorSet;
    }

    public final void setStatus(int i) {
        this.I = i;
    }

    public void setManagerCallBack(InterfaceC1616640s3v c) {
        Intrinsics.checkNotNullParameter(c, "c");
        this.h = c;
    }

    public static void LIZIZ(AnimatorSet animatorSet) {
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            animatorSet.cancel();
        }
    }

    public final void LIZJ(IMatchHotMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        getQueue().add(msg);
    }

    public final void LIZLLL(IMatchHotMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMatchHotMessage iMatchHotMessage = this.A;
        if (iMatchHotMessage != null && msg.getTriggerTimestamp() == iMatchHotMessage.getTriggerTimestamp()) {
            getQueue().add(msg);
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
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.mat3.ui.mat22", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_match_ui_MatchHotMsgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.0s3J] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.0s3I] */
    /* JADX WARN: Type inference failed for: r0v46, types: [X.0s3K] */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0s3V] */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0s3X] */
    public C1616200s3D(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.s = 50L;
        this.f3503t = 50L;
        this.w = 5000L;
        this.x = 500L;
        this.G = -1;
        this.H = 2;
        this.I = -1;
        this.K = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c88);
        this.L = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c86);
        this.M = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c85);
        this.N = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c87);
        this.f3501O = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c89);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3f33, this);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nui);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qkl);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qkm);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xe8);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0a2_res_0x7f0aab8c);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d82);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr0);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr1);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr3);
        this.f3502m = new Runnable() { // from class: X.0s3J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1616200s3D c1616200s3D = this.a;
                c1616200s3D.getClass();
                AnimatorSet animatorSet = new AnimatorSet();
                Animator[] animatorArr = new Animator[3];
                ViewGroup viewGroup = c1616200s3D.d;
                if (viewGroup != null) {
                    ManyAnimator.Companion.getClass();
                    ValueAnimator valueAnimatorLIZIZ = C1610470rty.LIZIZ(viewGroup, "alpha", 0.0f, 1.0f);
                    valueAnimatorLIZIZ.setDuration(500L);
                    animatorArr[0] = valueAnimatorLIZIZ;
                    ViewGroup viewGroup2 = c1616200s3D.d;
                    if (viewGroup2 != null) {
                        animatorArr[1] = C1616290s3M.LIZJ(viewGroup2, "scaleX");
                        ViewGroup viewGroup3 = c1616200s3D.d;
                        if (viewGroup3 != null) {
                            animatorArr[2] = C1616290s3M.LIZJ(viewGroup3, "scaleY");
                            animatorSet.playTogether(animatorArr);
                            c1616200s3D.B = animatorSet;
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0s3H
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Animatable animatable;
                                    AnimatedDrawable2 animatedDrawable2;
                                    Object animatable2;
                                    long j;
                                    int frameCount;
                                    DraweeController controller;
                                    DraweeController controller2;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C1616200s3D c1616200s3D2 = c1616200s3D;
                                    if (c1616200s3D2.F) {
                                        ViewGroup viewGroup4 = c1616200s3D2.e;
                                        if (viewGroup4 != null) {
                                            viewGroup4.setPivotX(0.0f);
                                        }
                                        ViewGroup viewGroup5 = c1616200s3D.e;
                                        if (viewGroup5 != null) {
                                            viewGroup5.setPivotY(viewGroup5.getHeight() / 2.0f);
                                        }
                                        ViewGroup viewGroup6 = c1616200s3D.g;
                                        if (viewGroup6 != null) {
                                            viewGroup6.setPivotX(0.0f);
                                        }
                                        ViewGroup viewGroup7 = c1616200s3D.g;
                                        if (viewGroup7 != null) {
                                            viewGroup7.setPivotY(viewGroup7.getHeight());
                                        }
                                        C1616200s3D c1616200s3D3 = c1616200s3D;
                                        c1616200s3D3.getClass();
                                        if (!C1609740rsn.LIZ(c1616200s3D3)) {
                                            final C1616200s3D c1616200s3D4 = c1616200s3D;
                                            c1616200s3D4.getClass();
                                            c1616200s3D4.C = new AnimatorSet();
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            Animator[] animatorArr2 = new Animator[2];
                                            ViewGroup viewGroup8 = c1616200s3D4.e;
                                            if (viewGroup8 != null) {
                                                animatorArr2[0] = C1616290s3M.LIZIZ(viewGroup8, "scaleX", 0.99f, 1.0f, 100L, 0.0f, 0.0f, 0.58f, 1.0f);
                                                ViewGroup viewGroup9 = c1616200s3D4.e;
                                                if (viewGroup9 != null) {
                                                    int frameCount2 = 1;
                                                    animatorArr2[1] = C1616290s3M.LIZIZ(viewGroup9, "scaleY", 0.99f, 1.0f, 100L, 0.0f, 0.0f, 0.58f, 1.0f);
                                                    animatorSet2.playTogether(animatorArr2);
                                                    AnimatorSet animatorSet3 = new AnimatorSet();
                                                    Animator[] animatorArr3 = new Animator[1];
                                                    ViewGroup viewGroup10 = c1616200s3D4.e;
                                                    if (viewGroup10 != null) {
                                                        animatorArr3[0] = C1616290s3M.LIZIZ(viewGroup10, "scaleX", 1.0f, 1.0f, 300L, 0.0f, 0.0f, 0.58f, 1.0f);
                                                        animatorSet3.playSequentially(animatorArr3);
                                                        AnimatorSet animatorSet4 = new AnimatorSet();
                                                        Animator[] animatorArr4 = new Animator[2];
                                                        ViewGroup viewGroup11 = c1616200s3D4.e;
                                                        if (viewGroup11 != null) {
                                                            animatorArr4[0] = C1616290s3M.LIZIZ(viewGroup11, "scaleX", 1.0f, 1.01f, 100L, 0.0f, 0.0f, 0.58f, 1.0f);
                                                            ViewGroup viewGroup12 = c1616200s3D4.e;
                                                            if (viewGroup12 != null) {
                                                                animatorArr4[1] = C1616290s3M.LIZIZ(viewGroup12, "scaleY", 1.0f, 1.01f, 100L, 0.0f, 0.0f, 0.58f, 1.0f);
                                                                animatorSet4.playTogether(animatorArr4);
                                                                AnimatorSet animatorSet5 = new AnimatorSet();
                                                                Animator[] animatorArr5 = new Animator[1];
                                                                ViewGroup viewGroup13 = c1616200s3D4.e;
                                                                if (viewGroup13 != null) {
                                                                    animatorArr5[0] = C1616290s3M.LIZIZ(viewGroup13, "scaleX", 1.01f, 1.01f, 300L, 0.0f, 0.0f, 0.58f, 1.0f);
                                                                    animatorSet5.playSequentially(animatorArr5);
                                                                    AnimatorSet animatorSet6 = new AnimatorSet();
                                                                    AnimatorSet animatorSet7 = new AnimatorSet();
                                                                    Animator[] animatorArr6 = new Animator[2];
                                                                    ViewGroup viewGroup14 = c1616200s3D4.e;
                                                                    if (viewGroup14 != null) {
                                                                        animatorArr6[0] = C1616290s3M.LIZIZ(viewGroup14, "scaleX", 1.01f, 0.95f, 100L, 0.26f, 0.0f, 0.6f, 0.2f);
                                                                        ViewGroup viewGroup15 = c1616200s3D4.e;
                                                                        if (viewGroup15 != null) {
                                                                            animatorArr6[1] = C1616290s3M.LIZIZ(viewGroup15, "scaleY", 1.01f, 0.95f, 100L, 0.26f, 0.0f, 0.6f, 0.2f);
                                                                            animatorSet7.playTogether(animatorArr6);
                                                                            AnimatorSet animatorSet8 = new AnimatorSet();
                                                                            Animator[] animatorArr7 = new Animator[2];
                                                                            ViewGroup viewGroup16 = c1616200s3D4.e;
                                                                            if (viewGroup16 != null) {
                                                                                animatorArr7[0] = C1616290s3M.LIZIZ(viewGroup16, "scaleX", 0.95f, 0.99f, 300L, 0.4f, 0.8f, 0.74f, 1.0f);
                                                                                ViewGroup viewGroup17 = c1616200s3D4.e;
                                                                                if (viewGroup17 != null) {
                                                                                    animatorArr7[1] = C1616290s3M.LIZIZ(viewGroup17, "scaleY", 0.95f, 0.99f, 300L, 0.4f, 0.8f, 0.74f, 1.0f);
                                                                                    animatorSet8.playTogether(animatorArr7);
                                                                                    animatorSet6.playSequentially(animatorSet7, animatorSet8);
                                                                                    AnimatorSet animatorSet9 = new AnimatorSet();
                                                                                    Animator[] animatorArr8 = new Animator[1];
                                                                                    ViewGroup viewGroup18 = c1616200s3D4.e;
                                                                                    if (viewGroup18 != null) {
                                                                                        ManyAnimator.Companion.getClass();
                                                                                        ValueAnimator valueAnimatorLIZIZ2 = C1610470rty.LIZIZ(viewGroup18, "scaleX", 0.99f, 0.99f);
                                                                                        valueAnimatorLIZIZ2.setDuration(300L);
                                                                                        animatorArr8[0] = valueAnimatorLIZIZ2;
                                                                                        animatorSet9.playTogether(animatorArr8);
                                                                                        AnimatorSet animatorSet10 = c1616200s3D4.C;
                                                                                        if (animatorSet10 != null) {
                                                                                            animatorSet10.playSequentially(animatorSet2, animatorSet3, animatorSet4, animatorSet5, animatorSet6, animatorSet9);
                                                                                        }
                                                                                        AnimatorSet animatorSet11 = c1616200s3D4.C;
                                                                                        if (animatorSet11 != null) {
                                                                                            TimonTransmit.android_animation_Animator_addListener(animatorSet11, new AnimatorListenerAdapter() { // from class: X.0s3T
                                                                                                public DelegateAnimatorListener _d_p;

                                                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                                                public final void onAnimationEnd(Animator animation2) {
                                                                                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                                                                                    C1616200s3D c1616200s3D5 = c1616200s3D4;
                                                                                                    if (c1616200s3D5.F && c1616200s3D5.getStatus() != c1616200s3D4.getNeedExit()) {
                                                                                                        C1616200s3D c1616200s3D6 = c1616200s3D4;
                                                                                                        c1616200s3D6.u = 0;
                                                                                                        c1616200s3D6.v = 0;
                                                                                                        AnimatedDrawable2 animatedDrawable22 = c1616200s3D6.r;
                                                                                                        if (animatedDrawable22 != null) {
                                                                                                            animatedDrawable22.stop();
                                                                                                        }
                                                                                                        AnimatedDrawable2 animatedDrawable23 = c1616200s3D6.r;
                                                                                                        if (animatedDrawable23 != null) {
                                                                                                            animatedDrawable23.start();
                                                                                                        }
                                                                                                        AnimatorSet scaleAnimatorSets = c1616200s3D4.getScaleAnimatorSets();
                                                                                                        if (scaleAnimatorSets != null) {
                                                                                                            scaleAnimatorSets.start();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            });
                                                                                        }
                                                                                        AnimatorSet animatorSet12 = c1616200s3D4.C;
                                                                                        if (animatorSet12 != null) {
                                                                                            animatorSet12.start();
                                                                                        }
                                                                                        HSImageView hSImageView = c1616200s3D4.c;
                                                                                        AnimatedDrawable2 animatedDrawable22 = null;
                                                                                        if (hSImageView != null && (controller2 = hSImageView.getController()) != null) {
                                                                                            animatable = controller2.getAnimatable();
                                                                                        } else {
                                                                                            animatable = null;
                                                                                        }
                                                                                        if (animatable instanceof AnimatedDrawable2) {
                                                                                            animatedDrawable2 = (AnimatedDrawable2) animatable;
                                                                                        } else {
                                                                                            animatedDrawable2 = null;
                                                                                        }
                                                                                        c1616200s3D4.q = animatedDrawable2;
                                                                                        HSImageView hSImageView2 = c1616200s3D4.b;
                                                                                        if (hSImageView2 != null && (controller = hSImageView2.getController()) != null) {
                                                                                            animatable2 = controller.getAnimatable();
                                                                                        } else {
                                                                                            animatable2 = null;
                                                                                        }
                                                                                        if (animatable2 instanceof AnimatedDrawable2) {
                                                                                            animatedDrawable22 = (AnimatedDrawable2) animatable2;
                                                                                        }
                                                                                        c1616200s3D4.r = animatedDrawable22;
                                                                                        AnimatedDrawable2 animatedDrawable23 = c1616200s3D4.q;
                                                                                        long j2 = 50;
                                                                                        if (animatedDrawable23 != null) {
                                                                                            long loopDurationMs = animatedDrawable23.getLoopDurationMs();
                                                                                            AnimatedDrawable2 animatedDrawable24 = c1616200s3D4.q;
                                                                                            if (animatedDrawable24 != null) {
                                                                                                frameCount = animatedDrawable24.getFrameCount();
                                                                                            } else {
                                                                                                frameCount = 1;
                                                                                            }
                                                                                            j = loopDurationMs / frameCount;
                                                                                        } else {
                                                                                            j = 50;
                                                                                        }
                                                                                        c1616200s3D4.s = j;
                                                                                        AnimatedDrawable2 animatedDrawable25 = c1616200s3D4.r;
                                                                                        if (animatedDrawable25 != null) {
                                                                                            long loopDurationMs2 = animatedDrawable25.getLoopDurationMs();
                                                                                            AnimatedDrawable2 animatedDrawable26 = c1616200s3D4.r;
                                                                                            if (animatedDrawable26 != null) {
                                                                                                frameCount2 = animatedDrawable26.getFrameCount();
                                                                                            }
                                                                                            j2 = loopDurationMs2 / frameCount2;
                                                                                        }
                                                                                        c1616200s3D4.f3503t = j2;
                                                                                        TimonTransmit.android_view_View_post(c1616200s3D4, c1616200s3D4.o);
                                                                                        AnimatedDrawable2 animatedDrawable27 = c1616200s3D4.r;
                                                                                        if (animatedDrawable27 != null) {
                                                                                            animatedDrawable27.start();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            });
                            AnimatorSet animatorSet2 = c1616200s3D.B;
                            if (animatorSet2 != null) {
                                animatorSet2.start();
                            }
                        }
                    }
                }
            }
        };
        this.l = new Runnable() { // from class: X.0s3I
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMatchHotMessage iMatchHotMessagePoll;
                Long lValueOf;
                C1616200s3D c1616200s3D = this.a;
                if (c1616200s3D.z != null && (!r2.isEmpty())) {
                    PriorityBlockingQueue<IMatchHotMessage> priorityBlockingQueue = c1616200s3D.z;
                    String string = null;
                    if (priorityBlockingQueue != null) {
                        iMatchHotMessagePoll = priorityBlockingQueue.poll();
                    } else {
                        iMatchHotMessagePoll = null;
                    }
                    c1616200s3D.A = iMatchHotMessagePoll;
                    if (iMatchHotMessagePoll != null) {
                        lValueOf = Long.valueOf(iMatchHotMessagePoll.getCount());
                    } else {
                        lValueOf = null;
                    }
                    TextView textView = c1616200s3D.i;
                    if (textView != null) {
                        if (lValueOf != null) {
                            string = lValueOf.toString();
                        }
                        textView.setText(string);
                    }
                    c1616200s3D.E = new AnimatorSet();
                    AnimatorSet animatorSet = new AnimatorSet();
                    Animator[] animatorArr = new Animator[2];
                    ViewGroup viewGroup = c1616200s3D.g;
                    if (viewGroup != null) {
                        animatorArr[0] = C1616290s3M.LIZIZ(viewGroup, "scaleX", 1.0f, 1.15f, 50L, 0.0f, 0.0f, 1.0f, 1.0f);
                        ViewGroup viewGroup2 = c1616200s3D.g;
                        if (viewGroup2 != null) {
                            animatorArr[1] = C1616290s3M.LIZIZ(viewGroup2, "scaleY", 1.0f, 1.15f, 50L, 0.0f, 0.0f, 1.0f, 1.0f);
                            animatorSet.playTogether(animatorArr);
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            Animator[] animatorArr2 = new Animator[2];
                            ViewGroup viewGroup3 = c1616200s3D.g;
                            if (viewGroup3 != null) {
                                animatorArr2[0] = C1616290s3M.LIZIZ(viewGroup3, "scaleX", 1.15f, 1.0f, 350L, 0.0f, 0.0f, 1.0f, 1.0f);
                                ViewGroup viewGroup4 = c1616200s3D.g;
                                if (viewGroup4 != null) {
                                    animatorArr2[1] = C1616290s3M.LIZIZ(viewGroup4, "scaleY", 1.15f, 1.0f, 350L, 0.0f, 0.0f, 1.0f, 1.0f);
                                    animatorSet2.playTogether(animatorArr2);
                                    AnimatorSet animatorSet3 = c1616200s3D.E;
                                    if (animatorSet3 != null) {
                                        animatorSet3.playSequentially(animatorSet, animatorSet2);
                                    }
                                    AnimatorSet animatorSet4 = c1616200s3D.E;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                }
                            }
                        }
                    }
                }
                C1616200s3D c1616200s3D2 = this.a;
                TimonTransmit.android_view_View_postDelayed(c1616200s3D2, c1616200s3D2.l, c1616200s3D2.x);
            }
        };
        this.n = new Runnable() { // from class: X.0s3K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1616200s3D c1616200s3D = this.a;
                C1616200s3D.LIZIZ(c1616200s3D.getScaleAnimatorSets());
                TimonTransmit.android_view_View_removeCallbacks(c1616200s3D, c1616200s3D.o);
                TimonTransmit.android_view_View_removeCallbacks(c1616200s3D, c1616200s3D.p);
                AnimatorSet animatorSet = new AnimatorSet();
                c1616200s3D.D = animatorSet;
                animatorSet.play(ObjectAnimator.ofFloat(c1616200s3D.d, "alpha", 1.0f, 0.0f));
                AnimatorSet animatorSet2 = c1616200s3D.D;
                if (animatorSet2 != null) {
                    animatorSet2.setDuration(200L);
                }
                AnimatorSet animatorSet3 = c1616200s3D.D;
                if (animatorSet3 != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0s3U
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            InterfaceC1616640s3v interfaceC1616640s3v = c1616200s3D.h;
                            if (interfaceC1616640s3v != null) {
                                interfaceC1616640s3v.onDismiss();
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C1616200s3D c1616200s3D2 = c1616200s3D;
                            TimonTransmit.android_view_View_removeCallbacks(c1616200s3D2, c1616200s3D2.l);
                        }
                    });
                }
                AnimatorSet animatorSet4 = c1616200s3D.D;
                if (animatorSet4 != null) {
                    animatorSet4.start();
                }
            }
        };
        this.o = new Runnable() { // from class: X.0s3V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int frameCount;
                C1616200s3D c1616200s3D = this.a;
                int i = c1616200s3D.u;
                AnimatedDrawable2 animatedDrawable2 = c1616200s3D.q;
                if (animatedDrawable2 != null) {
                    frameCount = animatedDrawable2.getFrameCount() - 1;
                } else {
                    frameCount = 0;
                }
                if (i < frameCount) {
                    this.a.u++;
                } else {
                    C1616200s3D c1616200s3D2 = this.a;
                    c1616200s3D2.u = 0;
                    c1616200s3D2.v = 0;
                }
                C1616200s3D c1616200s3D3 = this.a;
                AnimatedDrawable2 animatedDrawable22 = c1616200s3D3.q;
                if (animatedDrawable22 != null) {
                    animatedDrawable22.jumpToFrame(c1616200s3D3.u);
                }
                C1616200s3D c1616200s3D4 = this.a;
                TimonTransmit.android_view_View_postDelayed(c1616200s3D4, c1616200s3D4.o, c1616200s3D4.s);
            }
        };
        this.p = new Runnable() { // from class: X.0s3X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int frameCount;
                C1616200s3D c1616200s3D = this.a;
                int i = c1616200s3D.v;
                AnimatedDrawable2 animatedDrawable2 = c1616200s3D.r;
                if (animatedDrawable2 != null) {
                    frameCount = animatedDrawable2.getFrameCount() - 1;
                } else {
                    frameCount = 0;
                }
                if (i < frameCount) {
                    this.a.v++;
                }
                C1616200s3D c1616200s3D2 = this.a;
                AnimatedDrawable2 animatedDrawable22 = c1616200s3D2.r;
                if (animatedDrawable22 != null) {
                    animatedDrawable22.jumpToFrame(c1616200s3D2.v);
                }
                C1616200s3D c1616200s3D3 = this.a;
                TimonTransmit.android_view_View_postDelayed(c1616200s3D3, c1616200s3D3.p, c1616200s3D3.f3503t);
            }
        };
    }
}
