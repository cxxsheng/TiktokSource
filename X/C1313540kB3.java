package X;

import android.animation.Animator;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kB3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313540kB3 extends Fragment implements SceneInterface {
    public static final /* synthetic */ int l = 0;
    public IPlayerManager c;
    public VideoViewLocation d;
    public final C20279914Gs e = new C20279914Gs();
    public InterfaceC1313520kB1 f;
    public KeepSurfaceTextureView g;
    public View h;
    public View j;
    public View k;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ui/fragment/DetailVideoEnterTransitionFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DetailVideoEnterTransitionFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        super.onDestroy();
        View view = this.h;
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.g;
        if (keepSurfaceTextureView != null && (viewPropertyAnimatorAnimate = keepSurfaceTextureView.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        InterfaceC1313520kB1 interfaceC1313520kB1;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("ARGS_KEY_VIDEO_LOCATION");
        } else {
            serializable = null;
        }
        VideoViewLocation videoViewLocation = (VideoViewLocation) serializable;
        this.d = videoViewLocation;
        if (videoViewLocation == null && (interfaceC1313520kB1 = this.f) != null) {
            interfaceC1313520kB1.onFinished();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Object obj;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b5c, viewGroup, false);
        final VideoViewLocation videoViewLocation = this.d;
        if (videoViewLocation != null) {
            KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_view);
            this.g = keepSurfaceTextureView;
            if (keepSurfaceTextureView != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fx__res_0x7f0a2a81);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kk_res_0x7f0ac653);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                final ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._00y_res_0x7f0aafb6);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bottom_space);
                this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                int i = videoViewLocation.bottomSpaceHeight;
                if (i > 0) {
                    UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, -3, i);
                }
                int i2 = videoViewLocation.topSpaceHeight;
                if (i2 > 0) {
                    UIUtils.updateLayout(this.j, -3, i2);
                }
                Bundle arguments = getArguments();
                if (arguments != null) {
                    obj = arguments.get("ARGS_KEY_AID");
                } else {
                    obj = null;
                }
                String str = (String) obj;
                IPlayerManager iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ();
                C0Y1L.LIZIZ().LIZJ = -1L;
                if (str != null) {
                    C0Y1L.LIZIZ().LIZIZ = str;
                }
                if (iPlayerManagerLIZ == null) {
                    int i3 = C0YVD.LIZJ;
                    C0LOC.LIZ.LIZ();
                }
                this.c = iPlayerManagerLIZ;
                VideoViewLocation videoViewLocation2 = this.d;
                if (videoViewLocation2 != null && !videoViewLocation2.optSurfaceSize && (aweme = VideoViewLocation.aweme) != null) {
                    this.e.LJIILIIL(getContext(), aweme, this.g, null, aweme.getOcrLocation(), viewGroup2.getHeight(), viewGroup2.getWidth(), "detail");
                    VideoViewLocation.aweme = null;
                }
                KeepSurfaceTextureView keepSurfaceTextureView2 = this.g;
                if (keepSurfaceTextureView2 != null) {
                    keepSurfaceTextureView2.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0kB5
                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                            Intrinsics.checkNotNullParameter(surface, "surface");
                            return false;
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i4, int i5) {
                            Intrinsics.checkNotNullParameter(surface, "surface");
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                            Intrinsics.checkNotNullParameter(surface, "surface");
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i4, int i5) {
                            Surface surface2;
                            Intrinsics.checkNotNullParameter(surface, "surface");
                            C1313540kB3 c1313540kB3 = this.a;
                            IPlayerManager iPlayerManager = c1313540kB3.c;
                            if (iPlayerManager != null) {
                                KeepSurfaceTextureView keepSurfaceTextureView3 = c1313540kB3.g;
                                if (keepSurfaceTextureView3 != null) {
                                    surface2 = keepSurfaceTextureView3.getSurface();
                                } else {
                                    surface2 = null;
                                }
                                iPlayerManager.setSurface(surface2);
                            }
                            IPlayerManager iPlayerManager2 = this.a.c;
                            if (iPlayerManager2 != null) {
                                iPlayerManager2.resumePlay();
                            }
                        }
                    });
                }
                final ViewTreeObserver viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
                if (videoViewLocation.optSurfaceSize && viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0kB4
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            if (!C1044620dBJ.LJJJJJ(this.a)) {
                                return;
                            }
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ui.fra.DetailVideoEnterTransitionFragment$addLayoutListener$1", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            Aweme aweme2 = VideoViewLocation.aweme;
                            if (aweme2 != null) {
                                C1313540kB3 c1313540kB3 = this.a;
                                View view = viewGroup2;
                                c1313540kB3.e.LJIILIIL(c1313540kB3.getContext(), aweme2, c1313540kB3.g, null, aweme2.getOcrLocation(), view.getHeight(), view.getWidth(), "detail");
                                VideoViewLocation.aweme = null;
                            }
                        }
                    });
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                ViewTreeObserver viewTreeObserver2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver2, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0kB2
                        /* JADX WARN: Type inference failed for: r0v11, types: [X.0kB0] */
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver(), this);
                            ViewGroup viewGroup3 = viewGroup2;
                            C1313540kB3 c1313540kB3 = this;
                            C14HE.LIZ(viewGroup3, c1313540kB3.j, c1313540kB3.k, c1313540kB3.getActivity(), null);
                            try {
                                FragmentActivity activity = this.getActivity();
                                Intrinsics.checkNotNull(activity);
                                VideoViewLocation videoViewLocation3 = videoViewLocation;
                                View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                final C1313540kB3 c1313540kB32 = this;
                                C912980Zkz.LIZIZ(activity, videoViewLocation3, view, c1313540kB32.h, new Animator.AnimatorListener() { // from class: X.0kB0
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
                                        InterfaceC1313520kB1 interfaceC1313520kB1 = c1313540kB32.f;
                                        if (interfaceC1313520kB1 != null) {
                                            interfaceC1313520kB1.onFinished();
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        InterfaceC1313520kB1 interfaceC1313520kB1 = c1313540kB32.f;
                                        if (interfaceC1313520kB1 != null) {
                                            interfaceC1313520kB1.onFinished();
                                        }
                                    }
                                });
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ui.fra.DetailVideoEnterTransitionFragment$addPreDrawListener$1$1", "com_ss_android_ugc_aweme_detail_ui_fragment_DetailVideoEnterTransitionFragment$addPreDrawListener$1$1__onPreDraw$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                InterfaceC1313520kB1 interfaceC1313520kB1 = this.f;
                                if (interfaceC1313520kB1 != null) {
                                    interfaceC1313520kB1.onFinished();
                                }
                                EnsureManager.ensureNotReachHere(th, "detail_share_anim_crash");
                            }
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
