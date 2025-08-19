package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelSkyLightFirstShowAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelSkylightAnimationAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightAnimTimeAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotMemoryLeakFixAb;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelLaunchState;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightState;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightStateController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.1B1Z, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B1Z {
    public static final /* synthetic */ int LJIIJ = 0;
    public final WeakReference<C1009330cGO> LIZ;
    public final ViewGroup LIZIZ;
    public View LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public SkyLightState LJFF = SkyLightState.Init;
    public boolean LJI;
    public final C2202271B1a LJII;
    public AnimatorSet LJIIIIZZ;
    public final ViewTreeObserver.OnGlobalLayoutListener LJIIIZ;

    public final int LIZJ() {
        C1009330cGO c1009330cGO;
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
            View mTopSpace = c1009330cGO.mTopSpace;
            Intrinsics.checkNotNullExpressionValue(mTopSpace, "mTopSpace");
            int height = mTopSpace.getHeight();
            if (height > 0) {
                return height;
            }
        }
        return C14HE.LJIIJJI();
    }

    public final void LIZ(int i) {
        int i2 = C2178891A9c.LIZ[this.LJFF.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            } else {
                LIZIZ(i, ((Boolean) HotSpotChannelSkylightAnimationAB.LIZ.getValue()).booleanValue());
                return;
            }
        }
        if (((Number) HotSpotChannelSkyLightFirstShowAB.LIZ.getValue()).intValue() == 1) {
            if (!C1B1Y.LIZ()) {
                ISkyLightController iSkyLightControllerLJ = SkyLightStateController.LJ();
                if (iSkyLightControllerLJ != null) {
                    iSkyLightControllerLJ.LIZLLL(((Boolean) HotSpotChannelSkylightAnimationAB.LIZ.getValue()).booleanValue(), false);
                    return;
                }
                return;
            }
            C2202291B1c.LIZJ(HotSpotChannelLaunchState.SKY_LIGHT_RENDER_FINISH);
            C2202291B1c.LIZJ(HotSpotChannelLaunchState.SKY_LIGHT_SHOW);
            C2202291B1c.LIZLLL();
        }
    }

    public C1B1Z(WeakReference<C1009330cGO> weakReference) {
        final ViewGroup viewGroup;
        C1009330cGO c1009330cGO;
        C1009330cGO c1009330cGO2;
        this.LIZ = weakReference;
        this.LJII = new C2202271B1a(this.LIZ);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1B1h
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewGroup viewGroup2 = this.a.LIZIZ;
                if (viewGroup2 != null) {
                    int height = viewGroup2.getHeight();
                    C1B1Z c1b1z = this.a;
                    int i = c1b1z.LIZLLL;
                    if (height > 0 && i != height) {
                        c1b1z.LIZLLL = height;
                        if (c1b1z.LJ) {
                            c1b1z.LIZ(i);
                        }
                    }
                }
            }
        };
        this.LJIIIZ = onGlobalLayoutListener;
        if (weakReference != null && (c1009330cGO2 = weakReference.get()) != null) {
            viewGroup = c1009330cGO2.u2;
        } else {
            viewGroup = null;
        }
        this.LIZIZ = viewGroup;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
                SkyViewProvider skyViewProviderLJIJ = c1009330cGO.b2.LJIJ();
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1009330cGO.getFeedContext();
                View viewEc = skyViewProviderLJIJ.ec(context, c1009330cGO);
                if (viewEc != null) {
                    viewGroup.addView(viewEc);
                }
                C2202441B1r.LIZ = System.currentTimeMillis();
            }
            ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.LJIIIZ);
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin += UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        }
        if (HotspotMemoryLeakFixAb.LIZ() && viewGroup != null) {
            if (!ViewCompat.isAttachedToWindow(viewGroup)) {
                ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, onGlobalLayoutListener);
                    return;
                }
                return;
            }
            viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1B1g
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    viewGroup.removeOnAttachStateChangeListener(this);
                    ViewTreeObserver viewTreeObserver3 = view.getViewTreeObserver();
                    if (viewTreeObserver3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver3, this.LJIIIZ);
                    }
                }
            });
        }
    }

    public final void LIZIZ(float f, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterShowState needAnimation = ");
        sb.append(z);
        sb.append(",  skyLightHeight = ");
        sb.append(this.LIZLLL);
        sb.append(", isSkyLightRenderFinish = ");
        sb.append(this.LJ);
        ALog.d("SkyLightStateManager", StringBuilderCache.release(sb));
        this.LJFF = SkyLightState.Show;
        if (this.LIZLLL > 0 && this.LJ) {
            int iLIZJ = LIZJ();
            C2202291B1c.LIZJ(HotSpotChannelLaunchState.SKY_LIGHT_SHOW);
            C2202291B1c.LIZLLL();
            LIZLLL(f, (this.LIZLLL + (UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight())) - iLIZJ, z, true);
            if (!this.LJI) {
                this.LJI = true;
                this.LJII.LIZLLL(this.LIZLLL, z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(float f, final float f2, boolean z, final boolean z2) {
        ObjectAnimator objectAnimatorOfFloat;
        C1009330cGO c1009330cGO;
        Fragment fragment;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toggleSkyLightTopContainer show = ");
        sb.append(z2);
        sb.append(", start = ");
        sb.append(f);
        sb.append(", end = ");
        sb.append(f2);
        sb.append(", needAnim = ");
        sb.append(z);
        ALog.i("SkyLightStateManager", StringBuilderCache.release(sb));
        AnimatorSet animatorSet = this.LJIIIIZZ;
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
        }
        T tDc1 = 0;
        this.LJIIIIZZ = null;
        if (z2) {
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view = this.LIZJ;
            if (view != null) {
                view.setVisibility(0);
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null && (fragment = c1009330cGO.getFragment()) != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1666170tLo interfaceC1666170tLo = (InterfaceC1666170tLo) C788130Up6.LJFF(InterfaceC1666170tLo.class, fragment);
            if (interfaceC1666170tLo != null) {
                tDc1 = interfaceC1666170tLo.Dc1();
            }
            objectRef.element = tDc1;
        }
        if (z) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(objectRef.element, "translationY", f, f2);
            if (z2) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZJ, "alpha", 0.0f, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZJ, "alpha", 1.0f, 0.0f);
            }
            if (this.LJIIIIZZ == null) {
                this.LJIIIIZZ = new AnimatorSet();
            }
            AnimatorSet animatorSet2 = this.LJIIIIZZ;
            if (animatorSet2 != null) {
                animatorSet2.setDuration(HotSpotSkyLightAnimTimeAB.LIZ());
            }
            AnimatorSet animatorSet3 = this.LJIIIIZZ;
            if (animatorSet3 != null) {
                animatorSet3.setInterpolator(new DecelerateInterpolator());
            }
            AnimatorSet animatorSet4 = this.LJIIIIZZ;
            if (animatorSet4 != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0m0Z
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup viewGroup2 = objectRef.element;
                        if (viewGroup2 != null) {
                            viewGroup2.setTranslationY(f2);
                        }
                        if (!z2) {
                            ViewGroup viewGroup3 = this.LIZIZ;
                            if (viewGroup3 != null) {
                                viewGroup3.setVisibility(4);
                            }
                            View view2 = this.LIZJ;
                            if (view2 != null) {
                                view2.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        View view3 = this.LIZJ;
                        if (view3 == null) {
                            return;
                        }
                        view3.setAlpha(1.0f);
                    }
                });
            }
            AnimatorSet animatorSet5 = this.LJIIIIZZ;
            if (animatorSet5 != null) {
                animatorSet5.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            }
            AnimatorSet animatorSet6 = this.LJIIIIZZ;
            if (animatorSet6 != null) {
                animatorSet6.start();
                return;
            }
            return;
        }
        if (!z2) {
            ViewGroup viewGroup2 = this.LIZIZ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
            View view2 = this.LIZJ;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        } else {
            View view3 = this.LIZJ;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
        }
        View view4 = (View) objectRef.element;
        if (view4 == null) {
            return;
        }
        view4.setTranslationY(f2);
    }
}
