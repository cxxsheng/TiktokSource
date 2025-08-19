package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.host.api.player.IPlayAbility;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.videoshop.api.IVideoBusinessInfoListener;
import com.ss.android.videoshop.api.IVideoPlayListener;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329890Cpk implements InterfaceC329980Cpt {
    public IVideoPlayListener.Stub LIZ;
    public boolean LIZIZ;
    public final C330000Cpv LIZJ = new C330000Cpv();
    public final /* synthetic */ C329880Cpj LIZLLL;

    @Override // X.InterfaceC329980Cpt
    public final boolean LLLILZLLLI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC329980Cpt
    public final C329710CpS getParams() {
        return this.LIZLLL.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    @Override // X.InterfaceC329980Cpt
    public final void LIZJ() {
        ?? r0 = this.LIZ;
        if (r0 != 0 && r0.isPlaying()) {
            InterfaceC329750CpW interfaceC329750CpW = this.LIZLLL.LIZ.LJFF;
            if (interfaceC329750CpW != null) {
                interfaceC329750CpW.LIZ();
                return;
            }
            return;
        }
        IPlayAbility iPlayAbilityLIZLLL = this.LIZLLL.LJII.LIZLLL();
        if (iPlayAbilityLIZLLL == null) {
            return;
        }
        iPlayAbilityLIZLLL.play();
    }

    public final void LJ() {
        InterfaceC330010Cpw interfaceC330010Cpw;
        IVideoBusinessInfoListener iVideoBusinessInfoListener = this.LIZ;
        if (iVideoBusinessInfoListener instanceof InterfaceC330010Cpw) {
            interfaceC330010Cpw = (InterfaceC330010Cpw) iVideoBusinessInfoListener;
        } else {
            interfaceC330010Cpw = null;
        }
        AbstractC329930Cpo abstractC329930Cpo = this.LIZLLL.LIZ.LIZLLL.LJI;
        if (interfaceC330010Cpw != null && abstractC329930Cpo != null) {
            interfaceC330010Cpw.LIZIZ(abstractC329930Cpo.LJI(this.LIZJ));
            IECVideoPlayer iECVideoPlayer = abstractC329930Cpo.LIZ;
            if (iECVideoPlayer == null || this.LIZIZ != iECVideoPlayer.isMute()) {
                LIZ(false);
            }
            IPlayAbility iPlayAbilityLIZLLL = LIZLLL();
            if (iPlayAbilityLIZLLL != null) {
                iPlayAbilityLIZLLL.resume();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    @Override // X.InterfaceC329980Cpt
    public final IPlayAbility LIZLLL() {
        boolean z;
        C329880Cpj c329880Cpj = this.LIZLLL;
        C329840Cpf c329840Cpf = c329880Cpj.LIZ.LIZLLL;
        if (this.LIZ == null) {
            PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
            C329630CpK c329630CpK = c329840Cpf.LJ;
            ViewGroup videoContainer = c329880Cpj.LJIIIIZZ.getVideoContainer();
            PlayerViewScene playerViewScene = c329840Cpf.LJ.LIZJ;
            AVScene aVScene = c329840Cpf.LIZLLL;
            ECPlayerOptions eCPlayerOptions = new ECPlayerOptions(false, true, 0, 0, 0, false, false, false, null, 509, null);
            if (this.LIZLLL.LIZ.LIZLLL.LJI != null) {
                z = true;
            } else {
                z = false;
            }
            eCPlayerOptions.setSharePlayer(z);
            playAbilityUtil.getClass();
            this.LIZ = (IVideoPlayListener.Stub) PlayAbilityUtil.LIZIZ(c329630CpK, videoContainer, playerViewScene, aVScene, eCPlayerOptions);
            LJ();
            ?? r0 = this.LIZ;
            if (r0 != 0) {
                r0.attachParent();
            }
            ?? r2 = this.LIZ;
            if (r2 != 0) {
                final C329880Cpj c329880Cpj2 = this.LIZLLL;
                r2.addListener(new PlayListener() { // from class: X.0Cpl
                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onCallCompleted() {
                        PlayListener.DefaultImpls.onCallCompleted(this);
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onBuffering(boolean z2) {
                        PlayListener.DefaultImpls.onBuffering(this, z2);
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onPlayCompletedFirstTime(String str) {
                        PlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onPlayPrepare(String str) {
                        PlayListener.DefaultImpls.onPlayPrepare(this, str);
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onPlayProgressChange(float f) {
                        PlayListener.DefaultImpls.onPlayProgressChange(this, f);
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onRenderFirstFrame(String str) {
                        onResumePlay(str);
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onPlayCompleted(String str) {
                        if (c329880Cpj2.LIZ.LIZ()) {
                            this.LIZIZ(false, false, true, false);
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v28, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onResumePlay(String str) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate;
                        ViewPropertyAnimator viewPropertyAnimatorAlpha;
                        InterfaceC329490Cp6 interfaceC329490Cp6;
                        C329880Cpj c329880Cpj3 = c329880Cpj2;
                        if (!c329880Cpj3.LIZLLL) {
                            c329880Cpj3.LIZLLL = true;
                            Float f = c329880Cpj3.LIZ.LIZLLL.LJII;
                            if (f != null) {
                                C329890Cpk c329890Cpk = this;
                                float fFloatValue = f.floatValue();
                                ?? r02 = c329890Cpk.LIZ;
                                if (r02 != 0) {
                                    r02.seek(fFloatValue);
                                }
                            }
                        }
                        C329940Cpp c329940Cpp = c329880Cpj2.LIZJ;
                        if (c329940Cpp != null && (interfaceC329490Cp6 = c329940Cpp.LIZIZ) != null) {
                            interfaceC329490Cp6.LIZ(c329940Cpp, true, false);
                        }
                        Runnable runnable = c329880Cpj2.LIZ.LJIIIIZZ;
                        if (runnable != null) {
                            runnable.run();
                        }
                        c329880Cpj2.LJIIIIZZ.LIZIZ();
                        c329880Cpj2.LJ = SystemClock.elapsedRealtime();
                        final C329870Cpi c329870Cpi = c329880Cpj2.LJIIIIZZ;
                        C329910Cpm c329910Cpm = c329870Cpi.b;
                        C329910Cpm c329910Cpm2 = null;
                        if (c329910Cpm == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoWrapper");
                            c329910Cpm = null;
                        }
                        ECDraweeView ivCover = c329910Cpm.getIvCover();
                        if (ivCover != null && ivCover.getTag() != null) {
                            return;
                        }
                        C329910Cpm c329910Cpm3 = c329870Cpi.b;
                        if (c329910Cpm3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoWrapper");
                            c329910Cpm3 = null;
                        }
                        ECDraweeView ivCover2 = c329910Cpm3.getIvCover();
                        if (ivCover2 != null) {
                            ivCover2.setTag(c329870Cpi);
                        }
                        C329910Cpm c329910Cpm4 = c329870Cpi.b;
                        if (c329910Cpm4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoWrapper");
                        } else {
                            c329910Cpm2 = c329910Cpm4;
                        }
                        ECDraweeView ivCover3 = c329910Cpm2.getIvCover();
                        if (ivCover3 == null || (viewPropertyAnimatorAnimate = ivCover3.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null) {
                            return;
                        }
                        viewPropertyAnimatorAlpha.setDuration(300L);
                        viewPropertyAnimatorAlpha.setListener(new AnimatorListenerAdapter() { // from class: X.0Cpq
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C329910Cpm c329910Cpm5 = c329870Cpi.b;
                                if (c329910Cpm5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoWrapper");
                                    c329910Cpm5 = null;
                                }
                                ECDraweeView ivCover4 = c329910Cpm5.getIvCover();
                                if (ivCover4 != null) {
                                    ivCover4.setVisibility(8);
                                }
                            }
                        });
                        viewPropertyAnimatorAlpha.start();
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onPlayFailed(String str, String str2) {
                        PlayListener.DefaultImpls.onPlayFailed(this, str, str2);
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onRetryOnError(String str, String str2) {
                        PlayListener.DefaultImpls.onRetryOnError(this, str, str2);
                    }

                    @Override // com.bytedance.android.ec.host.api.player.PlayListener
                    public final void onPausePlay(String str, boolean z2) {
                        C329880Cpj c329880Cpj3 = c329880Cpj2;
                        if (c329880Cpj3.LJFF) {
                            c329880Cpj3.LJFF = false;
                        } else {
                            c329880Cpj3.LJIIIIZZ.LIZIZ();
                        }
                        Lazy lazy = UIUtils.LIZ;
                        Handler handlerLIZIZ = UIUtils.LIZIZ();
                        final C329880Cpj c329880Cpj4 = c329880Cpj2;
                        handlerLIZIZ.post(new Runnable() { // from class: X.0Cps
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c329880Cpj4.LJIIIZ.LIZ("pause", false);
                            }
                        });
                    }
                });
            }
        }
        return this.LIZ;
    }

    public C329890Cpk(C329880Cpj c329880Cpj) {
        this.LIZLLL = c329880Cpj;
    }

    @Override // X.InterfaceC329980Cpt
    public final void LIZ(boolean z) {
        String str;
        this.LIZIZ = !this.LIZIZ;
        IPlayAbility iPlayAbilityLIZLLL = LIZLLL();
        if (iPlayAbilityLIZLLL != null) {
            iPlayAbilityLIZLLL.toggleAudio(this.LIZIZ);
        }
        C329940Cpp c329940Cpp = this.LIZLLL.LIZJ;
        if (c329940Cpp != null) {
            c329940Cpp.LJIIJ(this.LIZIZ, z);
        }
        this.LIZLLL.LJIIIIZZ.LIZ();
        C329920Cpn c329920Cpn = this.LIZLLL.LJIIIZ;
        boolean z2 = this.LIZIZ;
        c329920Cpn.getClass();
        if (!z2) {
            str = "open";
        } else {
            str = "close";
        }
        c329920Cpn.LIZIZ("pd_sound_icon_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", str)));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    @Override // X.InterfaceC329980Cpt
    public final void LIZIZ(boolean z, boolean z2, boolean z3, boolean z4) {
        InterfaceC330010Cpw interfaceC330010Cpw;
        C329880Cpj c329880Cpj = this.LIZLLL;
        if (c329880Cpj.LIZ.LIZLLL.LJI != null && !z2) {
            Boolean bool = null;
            if (z || z3 || z4) {
                c329880Cpj.pause();
                bool = Boolean.FALSE;
            }
            AbstractC329930Cpo abstractC329930Cpo = this.LIZLLL.LIZ.LIZLLL.LJI;
            if (abstractC329930Cpo != null) {
                abstractC329930Cpo.LJFF(this.LIZJ, bool);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZLLL.LIZ.LIZJ);
            IVideoBusinessInfoListener iVideoBusinessInfoListener = this.LIZ;
            if ((iVideoBusinessInfoListener instanceof InterfaceC330010Cpw) && (interfaceC330010Cpw = (InterfaceC330010Cpw) iVideoBusinessInfoListener) != null) {
                interfaceC330010Cpw.LIZJ();
            }
        } else {
            ?? r0 = this.LIZ;
            if (r0 != 0) {
                r0.detachParent();
            }
            ?? r02 = this.LIZ;
            if (r02 != 0) {
                r02.release();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZLLL.LIZ.LIZJ);
        }
        InterfaceC329750CpW interfaceC329750CpW = this.LIZLLL.LIZ.LJFF;
        if (interfaceC329750CpW != null) {
            interfaceC329750CpW.onClose(z);
        }
        C329880Cpj c329880Cpj2 = this.LIZLLL;
        C329940Cpp c329940Cpp = c329880Cpj2.LIZJ;
        if (c329940Cpp != null) {
            c329880Cpj2.LIZ.LIZLLL.LIZ.LJI(c329940Cpp);
        }
        this.LIZLLL.LJIIIZ.LIZ("quit", z3);
    }
}
