package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZRN, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZRN {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r5v2, types: [X.0ZRT] */
    public static void LIZ(long j, final Activity context) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(context, "context");
        final ViewGroup viewGroup = (ViewGroup) context.findViewById(R.id.hkp);
        TextureRenderView textureRenderView = (TextureRenderView) context.findViewById(R.id.z_r);
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(j, false);
        if (iLivePlayerClientCurPlayer != null && iLivePlayerClientCurPlayer.getHasFirstFrame()) {
            IRenderView renderView = iLivePlayerClientCurPlayer.getRenderView();
            if (textureRenderView != null) {
                textureRenderView.setScaleType(2);
                textureRenderView.getSelfView();
                ViewGroup.LayoutParams layoutParams = textureRenderView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
                textureRenderView.setVideoSize(iLivePlayerClientCurPlayer.getVideoSize().getFirst().intValue(), iLivePlayerClientCurPlayer.getVideoSize().getSecond().intValue());
                if (renderView != null) {
                    SurfaceTexture surfaceTexture = renderView.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        textureRenderView.setSurfaceTexture(surfaceTexture);
                    }
                } else {
                    return;
                }
            } else if (renderView == null) {
                return;
            }
            View selfView = renderView.getSelfView();
            if (selfView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(selfView, new int[2]);
                int screenWidth = ScreenUtils.getScreenWidth(context);
                int screenHeight = ScreenUtils.getScreenHeight(context);
                int[] iArr = {0, 0};
                if (!C1503405np.LIZJ()) {
                    int iLIZ = C1503405np.LIZ(context);
                    iArr[1] = iLIZ;
                    screenHeight -= iLIZ;
                }
                float navigationBarHeight = screenHeight - ScreenUtils.getNavigationBarHeight(context);
                float height = (selfView.getHeight() * 1.0f) / navigationBarHeight;
                float width = (r12[0] + (selfView.getWidth() / 2.0f)) - (iArr[0] + (screenWidth / 2.0f));
                float height2 = (r12[1] + (selfView.getHeight() / 2.0f)) - (iArr[1] + (navigationBarHeight / 2.0f));
                if (textureRenderView != null) {
                    final C902180ZKr c902180ZKrLIZ = C0ZL3.LIZ(context);
                    final ?? r5 = new AnimatorListenerAdapter() { // from class: X.0ZRT
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            ViewGroup viewGroup2 = viewGroup;
                            if (viewGroup2 != null) {
                                viewGroup2.setTranslationX(ScreenUtils.getScreenWidth() * 2.0f);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            ViewGroup viewGroup2 = viewGroup;
                            if (viewGroup2 != null) {
                                viewGroup2.setTranslationX(0.0f);
                            }
                            C0ZRO c0zro = C0ZRQ.LIZ;
                            if (c0zro.LIZIZ() && c0zro.LIZLLL()) {
                                return;
                            }
                            Context context2 = context;
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                            Activity context3 = (Activity) context2;
                            Intrinsics.checkNotNullParameter(context3, "context");
                            TextureRenderView textureRenderView2 = (TextureRenderView) context3.findViewById(R.id.z_r);
                            if (textureRenderView2 == null) {
                                return;
                            }
                            textureRenderView2.setVisibility(8);
                        }
                    };
                    c902180ZKrLIZ.getClass();
                    textureRenderView.setScaleX(height);
                    textureRenderView.setScaleY(height);
                    textureRenderView.setTranslationX(width);
                    textureRenderView.setTranslationY(height2);
                    c902180ZKrLIZ.LIZIZ = -1L;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = textureRenderView.animate();
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f);
                    Long lLIZ = C0ZRQ.LIZ.LIZ();
                    if (lLIZ != null) {
                        jLongValue = lLIZ.longValue();
                    } else {
                        jLongValue = 450;
                    }
                    viewPropertyAnimatorTranslationY.setDuration(jLongValue).setListener(new AnimatorListenerAdapter() { // from class: X.0ZRU
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Animator.AnimatorListener animatorListener = r5;
                            if (animatorListener != null) {
                                animatorListener.onAnimationCancel(animation);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Animator.AnimatorListener animatorListener = r5;
                            if (animatorListener != null) {
                                animatorListener.onAnimationEnd(animation);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Animator.AnimatorListener animatorListener = r5;
                            if (animatorListener != null) {
                                animatorListener.onAnimationRepeat(animation);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c902180ZKrLIZ.LIZIZ = SystemClock.uptimeMillis();
                            Animator.AnimatorListener animatorListener = r5;
                            if (animatorListener != null) {
                                animatorListener.onAnimationStart(animation);
                            }
                        }
                    }).withLayer().start();
                    c902180ZKrLIZ.LIZ = viewPropertyAnimatorAnimate;
                }
            }
        }
    }

    public static boolean LIZIZ(long j, String str, String str2, Bundle bundle) {
        ILivePlayerClient iLivePlayerClientCurPlayer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        String entrance = StringBuilderCache.release(sb);
        C0ZRO c0zro = C0ZRQ.LIZ;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        C0ZRO c0zro2 = C0ZRQ.LIZ;
        boolean z = false;
        if (c0zro2.LIZIZ() && ((c0zro2.LIZJ().contains(entrance) || Intrinsics.areEqual(entrance, "h5_xtab_homepage")) && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(j, false)) != null && iLivePlayerClientCurPlayer.getHasFirstFrame() && !iLivePlayerClientCurPlayer.isVideoHorizontal())) {
            z = true;
            if (bundle != null) {
                bundle.putBoolean("enter_preview_smooth", true);
                bundle.putBoolean("smooth_enter_double_render_request", true);
            }
        }
        return z;
    }
}
