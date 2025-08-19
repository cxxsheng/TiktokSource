package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.pendant.view.FixOnlyLottieRevert;
import com.ss.android.ugc.aweme.specact.pendant.view.LottiePendant;
import com.ss.android.ugc.aweme.specact.pendant.view.OptimizedLottieAnimationView;
import com.ss.android.ugc.aweme.specact.pendant.view.PendantCanDrag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FP7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FP7 implements Observer<String> {
    public final /* synthetic */ LottiePendant a;
    public final /* synthetic */ InterfaceC2310391FOw b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ InputStream d;
    public final /* synthetic */ C1FPG e;

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
    }

    public final void LIZ(OptimizedLottieAnimationView optimizedLottieAnimationView) {
        InterfaceC2310391FOw interfaceC2310391FOw;
        this.a.n.h.setValue(Integer.valueOf(optimizedLottieAnimationView.getRepeatCount()));
        if (optimizedLottieAnimationView.getRepeatCount() != 0 && (interfaceC2310391FOw = this.b) != null) {
            interfaceC2310391FOw.LIZ();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e) throws IOException {
        Intrinsics.checkNotNullParameter(e, "e");
        CampaignLogger.INSTANCE.e("newpendant", e.toString());
        CrashlyticsWrapper.logException(e);
        Function0<Unit> function0 = this.a.g.LJ;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            InputStream inputStream = this.c;
            if (inputStream != null) {
                inputStream.close();
            }
            InputStream inputStream2 = this.d;
            if (inputStream2 != null) {
                inputStream2.close();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spe.pen1.v.LottiePendant$loadLottieResource$2", "oer", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("newpendant", "关闭Stream时，发生异常");
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [X.1EJ0] */
    @Override // io.reactivex.Observer
    public final void onNext(String t2) throws IOException {
        InputStream inputStream;
        final OptimizedLottieAnimationView optimizedLottieAnimationView;
        Intrinsics.checkNotNullParameter(t2, "t");
        final LottieAnimationView lottieAnimationView = this.a.B;
        final C1FPG c1fpg = this.e;
        final InterfaceC2310391FOw interfaceC2310391FOw = this.b;
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.1FOm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("展开态素材 onAnimationStart() called with: animation = [");
                sb.append(animation);
                sb.append(']');
                campaignLogger.d("newpendant", StringBuilderCache.release(sb));
                if (lottieAnimationView.getRepeatCount() != 0) {
                    lottieAnimationView.removeAnimatorListener(this);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Integer num;
                Intrinsics.checkNotNullParameter(animation, "animation");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("展开态素材 onAnimationEnd() called with: animation = [");
                sb.append(animation);
                sb.append(']');
                campaignLogger.d("newpendant", StringBuilderCache.release(sb));
                if (lottieAnimationView.getRepeatCount() == 0) {
                    if (((Boolean) FixOnlyLottieRevert.LIZ.getValue()).booleanValue() || ((num = c1fpg.LJIILJJIL) != null && num.intValue() == 0)) {
                        InterfaceC2310391FOw interfaceC2310391FOw2 = interfaceC2310391FOw;
                        if (interfaceC2310391FOw2 != null) {
                            interfaceC2310391FOw2.LIZIZ();
                        }
                        lottieAnimationView.removeAnimatorListener(this);
                    }
                }
            }
        });
        LottiePendant lottiePendant = this.a;
        LottieAnimationView lottieAnimationView2 = lottiePendant.B;
        if ((lottieAnimationView2 instanceof OptimizedLottieAnimationView) && (optimizedLottieAnimationView = (OptimizedLottieAnimationView) lottieAnimationView2) != null) {
            C1FPG c1fpg2 = this.e;
            if (optimizedLottieAnimationView.isShown()) {
                if (c1fpg2.LIZ) {
                    lottiePendant.b.setAlpha(0.0f);
                    lottiePendant.b.setScaleX(0.75f);
                    lottiePendant.b.setScaleY(0.75f);
                    lottiePendant.b.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                LIZ(optimizedLottieAnimationView);
            } else {
                final ?? r1 = new InterfaceC1383420lzl() { // from class: X.1EJ0
                    @Override // X.InterfaceC1383420lzl
                    public final void LIZ(int i, View changedView) {
                        Intrinsics.checkNotNullParameter(changedView, "changedView");
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onVisibilityChange() called with: changedView = [");
                        sb.append(changedView);
                        sb.append("], visibility = [");
                        sb.append(i);
                        sb.append(']');
                        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
                        if (i == 0) {
                            this.LIZ.LIZ(optimizedLottieAnimationView);
                        }
                    }
                };
                C1149970fvE.LJI(new Runnable() { // from class: X.0lzm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((ArrayList) optimizedLottieAnimationView.e).add(r1);
                    }
                });
            }
        }
        this.a.B.playAnimation();
        this.a.C.playAnimation();
        this.a.LJIIZILJ(this.b);
        try {
            if (!PendantCanDrag.LIZ() && (inputStream = this.c) != null) {
                inputStream.close();
            }
            InputStream inputStream2 = this.d;
            if (inputStream2 != null) {
                inputStream2.close();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.v.LottiePendant$loadLottieResource$2", "onex", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("newpendant", "关闭Stream时，发生异常");
        }
    }

    public C1FP7(LottiePendant lottiePendant, InterfaceC2310391FOw interfaceC2310391FOw, InputStream inputStream, InputStream inputStream2, C1FPG c1fpg) {
        this.a = lottiePendant;
        this.b = interfaceC2310391FOw;
        this.c = inputStream;
        this.d = inputStream2;
        this.e = c1fpg;
    }
}
