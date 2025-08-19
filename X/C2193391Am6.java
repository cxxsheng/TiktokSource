package X;

import Y.ACListenerS25S0200000_12;
import android.animation.Animator;
import android.content.res.Resources;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Am6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193391Am6 {
    public C2193481AmF LIZ;
    public C2193751Amg LIZIZ;
    public boolean LIZJ;
    public final C2193651AmW LIZLLL = new InterfaceC2193841Amp() { // from class: X.1AmW
        @Override // X.InterfaceC2193841Amp
        public final void LIZIZ() {
            this.LIZ.LIZJ = true;
        }

        @Override // X.InterfaceC2193841Amp
        public final void LIZ() {
            C2193391Am6 c2193391Am6 = this.LIZ;
            c2193391Am6.LIZJ = false;
            C2193331Am0 c2193331Am0 = c2193391Am6.LJ;
            c2193391Am6.LJ = null;
            if (c2193331Am0 != null) {
                c2193391Am6.LIZ(c2193331Am0, false);
            }
        }
    };
    public C2193331Am0 LJ;

    public final void LIZ(C2193331Am0 collectViewData, boolean z) {
        Object objCreateFailure;
        String str;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        Intrinsics.checkNotNullParameter(collectViewData, "collectViewData");
        if (this.LIZJ && !z) {
            this.LJ = collectViewData;
            return;
        }
        final C2193481AmF c2193481AmF = this.LIZ;
        if (c2193481AmF != null) {
            if (z && (lottieAnimationView = c2193481AmF.LIZIZ) != null && lottieAnimationView.isAnimating() && (lottieAnimationView2 = c2193481AmF.LIZIZ) != null) {
                lottieAnimationView2.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView3 = c2193481AmF.LIZIZ;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setEnabled(collectViewData.LJ);
            }
            LottieAnimationView lottieAnimationView4 = c2193481AmF.LIZIZ;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setAlpha(collectViewData.LIZLLL);
            }
            LottieAnimationView lottieAnimationView5 = c2193481AmF.LIZIZ;
            if (lottieAnimationView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lottieAnimationView5, new ACListenerS25S0200000_12(c2193481AmF, collectViewData, 38));
            }
            LottieAnimationView lottieAnimationView6 = c2193481AmF.LIZIZ;
            if (lottieAnimationView6 != null) {
                Object obj = null;
                try {
                    Resources resources = lottieAnimationView6.getResources();
                    if (resources != null) {
                        Object[] objArr = new Object[2];
                        if (collectViewData.LIZIZ) {
                            str = "已";
                        } else {
                            str = "未";
                        }
                        objArr[0] = str;
                        objArr[1] = C2193211Alo.LIZ(collectViewData.LIZJ);
                        objCreateFailure = resources.getString(R.string.__res_0x7f115bfc, objArr);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min7.vie3.inf129.fav3.col60", "ucol1v", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                lottieAnimationView6.setContentDescription((CharSequence) obj);
            }
            float f = 1.0f;
            if (collectViewData.LIZ) {
                final boolean z2 = collectViewData.LIZIZ;
                if (z2) {
                    LottieAnimationView lottieAnimationView7 = c2193481AmF.LIZIZ;
                    if (lottieAnimationView7 != null) {
                        lottieAnimationView7.cancelAnimation();
                    }
                    final LottieAnimationView lottieAnimationView8 = c2193481AmF.LIZIZ;
                    if (lottieAnimationView8 != null) {
                        lottieAnimationView8.setMinAndMaxProgress(0.0f, 0.72f);
                        lottieAnimationView8.addAnimatorListener(new AbstractC299820BiL() { // from class: X.1AmM
                            public DelegateAnimatorListener _d_p;

                            @Override // X.AbstractC299820BiL
                            public final void LIZLLL(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                c2193481AmF.LIZLLL.LIZIZ();
                            }

                            @Override // X.AbstractC299820BiL
                            public final void LIZ(Animator animation) {
                                float f2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C2193481AmF c2193481AmF2 = c2193481AmF;
                                boolean z3 = z2;
                                c2193481AmF2.getClass();
                                if (z3) {
                                    f2 = 0.72f;
                                } else {
                                    f2 = 1.0f;
                                }
                                LottieAnimationView lottieAnimationView9 = c2193481AmF2.LIZIZ;
                                if (lottieAnimationView9 != null) {
                                    lottieAnimationView9.setMinAndMaxProgress(f2, f2);
                                }
                                LottieAnimationView lottieAnimationView10 = c2193481AmF2.LIZIZ;
                                if (lottieAnimationView10 != null) {
                                    lottieAnimationView10.setProgress(f2);
                                }
                                C2193481AmF c2193481AmF3 = c2193481AmF;
                                c2193481AmF3.LIZJ = false;
                                c2193481AmF3.LIZLLL.LIZ();
                                lottieAnimationView8.removeAnimatorListener(this);
                            }

                            @Override // X.AbstractC299820BiL
                            public final void LIZIZ(Animator animation) {
                                float f2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C2193481AmF c2193481AmF2 = c2193481AmF;
                                boolean z3 = z2;
                                c2193481AmF2.getClass();
                                if (z3) {
                                    f2 = 0.72f;
                                } else {
                                    f2 = 1.0f;
                                }
                                LottieAnimationView lottieAnimationView9 = c2193481AmF2.LIZIZ;
                                if (lottieAnimationView9 != null) {
                                    lottieAnimationView9.setMinAndMaxProgress(f2, f2);
                                }
                                LottieAnimationView lottieAnimationView10 = c2193481AmF2.LIZIZ;
                                if (lottieAnimationView10 != null) {
                                    lottieAnimationView10.setProgress(f2);
                                }
                                C2193481AmF c2193481AmF3 = c2193481AmF;
                                c2193481AmF3.LIZJ = false;
                                c2193481AmF3.LIZLLL.LIZ();
                                lottieAnimationView8.removeAnimatorListener(this);
                            }
                        });
                        lottieAnimationView8.playAnimation();
                    }
                } else {
                    LottieAnimationView lottieAnimationView9 = c2193481AmF.LIZIZ;
                    if (lottieAnimationView9 != null) {
                        lottieAnimationView9.cancelAnimation();
                    }
                    final LottieAnimationView lottieAnimationView10 = c2193481AmF.LIZIZ;
                    if (lottieAnimationView10 != null) {
                        lottieAnimationView10.setMinAndMaxProgress(0.72f, 1.0f);
                        lottieAnimationView10.addAnimatorListener(new AbstractC299820BiL() { // from class: X.1AmM
                            public DelegateAnimatorListener _d_p;

                            @Override // X.AbstractC299820BiL
                            public final void LIZLLL(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                c2193481AmF.LIZLLL.LIZIZ();
                            }

                            @Override // X.AbstractC299820BiL
                            public final void LIZ(Animator animation) {
                                float f2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C2193481AmF c2193481AmF2 = c2193481AmF;
                                boolean z3 = z2;
                                c2193481AmF2.getClass();
                                if (z3) {
                                    f2 = 0.72f;
                                } else {
                                    f2 = 1.0f;
                                }
                                LottieAnimationView lottieAnimationView92 = c2193481AmF2.LIZIZ;
                                if (lottieAnimationView92 != null) {
                                    lottieAnimationView92.setMinAndMaxProgress(f2, f2);
                                }
                                LottieAnimationView lottieAnimationView102 = c2193481AmF2.LIZIZ;
                                if (lottieAnimationView102 != null) {
                                    lottieAnimationView102.setProgress(f2);
                                }
                                C2193481AmF c2193481AmF3 = c2193481AmF;
                                c2193481AmF3.LIZJ = false;
                                c2193481AmF3.LIZLLL.LIZ();
                                lottieAnimationView10.removeAnimatorListener(this);
                            }

                            @Override // X.AbstractC299820BiL
                            public final void LIZIZ(Animator animation) {
                                float f2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C2193481AmF c2193481AmF2 = c2193481AmF;
                                boolean z3 = z2;
                                c2193481AmF2.getClass();
                                if (z3) {
                                    f2 = 0.72f;
                                } else {
                                    f2 = 1.0f;
                                }
                                LottieAnimationView lottieAnimationView92 = c2193481AmF2.LIZIZ;
                                if (lottieAnimationView92 != null) {
                                    lottieAnimationView92.setMinAndMaxProgress(f2, f2);
                                }
                                LottieAnimationView lottieAnimationView102 = c2193481AmF2.LIZIZ;
                                if (lottieAnimationView102 != null) {
                                    lottieAnimationView102.setProgress(f2);
                                }
                                C2193481AmF c2193481AmF3 = c2193481AmF;
                                c2193481AmF3.LIZJ = false;
                                c2193481AmF3.LIZLLL.LIZ();
                                lottieAnimationView10.removeAnimatorListener(this);
                            }
                        });
                        lottieAnimationView10.playAnimation();
                    }
                }
            } else {
                boolean z3 = collectViewData.LIZIZ;
                LottieAnimationView lottieAnimationView11 = c2193481AmF.LIZIZ;
                if (lottieAnimationView11 != null) {
                    lottieAnimationView11.cancelAnimation();
                }
                if (z3) {
                    f = 0.72f;
                }
                LottieAnimationView lottieAnimationView12 = c2193481AmF.LIZIZ;
                if (lottieAnimationView12 != null) {
                    lottieAnimationView12.setMinAndMaxProgress(f, f);
                }
                LottieAnimationView lottieAnimationView13 = c2193481AmF.LIZIZ;
                if (lottieAnimationView13 != null) {
                    lottieAnimationView13.setProgress(f);
                }
                c2193481AmF.LIZJ = false;
            }
        }
        C2193751Amg c2193751Amg = this.LIZIZ;
        if (c2193751Amg != null) {
            int i = collectViewData.LIZJ;
            TextView textView = c2193751Amg.LIZ;
            if (textView != null) {
                textView.setText(C2193211Alo.LIZ(i));
            }
        }
    }
}
