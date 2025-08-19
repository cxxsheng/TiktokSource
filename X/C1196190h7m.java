package X;

import Y.ACListenerS63S0100000_26;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.mob.ReturnToTopShowMobEvent;
import com.ss.android.ugc.aweme.utils.scrollcontroller.StaggeredScrollViewController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0h7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196190h7m {
    public static final int LJIIJJI;
    public static final int LJIIL;
    public final InterfaceC1193410h3I LIZ;
    public final C0ZKB LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final InterfaceC1177480gdb LJ;
    public final View LJFF;
    public final View LJI;
    public final int LJII;
    public ValueAnimator LJIIIIZZ;
    public boolean LJIIIZ;
    public final AUListenerS211S0100000_26 LJIIJ;

    public static boolean LIZ() {
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread()) && Looper.myLooper() != null) {
            return true;
        }
        return false;
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LJIIJJI = appContextManager.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a0e);
        LJIIL = appContextManager.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a0d);
    }

    public static void LIZJ() {
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("FileName", "ECSearchBackToTopHelper"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.h.ECSearchBackToTopHelper", "reportAnimationNotInMainThread", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1285320jRX c1285320jRX = new C1285320jRX();
        c1285320jRX.LIZ = "ec_search_animation_not_in_main_thread";
        c1285320jRX.LIZJ = jSONObject;
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
    }

    public final void LIZIZ() {
        if (LIZ()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0h7t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ValueAnimator valueAnimator = this.a.LJIIIIZZ;
                    if (valueAnimator != null) {
                        valueAnimator.end();
                    }
                }
            });
        } else {
            LIZJ();
        }
        this.LJIIIIZZ = null;
        View view = this.LJFF;
        if (view != null) {
            view.setVisibility(8);
        }
        this.LJIIIZ = false;
    }

    public C1196190h7m(C1183180gmn host, C0ZKB mobDelegate, View listContainer, View view, StaggeredScrollViewController scrollViewController, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(mobDelegate, "mobDelegate");
        Intrinsics.checkNotNullParameter(listContainer, "listContainer");
        Intrinsics.checkNotNullParameter(scrollViewController, "scrollViewController");
        this.LIZ = host;
        this.LIZIZ = mobDelegate;
        this.LIZJ = listContainer;
        this.LIZLLL = view;
        this.LJ = scrollViewController;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axg);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView = view != null ? (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk6) : null;
        this.LJII = LJIIJJI + LJIIL;
        this.LJIIJ = new AUListenerS211S0100000_26(this, 9);
        if (!z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f08548b);
            }
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f085484);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = DuxUnitExtensionKt.dp2px(36);
                layoutParams2.height = DuxUnitExtensionKt.dp2px(36);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
            scrollViewController.ng(new InterfaceC901630ZIo() { // from class: X.0h7n
                @Override // X.InterfaceC901630ZIo
                public final void Mq(float f) {
                    boolean z2;
                    if (this.a.LIZJ.getHeight() != 0 && f > this.a.LIZJ.getHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1196190h7m c1196190h7m = this.a;
                    if (c1196190h7m.LJIIIZ != z2) {
                        c1196190h7m.LJIIIZ = z2;
                        if (z2) {
                            if (C1196190h7m.LIZ()) {
                                final C1196190h7m c1196190h7m2 = this.a;
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0h7r
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ValueAnimator valueAnimator = c1196190h7m2.LJIIIIZZ;
                                        if (valueAnimator != null) {
                                            valueAnimator.end();
                                        }
                                    }
                                });
                            } else {
                                this.a.getClass();
                                C1196190h7m.LIZJ();
                            }
                            View view2 = this.a.LJFF;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.addUpdateListener(this.a.LJIIJ);
                            valueAnimatorOfFloat.setDuration(300L);
                            this.a.getClass();
                            if (C1196190h7m.LIZ()) {
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0h7v
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        valueAnimatorOfFloat.start();
                                    }
                                });
                            } else {
                                this.a.getClass();
                                C1196190h7m.LIZJ();
                            }
                            C1196190h7m c1196190h7m3 = this.a;
                            c1196190h7m3.LJIIIIZZ = valueAnimatorOfFloat;
                            C0ZKB c0zkb = c1196190h7m3.LIZIZ;
                            c0zkb.getClass();
                            ReturnToTopShowMobEvent returnToTopShowMobEvent = new ReturnToTopShowMobEvent();
                            c0zkb.LIZ(returnToTopShowMobEvent);
                            returnToTopShowMobEvent.post();
                            return;
                        }
                        if (C1196190h7m.LIZ()) {
                            final C1196190h7m c1196190h7m4 = this.a;
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0h7s
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ValueAnimator valueAnimator = c1196190h7m4.LJIIIIZZ;
                                    if (valueAnimator != null) {
                                        valueAnimator.end();
                                    }
                                }
                            });
                        } else {
                            this.a.getClass();
                            C1196190h7m.LIZJ();
                        }
                        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat2.addUpdateListener(this.a.LJIIJ);
                        final C1196190h7m c1196190h7m5 = this.a;
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0h7q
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
                                View view3 = c1196190h7m5.LJFF;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view3 = c1196190h7m5.LJFF;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                            }
                        });
                        valueAnimatorOfFloat2.setDuration(300L);
                        this.a.getClass();
                        if (C1196190h7m.LIZ()) {
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0h7w
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    valueAnimatorOfFloat2.start();
                                }
                            });
                        } else {
                            this.a.getClass();
                            C1196190h7m.LIZJ();
                        }
                        this.a.LJIIIIZZ = valueAnimatorOfFloat2;
                    }
                }
            });
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS63S0100000_26(this, 6));
            }
        }
    }
}
