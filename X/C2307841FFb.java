package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS232S0100000_50;
import Y.AUListenerS235S0200000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.experiment.HpBugFixSwitchAvatarGetBitmapFromView;
import com.ss.android.ugc.aweme.homepage.experiment.HpBugFixSwitchAvatarInBackground;
import com.ss.android.ugc.aweme.homepage.experiment.HpDotAvatarSwitchEffectExp;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.BottomTabDelegate;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1FFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307841FFb {
    public final BottomTabDelegate LIZ;
    public final float LIZIZ;
    public UrlModel LIZJ;
    public C1761040vop LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public C2307861FFd LJIIIIZZ;
    public C2307861FFd LJIIIZ;
    public C2307861FFd LJIIJ;
    public C1FFX LJIIJJI;

    public final void LJI() {
        C2307861FFd c2307861FFd = this.LJIIIIZZ;
        if (c2307861FFd != null) {
            c2307861FFd.LIZ();
        }
        C2307861FFd c2307861FFd2 = this.LJIIIZ;
        if (c2307861FFd2 != null) {
            c2307861FFd2.LIZ();
        }
        this.LJIIJ = null;
    }

    public final void LIZIZ() {
        View view = this.LIZ.f10388m;
        if (view != null) {
            view.setVisibility(8);
        }
        this.LJFF = false;
        this.LJI = false;
        this.LJ = false;
        View viewLJJIL = this.LIZ.LJJIL();
        if (viewLJJIL != null) {
            viewLJJIL.setVisibility(0);
        }
        this.LIZ.LJJJJIZL(true, C2307911FFi.LIZ);
        LJI();
    }

    public final void LIZLLL(final boolean z) {
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideAvatar() called with: withAnim = ");
        sb.append(z);
        c2207811BMi.LIZLLL("BottomTabAvatarManager", StringBuilderCache.release(sb));
        if (this.LJII) {
            return;
        }
        if (!this.LJFF && !this.LJI) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real hideAvatar() called with: withAnim = ");
            sb2.append(z);
            sb2.append(", pendingShowAvatarRunnable = ");
            sb2.append(this.LJIIJJI);
            c2207811BMi.LIZLLL("BottomTabAvatarManager", StringBuilderCache.release(sb2));
            if (HpBugFixSwitchAvatarInBackground.LIZ()) {
                this.LJIIJJI = null;
            }
            this.LIZJ = null;
            this.LIZLLL = null;
            LJI();
            if (!z) {
                this.LJ = false;
                this.LJFF = false;
                this.LJI = false;
                BottomTabDelegate bottomTabDelegate = this.LIZ;
                View viewLJJIL = bottomTabDelegate.LJJIL();
                if (viewLJJIL != null) {
                    viewLJJIL.setVisibility(0);
                }
                bottomTabDelegate.LJJJJIZL(true, C2307911FFi.LIZ);
                View view = bottomTabDelegate.f10388m;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = bottomTabDelegate.s;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
                DuxBadgeView duxBadgeView = bottomTabDelegate.v;
                if (duxBadgeView != null) {
                    duxBadgeView.setAlpha(1.0f);
                    return;
                }
                return;
            }
            if (!this.LJ) {
                return;
            }
            this.LJI = true;
            final View view3 = this.LIZ.f10388m;
            Intrinsics.checkNotNull(view3);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "alpha", view3.getAlpha(), 0.0f);
            objectAnimatorOfFloat.setDuration(250);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FFT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view4 = view3;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    this.LJ = false;
                }
            });
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            long j = CameraPositionSearchWaitTime.DEFAULT;
            valueAnimatorOfFloat.setDuration(j);
            valueAnimatorOfFloat.setStartDelay(j);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 11));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FFa
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ float b = 1.0f;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View viewLJJIL2 = this.a.LIZ.LJJIL();
                    if (viewLJJIL2 != null) {
                        viewLJJIL2.setVisibility(0);
                    }
                    this.a.LIZ.LJJJJIZL(true, C2307911FFi.LIZ);
                    View view4 = this.a.LIZ.s;
                    if (view4 != null) {
                        view4.setVisibility(0);
                        view4.setAlpha(0.0f);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View viewLJJIL2 = this.a.LIZ.LJJIL();
                    if (viewLJJIL2 != null) {
                        viewLJJIL2.setVisibility(0);
                    }
                    View viewLJJIL3 = this.a.LIZ.LJJIL();
                    if (viewLJJIL3 != null) {
                        viewLJJIL3.setAlpha(this.b);
                    }
                    BottomTabDelegate bottomTabDelegate2 = this.a.LIZ;
                    C2307911FFi c2307911FFi = C2307911FFi.LIZ;
                    bottomTabDelegate2.LJJJJIZL(true, c2307911FFi);
                    this.a.LIZ.LIZIZ(this.b, c2307911FFi);
                    View view4 = this.a.LIZ.s;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                    this.a.LJI = false;
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(valueAnimatorOfFloat);
            animatorSet.start();
            return;
        }
        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.1FFe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL(z);
            }
        });
    }

    public C2307841FFb(BottomTabDelegate bottomTabDelegate, float f) {
        Intrinsics.checkNotNullParameter(bottomTabDelegate, "bottomTabDelegate");
        this.LIZ = bottomTabDelegate;
        this.LIZIZ = f;
    }

    public final boolean LIZ(UrlModel urlModel, C1761040vop c1761040vop) {
        if (this.LIZ.b.isSelected()) {
            LIZIZ();
        } else {
            InterfaceC2307941FFl operator = this.LIZ.b.getOperator();
            if (operator != null && operator.LJJIIZI()) {
                LIZIZ();
            } else {
                this.LIZJ = urlModel;
                this.LIZLLL = c1761040vop;
                return true;
            }
        }
        LJI();
        return false;
    }

    public static List LIZJ(DuxImageView duxImageView, C2301651EwK c2301651EwK) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView, (Property<DuxImageView, Float>) View.ALPHA, c2301651EwK.LIZIZ.getFirst().floatValue(), c2301651EwK.LIZIZ.getSecond().floatValue());
        objectAnimatorOfFloat.setDuration(c2301651EwK.LIZ).setStartDelay(c2301651EwK.LJFF);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxImageView, (Property<DuxImageView, Float>) View.SCALE_X, c2301651EwK.LIZJ.getFirst().floatValue(), c2301651EwK.LIZJ.getSecond().floatValue());
        objectAnimatorOfFloat2.setDuration(c2301651EwK.LIZ).setStartDelay(c2301651EwK.LJFF);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(duxImageView, (Property<DuxImageView, Float>) View.SCALE_Y, c2301651EwK.LIZLLL.getFirst().floatValue(), c2301651EwK.LIZLLL.getSecond().floatValue());
        objectAnimatorOfFloat3.setDuration(c2301651EwK.LIZ).setStartDelay(c2301651EwK.LJFF);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(duxImageView, (Property<DuxImageView, Float>) View.TRANSLATION_X, c2301651EwK.LJ.getFirst().floatValue(), c2301651EwK.LJ.getSecond().floatValue());
        objectAnimatorOfFloat4.setDuration(c2301651EwK.LIZ).setStartDelay(c2301651EwK.LJFF);
        return CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
    }

    public final void LJ(UrlModel urlModel, RemoteImageView remoteImageView, C1761040vop c1761040vop, boolean z, boolean z2, DummyImageDisplayListener dummyImageDisplayListener) {
        DuxBadgeView duxBadgeView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iLJFF;
        RelativeLayout.LayoutParams layoutParams;
        float paddingTop;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
        if (c1761040vop != null) {
            float f = c1761040vop.LIZ;
            if (f >= 0.0f) {
                remoteImageView.setAlpha(f);
            }
            CircleOptions circleOptions = c1761040vop.LIZIZ;
            if (circleOptions != null) {
                lightenImageRequestBuilderLoad.circle(circleOptions);
            }
        }
        if (z && this.LIZ.getBadgeStyle() == 1 && (duxBadgeView = this.LIZ.u) != null) {
            float dotSizePx = duxBadgeView.getDotSizePx();
            int paddingTop2 = (remoteImageView.getLayoutParams().height - remoteImageView.getPaddingTop()) - remoteImageView.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams2 = duxBadgeView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                int i = marginLayoutParams.leftMargin;
                ViewGroup.LayoutParams layoutParams3 = duxBadgeView.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    int i2 = marginLayoutParams2.topMargin;
                    Integer numValueOf = Integer.valueOf(this.LIZ.getView().getHeight());
                    if (numValueOf.intValue() > 0) {
                        iLJFF = numValueOf.intValue();
                    } else {
                        int i3 = C14HE.LJIIL;
                        C14HE c14he = C920003bv.LIZ;
                        Context context = remoteImageView.getContext();
                        c14he.getClass();
                        iLJFF = C14HE.LJFF(context);
                    }
                    if (iLJFF > 0) {
                        ViewGroup.LayoutParams layoutParams4 = remoteImageView.getLayoutParams();
                        if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                            int[] rules = layoutParams.getRules();
                            if (rules != null && rules[13] == -1) {
                                paddingTop = (iLJFF - paddingTop2) / 2;
                            } else {
                                paddingTop = layoutParams.topMargin + remoteImageView.getPaddingTop();
                            }
                            float paddingRight = i + paddingTop2 + remoteImageView.getPaddingRight();
                            float f2 = paddingTop2;
                            lightenImageRequestBuilderLoad.transform(new C0L2X(paddingRight / f2, (i2 - paddingTop) / f2, dotSizePx / f2, TypedValue.applyDimension(1, this.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) / f2));
                        }
                    }
                }
            }
        }
        if (!z2) {
            lightenImageRequestBuilderLoad.LJIILLIIL = 0;
        }
        if (dummyImageDisplayListener != null) {
            lightenImageRequestBuilderLoad.intoImageView(remoteImageView);
            lightenImageRequestBuilderLoad.display(dummyImageDisplayListener);
        } else {
            lightenImageRequestBuilderLoad.intoImageView(remoteImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [X.1FFX, java.lang.Runnable] */
    public final void LJFF(final UrlModel urlModel, final C1761040vop c1761040vop, final InterfaceC2308021FFt interfaceC2308021FFt, final boolean z, final boolean z2, final Function0<Unit> callBack) {
        Lifecycle.State currentState;
        boolean z3;
        C2307861FFd c2307861FFd;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.LJII) {
            return;
        }
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null && (lifecycle = mainActivityLifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState == Lifecycle.State.RESUMED) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!HpBugFixSwitchAvatarInBackground.LIZ() ? this.LJI || this.LJFF : this.LJI || this.LJFF || !z3) {
            if (HpBugFixSwitchAvatarInBackground.LIZ()) {
                ?? r6 = new Runnable() { // from class: X.1FFX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!Intrinsics.areEqual(this.a.LJIIJJI, this)) {
                            return;
                        }
                        this.a.LJFF(urlModel, c1761040vop, interfaceC2308021FFt, z, z2, callBack);
                    }
                };
                this.LJIIJJI = r6;
                ThreadUtils.LIZJ(100L, r6);
                return;
            }
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.1FFW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF(urlModel, c1761040vop, interfaceC2308021FFt, z, z2, callBack);
                }
            });
            return;
        }
        this.LJIIJJI = null;
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAvatar() called with: user = ");
        sb.append(urlModel);
        sb.append(", config = ");
        sb.append(c1761040vop);
        sb.append(", listener = ");
        sb.append(interfaceC2308021FFt);
        sb.append(", withAnim = ");
        sb.append(z);
        sb.append(", displayHollow = ");
        sb.append(z2);
        sb.append(", callBack = ");
        sb.append(callBack);
        sb.append(", isAvatarShowing() = ");
        sb.append(this.LJ);
        sb.append(", badgeStyle: ");
        sb.append(this.LIZ.getBadgeStyle());
        c2207811BMi.LIZLLL("BottomTabAvatarManager", StringBuilderCache.release(sb));
        if (urlModel == null) {
            return;
        }
        int iIntValue = ((Number) HpDotAvatarSwitchEffectExp.LIZ.getValue()).intValue();
        if (!z || !this.LJ) {
            iIntValue = 0;
        }
        this.LJFF = true;
        if (iIntValue == 0) {
            View view = this.LIZ.f10388m;
            if (view != null) {
                if (view.getVisibility() != 0) {
                    view.setAlpha(0.0f);
                }
                view.setVisibility(0);
            }
            RemoteImageView remoteImageView = this.LIZ.l;
            Intrinsics.checkNotNull(remoteImageView);
            Intrinsics.checkNotNull(urlModel);
            LJ(urlModel, remoteImageView, c1761040vop, z2, true, new DummyImageDisplayListener() { // from class: X.1FFY
                public boolean LIZIZ = true;

                @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                    super.onRelease(uri);
                    if (!HpBugFixSwitchAvatarInBackground.LIZ() || !this.LIZIZ) {
                        return;
                    }
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showAvatarByDefault onRelease() uri = ");
                    sb2.append(uri);
                    c2207811BMi2.LIZLLL("BottomTabAvatarManager", StringBuilderCache.release(sb2));
                    this.LIZIZ = false;
                    this.LIZJ.LJFF = false;
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view2, Throwable th) {
                    if (!this.LIZIZ) {
                        return;
                    }
                    this.LIZIZ = false;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showAvatarByDefault onFailed() uri = ");
                    sb2.append(uri);
                    c2207811BMi2.LIZIZ("BottomTabAvatarManager", StringBuilderCache.release(sb2), th);
                    this.LIZJ.LIZIZ();
                    InterfaceC2308021FFt interfaceC2308021FFt2 = interfaceC2308021FFt;
                    if (interfaceC2308021FFt2 != null) {
                        interfaceC2308021FFt2.onFailed(null);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                    if (!this.LIZIZ) {
                        return;
                    }
                    this.LIZIZ = false;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showAvatarByDefault onComplete() called with: uri = ");
                    sb2.append(uri);
                    sb2.append(", view = ");
                    sb2.append(view2);
                    sb2.append(", imageInfo = ");
                    sb2.append(imageInfo);
                    c2207811BMi2.LIZLLL("BottomTabAvatarManager", StringBuilderCache.release(sb2));
                    if (!this.LIZJ.LIZ(urlModel, c1761040vop)) {
                        c2207811BMi2.LIZLLL("BottomTabAvatarManager", "showAvatarByDefault beforeOnLoadAvatarComplete() return");
                        return;
                    }
                    final C2307841FFb c2307841FFb = this.LIZJ;
                    boolean z4 = z;
                    Function0<Unit> function0 = callBack;
                    if (!z4) {
                        c2307841FFb.LJFF = false;
                        c2307841FFb.LJ = true;
                        c2307841FFb.LJI = false;
                        BottomTabDelegate bottomTabDelegate = c2307841FFb.LIZ;
                        View viewLJJIL = bottomTabDelegate.LJJIL();
                        if (viewLJJIL != null) {
                            viewLJJIL.setVisibility(8);
                        }
                        bottomTabDelegate.LJJJJIZL(false, C2307911FFi.LIZ);
                        View view3 = bottomTabDelegate.s;
                        if (view3 != null) {
                            view3.setAlpha(0.0f);
                        }
                        View view4 = bottomTabDelegate.f10388m;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                        View view5 = bottomTabDelegate.f10388m;
                        if (view5 != null) {
                            view5.setAlpha(1.0f);
                        }
                        RemoteImageView remoteImageView2 = bottomTabDelegate.l;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setVisibility(0);
                        }
                        RemoteImageView remoteImageView3 = bottomTabDelegate.l;
                        if (remoteImageView3 != null) {
                            remoteImageView3.setAlpha(1.0f);
                        }
                    } else {
                        BottomTabDelegate bottomTabDelegate2 = c2307841FFb.LIZ;
                        final View view6 = bottomTabDelegate2.f10388m;
                        final RemoteImageView remoteImageView4 = bottomTabDelegate2.l;
                        final DuxBadgeView duxBadgeView = bottomTabDelegate2.v;
                        final DuxImageView duxImageView = bottomTabDelegate2.h;
                        final View view7 = bottomTabDelegate2.s;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.setDuration(250L);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS235S0200000_50(c2307841FFb, view6, 0));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FFZ
                            public DelegateAnimatorListener _d_p;
                            public final /* synthetic */ float b = 1.0f;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View viewLJJIL2 = c2307841FFb.LIZ.LJJIL();
                                if (viewLJJIL2 != null) {
                                    viewLJJIL2.setVisibility(0);
                                }
                                View viewLJJIL3 = c2307841FFb.LIZ.LJJIL();
                                if (viewLJJIL3 != null) {
                                    viewLJJIL3.setAlpha(this.b);
                                }
                                BottomTabDelegate bottomTabDelegate3 = c2307841FFb.LIZ;
                                C2307911FFi c2307911FFi = C2307911FFi.LIZ;
                                bottomTabDelegate3.LJJJJIZL(true, c2307911FFi);
                                c2307841FFb.LIZ.LIZIZ(this.b, c2307911FFi);
                                View view8 = duxImageView;
                                if (view8 != null) {
                                    view8.setAlpha(1.0f);
                                }
                                TextView textView = duxBadgeView;
                                if (textView != null) {
                                    textView.setAlpha(1.0f);
                                }
                                View view9 = view7;
                                if (view9 != null) {
                                    view9.setAlpha(1.0f);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View viewLJJIL2 = c2307841FFb.LIZ.LJJIL();
                                if (viewLJJIL2 != null) {
                                    viewLJJIL2.setVisibility(4);
                                }
                                View viewLJJIL3 = c2307841FFb.LIZ.LJJIL();
                                if (viewLJJIL3 != null) {
                                    viewLJJIL3.setAlpha(this.b);
                                }
                                BottomTabDelegate bottomTabDelegate3 = c2307841FFb.LIZ;
                                C2307911FFi c2307911FFi = C2307911FFi.LIZ;
                                bottomTabDelegate3.LJJJJIZL(false, c2307911FFi);
                                c2307841FFb.LIZ.LIZIZ(this.b, c2307911FFi);
                                TextView textView = duxBadgeView;
                                if (textView != null) {
                                    textView.setAlpha(1.0f);
                                }
                                View view8 = view7;
                                if (view8 != null) {
                                    view8.setAlpha(0.0f);
                                }
                            }
                        });
                        if (!c2307841FFb.LJ) {
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) duxBadgeView, 164));
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view6, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(250L).setStartDelay(190L);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view6, "scaleX", 0.0f, 1.0f);
                        objectAnimatorOfFloat2.setDuration(250L).setStartDelay(190L);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view6, "scaleY", 0.0f, 1.0f);
                        objectAnimatorOfFloat3.setDuration(250L).setStartDelay(190L);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FFU
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                c2307841FFb.LJFF = false;
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view8 = view6;
                                if (view8 != null) {
                                    view8.setVisibility(0);
                                }
                                RemoteImageView remoteImageView5 = remoteImageView4;
                                if (remoteImageView5 != null) {
                                    remoteImageView5.setVisibility(0);
                                }
                                c2307841FFb.LJ = true;
                            }
                        });
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FFc
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation, boolean z5) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC2307941FFl operator = c2307841FFb.LIZ.b.getOperator();
                                if (operator != null && operator.LJJIIZI()) {
                                    c2307841FFb.LIZIZ();
                                    View view8 = view6;
                                    if (view8 != null) {
                                        view8.setAlpha(0.0f);
                                    }
                                    View view9 = view7;
                                    if (view9 != null) {
                                        view9.setVisibility(0);
                                    }
                                    View viewLJJIL2 = c2307841FFb.LIZ.LJJIL();
                                    if (viewLJJIL2 != null) {
                                        viewLJJIL2.setAlpha(1.0f);
                                    }
                                    c2307841FFb.LIZ.LIZIZ(1.0f, C2307911FFi.LIZ);
                                    View view10 = view7;
                                    if (view10 != null) {
                                        view10.setAlpha(1.0f);
                                    }
                                }
                            }
                        });
                        animatorSet.start();
                        function0.invoke();
                    }
                    InterfaceC2308021FFt interfaceC2308021FFt2 = interfaceC2308021FFt;
                    if (interfaceC2308021FFt2 != null) {
                        interfaceC2308021FFt2.onComplete();
                    }
                }
            });
            return;
        }
        if (this.LIZ.getBadgeStyle() == 1) {
            if (this.LJIIIIZZ == null) {
                View view2 = this.LIZ.f10388m;
                Intrinsics.checkNotNull(view2);
                this.LJIIIIZZ = new C2307861FFd(view2, this.LIZ.getView(), R.id._4ra_res_0x7f0ac762);
            }
            c2307861FFd = this.LJIIIIZZ;
        } else {
            if (this.LJIIIZ == null) {
                RemoteImageView remoteImageView2 = this.LIZ.l;
                Intrinsics.checkNotNull(remoteImageView2);
                this.LJIIIZ = new C2307861FFd(remoteImageView2, this.LIZ.getView(), R.id._4rb_res_0x7f0ac763);
            }
            c2307861FFd = this.LJIIIZ;
        }
        this.LJIIJ = c2307861FFd;
        View view3 = this.LIZ.f10388m;
        if (view3 != null) {
            if (view3.getVisibility() != 0) {
                view3.setAlpha(0.0f);
            }
            view3.setVisibility(0);
        }
        final RemoteImageView remoteImageView3 = this.LIZ.l;
        Intrinsics.checkNotNull(remoteImageView3);
        C2307861FFd c2307861FFd2 = this.LJIIJ;
        if (c2307861FFd2 != null) {
            ViewGroup viewGroup = c2307861FFd2.LIZJ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            DuxImageView duxImageView = c2307861FFd2.LIZLLL;
            if (duxImageView != null) {
                duxImageView.setVisibility(4);
            }
            DuxImageView duxImageView2 = c2307861FFd2.LJ;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(4);
            }
            if (((Boolean) HpBugFixSwitchAvatarGetBitmapFromView.LIZ.getValue()).booleanValue()) {
                try {
                    Bitmap bitmapLJFF = ViewExtensionsKt.LJFF(c2307861FFd2.LIZ);
                    DuxImageView duxImageView3 = c2307861FFd2.LJ;
                    if (duxImageView3 != null) {
                        duxImageView3.setImageBitmap(bitmapLJFF);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.bot.hom60", "swavbef", "java/lang/Throwable", ProfileManager.VERSION);
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c2307861FFd2.LIZ);
                    sb2.append(" outSnapView getBitmapFromView failed");
                    c2207811BMi2.LIZIZ("BottomTabAvatarManager", StringBuilderCache.release(sb2), th);
                    LIZIZ();
                    return;
                }
            } else {
                DuxImageView duxImageView4 = c2307861FFd2.LJ;
                if (duxImageView4 != null) {
                    duxImageView4.setImageBitmap(ViewExtensionsKt.LJFF(c2307861FFd2.LIZ));
                }
            }
            DuxImageView duxImageView5 = c2307861FFd2.LJ;
            if (duxImageView5 != null) {
                duxImageView5.setVisibility(0);
            }
        }
        Intrinsics.checkNotNull(urlModel);
        LJ(urlModel, remoteImageView3, c1761040vop, z2, false, new DummyImageDisplayListener() { // from class: X.1FFV
            public boolean LIZIZ = true;

            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
                super.onRelease(uri);
                if (!HpBugFixSwitchAvatarInBackground.LIZ() || !this.LIZIZ) {
                    return;
                }
                C2207811BMi c2207811BMi3 = C2207811BMi.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("switchAvatarByEffect onRelease() uri = ");
                sb3.append(uri);
                c2207811BMi3.LIZLLL("BottomTabAvatarManager", StringBuilderCache.release(sb3));
                this.LIZIZ = false;
                C2307841FFb c2307841FFb = this.LIZJ;
                c2307841FFb.LJFF = false;
                c2307841FFb.LJI();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view4, Throwable th2) {
                if (!this.LIZIZ) {
                    return;
                }
                this.LIZIZ = false;
                C2207811BMi c2207811BMi3 = C2207811BMi.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("switchAvatarByEffect onFailed() uri = ");
                sb3.append(uri);
                c2207811BMi3.LIZIZ("BottomTabAvatarManager", StringBuilderCache.release(sb3), th2);
                this.LIZJ.LIZIZ();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view4, ImageInfo imageInfo, Animatable animatable) {
                if (!this.LIZIZ) {
                    return;
                }
                C2207811BMi c2207811BMi3 = C2207811BMi.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("switchAvatarByEffect onComplete() called with: uri = ");
                sb3.append(uri);
                sb3.append(", view = ");
                sb3.append(view4);
                sb3.append(", imageInfo = ");
                sb3.append(imageInfo);
                c2207811BMi3.LIZLLL("BottomTabAvatarManager", StringBuilderCache.release(sb3));
                this.LIZIZ = false;
                if (!this.LIZJ.LIZ(urlModel, c1761040vop)) {
                    c2207811BMi3.LIZLLL("BottomTabAvatarManager", "switchAvatarByEffect beforeOnLoadAvatarComplete() return");
                } else {
                    TimonTransmit.android_view_View_post(remoteImageView3, new Runnable(callBack, interfaceC2308021FFt, urlModel) { // from class: X.1FFR
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0<Unit> b;
                        public final /* synthetic */ InterfaceC2308021FFt c;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxImageView duxImageView6;
                            C2307841FFb c2307841FFb = this.a;
                            C2307861FFd c2307861FFd3 = c2307841FFb.LJIIJ;
                            Float fValueOf = Float.valueOf(0.0f);
                            if (c2307861FFd3 != null) {
                                if (((Boolean) HpBugFixSwitchAvatarGetBitmapFromView.LIZ.getValue()).booleanValue()) {
                                    try {
                                        Bitmap bitmapLJFF2 = ViewExtensionsKt.LJFF(c2307861FFd3.LIZ);
                                        DuxImageView duxImageView7 = c2307861FFd3.LIZLLL;
                                        if (duxImageView7 != null) {
                                            duxImageView7.setImageBitmap(bitmapLJFF2);
                                        }
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.tab.ui.bot.HomeBottomTabAvatarManager$switchAvatarByEffect$2$onComplete$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        C2207811BMi.LIZIZ.LIZIZ("BottomTabAvatarManager", c2307861FFd3.LIZ + " inSnapView getBitmapFromView failed", th2);
                                        c2307841FFb.LIZIZ();
                                        return;
                                    }
                                } else {
                                    DuxImageView duxImageView8 = c2307861FFd3.LIZLLL;
                                    if (duxImageView8 != null) {
                                        duxImageView8.setImageBitmap(ViewExtensionsKt.LJFF(c2307861FFd3.LIZ));
                                    }
                                }
                                DuxImageView duxImageView9 = c2307861FFd3.LIZLLL;
                                if (duxImageView9 != null) {
                                    duxImageView9.setVisibility(0);
                                }
                                DuxImageView duxImageView10 = c2307861FFd3.LIZLLL;
                                if (duxImageView10 != null) {
                                    duxImageView10.setAlpha(0.0f);
                                }
                            }
                            final C2307841FFb c2307841FFb2 = this.a;
                            Function0<Unit> function0 = this.b;
                            c2307841FFb2.getClass();
                            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                            if (((Number) HpDotAvatarSwitchEffectExp.LIZ.getValue()).intValue() == 1) {
                                C2307861FFd c2307861FFd4 = c2307841FFb2.LJIIJ;
                                DuxImageView duxImageView11 = null;
                                if (c2307861FFd4 != null) {
                                    duxImageView6 = c2307861FFd4.LIZLLL;
                                } else {
                                    duxImageView6 = null;
                                }
                                float f = 15;
                                listEmptyList = C2307841FFb.LIZJ(duxImageView6, new C2301651EwK(new Pair(fValueOf, Float.valueOf(1.0f)), new Pair(Float.valueOf(0.769f), Float.valueOf(1.0f)), new Pair(Float.valueOf(0.769f), Float.valueOf(1.0f)), new Pair(Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), fValueOf)));
                                C2307861FFd c2307861FFd5 = c2307841FFb2.LJIIJ;
                                if (c2307861FFd5 != null) {
                                    duxImageView11 = c2307861FFd5.LJ;
                                }
                                listEmptyList2 = C2307841FFb.LIZJ(duxImageView11, new C2301651EwK(new Pair(Float.valueOf(1.0f), fValueOf), new Pair(Float.valueOf(1.0f), Float.valueOf(0.769f)), new Pair(Float.valueOf(1.0f), Float.valueOf(0.769f)), new Pair(fValueOf, Float.valueOf(-MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))));
                            }
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(CollectionsKt___CollectionsKt.plus((Collection) listEmptyList, (Iterable) listEmptyList2));
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FFS
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    View view5;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C2307841FFb c2307841FFb3 = c2307841FFb2;
                                    c2307841FFb3.LJ = true;
                                    C2307861FFd c2307861FFd6 = c2307841FFb3.LJIIJ;
                                    if (c2307861FFd6 != null && (view5 = c2307861FFd6.LIZ) != null) {
                                        view5.setAlpha(0.0f);
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation, boolean z4) {
                                    View view5;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C2307861FFd c2307861FFd6 = c2307841FFb2.LJIIJ;
                                    if (c2307861FFd6 != null && (view5 = c2307861FFd6.LIZ) != null) {
                                        view5.setAlpha(1.0f);
                                    }
                                    C2307841FFb c2307841FFb3 = c2307841FFb2;
                                    c2307841FFb3.LJFF = false;
                                    c2307841FFb3.LJI();
                                }
                            });
                            animatorSet.start();
                            function0.invoke();
                            InterfaceC2308021FFt interfaceC2308021FFt2 = this.c;
                            if (interfaceC2308021FFt2 != null) {
                                interfaceC2308021FFt2.onComplete();
                            }
                        }
                    });
                }
            }
        });
    }
}
