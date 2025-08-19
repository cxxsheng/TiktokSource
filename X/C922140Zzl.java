package X;

import Y.AConsumerS109S0100000_22;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewFluencyOptV2;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922140Zzl extends C922180Zzp {
    public LottieAnimationView LJIIIIZZ;
    public LottieAnimationView LJIIIZ;
    public ImageView LJIIJ;
    public ImageView LJIIJJI;
    public SmartImageView LJIIL;
    public FrameLayout LJIILIIL;
    public final C922160Zzn LJIILJJIL = new C922160Zzn();
    public int LJIILL = -1;
    public int LJIILLIIL = -1;
    public int LJIIZILJ = -1;
    public final TransmitHandler LJIJ;
    public View LJIJI;
    public View LJIJJ;
    public FrameLayout LJIJJLI;
    public float LJIL;
    public final float LJJ;
    public final RunnableC922150Zzm LJJI;

    @Override // X.C922180Zzp, X.InterfaceC922090Zzg
    public final void LIZIZ() {
        LJI();
    }

    @Override // X.InterfaceC922090Zzg
    public final void onHolderPause() {
        LJFF();
    }

    @Override // X.InterfaceC922090Zzg
    public final void onPause() {
        LJFF();
    }

    @Override // X.InterfaceC922090Zzg
    public final void onViewHolderUnSelected() {
        LJFF();
    }

    @Override // X.InterfaceC922090Zzg
    public final void update() {
        LottieAnimationView lottieAnimationView;
        if (LJ() && (lottieAnimationView = this.LJII) != null) {
            C915890Zpg.LIZLLL(lottieAnimationView);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Zzm] */
    public C922140Zzl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveEntranceBreathProcessor_<init>_mHandler");
        this.LJIJ = transmitHandler;
        this.LJJ = 17.0f;
        this.LJJI = new Runnable() { // from class: X.0Zzm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LottieAnimationView lottieAnimationView = this.a.LJIIIIZZ;
                if (lottieAnimationView != null && !lottieAnimationView.isAnimating()) {
                    lottieAnimationView.setProgress(0.0f);
                    lottieAnimationView.resumeAnimation();
                }
            }
        };
    }

    public final void LJFF() {
        QmiHandler.removeCallbacks2(this.LJIJ, this.LJJI);
        LottieAnimationView lottieAnimationView = this.LJIIIZ;
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
        C922160Zzn c922160Zzn = this.LJIILJJIL;
        Disposable disposable = c922160Zzn.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Animator animator = c922160Zzn.LIZLLL;
        if (animator != null) {
            animator.cancel();
        }
        SmartImageView smartImageView = this.LJIIL;
        if (smartImageView != null) {
            smartImageView.stopAnimation();
        }
    }

    public final boolean LJ() {
        ILiveService liveService;
        C0ZTJ strategyOuterService;
        boolean z = false;
        if (this.LJIIL != null && !AppContextManager.INSTANCE.isDouyinLite() && (liveService = TTLiveService.getLiveService()) != null && (strategyOuterService = liveService.getStrategyOuterService()) != null && ((Number) strategyOuterService.LJFF("preview_degrade", 0, true, true)).intValue() == 1) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("match anim degrade: ");
        sb.append(z);
        C1EWF.LIZIZ(3, "BreathProcessor", StringBuilderCache.release(sb));
        return z;
    }

    public final void LJI() {
        LottieAnimationView lottieAnimationView = this.LJIIIZ;
        if (lottieAnimationView != null) {
            lottieAnimationView.setProgress(0.0f);
        }
        C922160Zzn c922160Zzn = this.LJIILJJIL;
        c922160Zzn.getClass();
        if (!ABManager.getInstance().getBooleanValue(true, "disable_live_prestream_guide_background", 31744, false)) {
            PreviewExposeData previewExposeData = c922160Zzn.LIZJ;
            if (previewExposeData != null && !previewExposeData.isShowMoreTime()) {
                Disposable disposable = c922160Zzn.LJ;
                if (disposable == null || disposable.isDisposed()) {
                    c922160Zzn.LJ = Observable.timer(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(c922160Zzn, 358), 139));
                }
            } else {
                ImageView imageView = c922160Zzn.LIZ;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    imageView.setAlpha(1.0f);
                }
            }
        }
        if (LJ()) {
            SmartImageView smartImageView = this.LJIIL;
            if (smartImageView != null) {
                smartImageView.setUserVisibleHint(true);
                smartImageView.setAttached(true);
                smartImageView.startAnimation();
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.LJIIIZ;
        if (lottieAnimationView2 == null) {
            return;
        }
        lottieAnimationView2.resumeAnimation();
    }

    @Override // X.InterfaceC922090Zzg
    public final void unBind() {
        LottieAnimationView lottieAnimationView;
        View view;
        this.LIZLLL = false;
        Context context = null;
        this.LIZ = null;
        this.LJ = null;
        this.LJFF = false;
        QmiHandler.removeCallbacks2(this.LJIJ, this.LJJI);
        LottieAnimationView lottieAnimationView2 = this.LJII;
        if (lottieAnimationView2 != null) {
            C915890Zpg.LJFF(lottieAnimationView2);
        }
        SmartImageView smartImageView = this.LJIIL;
        if (smartImageView != null) {
            C915890Zpg.LIZLLL(smartImageView);
        }
        LottieAnimationView lottieAnimationView3 = this.LJIIIIZZ;
        if (lottieAnimationView3 != null) {
            C915890Zpg.LIZLLL(lottieAnimationView3);
            Object parent = lottieAnimationView3.getParent();
            if ((parent instanceof FrameLayout) && (view = (View) parent) != null) {
                if (this.LJIIZILJ == -1) {
                    View view2 = this.LIZIZ;
                    if (view2 != null) {
                        context = view2.getContext();
                    }
                    this.LJIIZILJ = (int) UIUtils.dip2Px(context, 38.0f);
                }
                view.getLayoutParams().height = this.LJIIZILJ;
            }
            LottieAnimationView lottieAnimationView4 = this.LJIIIZ;
            if (lottieAnimationView4 != null && lottieAnimationView4.isAnimating() && (lottieAnimationView = this.LJIIIZ) != null) {
                lottieAnimationView.pauseAnimation();
            }
        }
        SmartImageView smartImageView2 = this.LJIIL;
        if (smartImageView2 != null) {
            smartImageView2.stopAnimation();
        }
        C922160Zzn c922160Zzn = this.LJIILJJIL;
        ImageView imageView = c922160Zzn.LIZ;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = c922160Zzn.LIZIZ;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        View view3 = this.LJIJI;
        if (view3 != null) {
            C915890Zpg.LJFF(view3);
        }
        View view4 = this.LJIJJ;
        if (view4 != null) {
            C915890Zpg.LJFF(view4);
        }
        float f = this.LJIL;
        if (f == 0.0f) {
            DmtTextView dmtTextView = this.LJI;
            if (dmtTextView != null) {
                dmtTextView.setTextSize(1, 20.0f);
            }
        } else {
            DmtTextView dmtTextView2 = this.LJI;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextSize(0, f);
            }
        }
        this.LJIL = 0.0f;
        this.LJIIZILJ = -1;
    }

    @Override // X.C922180Zzp, X.InterfaceC922090Zzg
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        LJI();
    }

    @Override // X.C922180Zzp, X.InterfaceC922090Zzg
    public final void LIZ(View itemView, Room room, VHPreviewContext vHPreviewContext, Map mobMap, boolean z) {
        View view;
        ImageView imageView;
        ImageView imageView2;
        View view2;
        float textSize;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        super.LIZ(itemView, room, vHPreviewContext, mobMap, z);
        this.LJIIIIZZ = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_0_res_0x7f0a5f47);
        this.LJIIL = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o5l);
        this.LJII = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_z_res_0x7f0a5f46);
        this.LJIILIIL = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.awg);
        this.LJIJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bak);
        this.LJIJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bam);
        this.LJIJJLI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o05);
        this.LJIIJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o5m);
        this.LJIIJJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o5n);
        Context context = null;
        if (!LivePreviewFluencyOptV2.LIZ()) {
            LottieAnimationView lottieAnimationView = this.LJIIIIZZ;
            this.LJIIIZ = lottieAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation("live_entrance_bg_inhance_typetwo.json");
            }
        } else {
            this.LJIIIZ = null;
        }
        if (this.LJIILL == -1) {
            this.LJIILL = (int) UIUtils.dip2Px(itemView.getContext(), 200.0f);
            this.LJIILLIIL = (int) UIUtils.dip2Px(itemView.getContext(), 65.0f);
        }
        if (this.LJIL == 0.0f) {
            DmtTextView dmtTextView = this.LJI;
            if (dmtTextView != null) {
                textSize = dmtTextView.getTextSize();
            } else {
                textSize = 0.0f;
            }
            this.LJIL = textSize;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "live_preview_guide_anim_switch", 31744, false)) {
            FrameLayout frameLayout = this.LJIILIIL;
            if (frameLayout != null) {
                C915890Zpg.LJFF(frameLayout);
            }
        } else {
            FrameLayout frameLayout2 = this.LJIILIIL;
            if (frameLayout2 != null) {
                C915890Zpg.LIZLLL(frameLayout2);
            }
        }
        if (z) {
            LottieAnimationView lottieAnimationView2 = this.LJIIIIZZ;
            if (lottieAnimationView2 != null) {
                Object parent = lottieAnimationView2.getParent();
                if ((parent instanceof FrameLayout) && (view2 = (View) parent) != null) {
                    this.LJIIZILJ = view2.getLayoutParams().height;
                    view2.getLayoutParams().height = this.LJIILLIIL;
                }
                if (LJ()) {
                    LottieAnimationView lottieAnimationView3 = this.LJII;
                    if (lottieAnimationView3 != null) {
                        C915890Zpg.LIZLLL(lottieAnimationView3);
                    }
                } else {
                    C922160Zzn c922160Zzn = this.LJIILJJIL;
                    ImageView imageView3 = this.LJIIJ;
                    ImageView imageView4 = this.LJIIJJI;
                    PreviewExposeData previewExposeData = this.LJ;
                    c922160Zzn.LIZ = imageView3;
                    c922160Zzn.LIZIZ = imageView4;
                    c922160Zzn.LIZJ = previewExposeData;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    PreviewExposeData previewExposeData2 = c922160Zzn.LIZJ;
                    if (previewExposeData2 != null && !previewExposeData2.isShowMoreTime() && (imageView2 = c922160Zzn.LIZ) != null) {
                        imageView2.setAlpha(0.0f);
                    }
                    ImageView imageView5 = c922160Zzn.LIZIZ;
                    if (imageView5 != null) {
                        imageView5.setVisibility(0);
                    }
                    if (c922160Zzn.LIZLLL == null && (imageView = c922160Zzn.LIZ) != null) {
                        c922160Zzn.LIZLLL = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
                    }
                    Animator animator = c922160Zzn.LIZLLL;
                    if (animator != null) {
                        animator.setDuration(5000L);
                    }
                }
                lottieAnimationView2.getLayoutParams().width = this.LJIILL;
                lottieAnimationView2.getLayoutParams().height = this.LJIILLIIL;
                C915890Zpg.LJFF(lottieAnimationView2);
                lottieAnimationView2.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0Zzk
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C922140Zzl c922140Zzl = this.a;
                        TransmitHandler transmitHandler = c922140Zzl.LJIJ;
                        RunnableC922150Zzm runnableC922150Zzm = c922140Zzl.LJJI;
                        List<Integer> list = AnonymousClass0360.LIZ;
                        transmitHandler.postDelayed(runnableC922150Zzm, 200L);
                    }
                });
                View view3 = this.LJIJI;
                if (view3 != null) {
                    C915890Zpg.LJ(view3);
                }
                View view4 = this.LJIJJ;
                if (view4 != null) {
                    C915890Zpg.LJ(view4);
                }
                DmtTextView dmtTextView2 = this.LJI;
                if (dmtTextView2 != null) {
                    dmtTextView2.setTextSize(1, this.LJJ);
                }
            }
            if (LJ()) {
                LottieAnimationView lottieAnimationView4 = this.LJIIIIZZ;
                if (lottieAnimationView4 != null) {
                    C915890Zpg.LIZLLL(lottieAnimationView4);
                }
                SmartImageView smartImageView = this.LJIIL;
                if (smartImageView != null) {
                    C915890Zpg.LJFF(smartImageView);
                    smartImageView.setImageResource(R.drawable.__res_0x7f0842e4);
                    smartImageView.getLayoutParams().width = (int) C915890Zpg.LIZ(158.0f);
                    smartImageView.getLayoutParams().height = (int) C915890Zpg.LIZ(40.0f);
                }
            }
            if (LivePreviewFluencyOptV2.LIZ()) {
                ((ViewGroup) itemView).setClipChildren(true);
                ViewGroup viewGroupLIZJ = C915890Zpg.LIZJ(itemView);
                if (viewGroupLIZJ != null) {
                    viewGroupLIZJ.setClipChildren(true);
                }
                LottieAnimationView lottieAnimationView5 = this.LJIIIIZZ;
                if (lottieAnimationView5 != null) {
                    C915890Zpg.LIZLLL(lottieAnimationView5);
                    return;
                }
                return;
            }
            ((ViewGroup) itemView).setClipChildren(false);
            ViewGroup viewGroupLIZJ2 = C915890Zpg.LIZJ(itemView);
            if (viewGroupLIZJ2 == null) {
                return;
            }
            viewGroupLIZJ2.setClipChildren(false);
            return;
        }
        LottieAnimationView lottieAnimationView6 = this.LJIIIIZZ;
        if (lottieAnimationView6 != null) {
            C915890Zpg.LIZLLL(lottieAnimationView6);
            Object parent2 = lottieAnimationView6.getParent();
            if ((parent2 instanceof FrameLayout) && (view = (View) parent2) != null) {
                if (this.LJIIZILJ == -1) {
                    View view5 = this.LIZIZ;
                    if (view5 != null) {
                        context = view5.getContext();
                    }
                    this.LJIIZILJ = (int) UIUtils.dip2Px(context, 38.0f);
                }
                view.getLayoutParams().height = this.LJIIZILJ;
            }
        }
        SmartImageView smartImageView2 = this.LJIIL;
        if (smartImageView2 != null) {
            C915890Zpg.LIZLLL(smartImageView2);
        }
        View view6 = this.LJIJI;
        if (view6 != null) {
            C915890Zpg.LJFF(view6);
        }
        View view7 = this.LJIJJ;
        if (view7 != null) {
            C915890Zpg.LJFF(view7);
        }
        float f = this.LJIL;
        if (f == 0.0f) {
            DmtTextView dmtTextView3 = this.LJI;
            if (dmtTextView3 == null) {
                return;
            }
            dmtTextView3.setTextSize(1, 20.0f);
            return;
        }
        DmtTextView dmtTextView4 = this.LJI;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setTextSize(0, f);
    }
}
