package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.experiment.HpBugFixSwitchAvatarInBackground;
import com.ss.android.ugc.aweme.homepage.experiment.HpDotAvatarSwitchEffectExp;
import com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1FFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307971FFo {
    public final HomeTopTabItemViewDelegate LIZ;
    public final float LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public AnimatorSet LJFF;
    public String LJI;
    public UrlModel LJII;
    public boolean LJIIIIZZ;
    public RunnableC2308001FFr LJIIIZ;

    public final void LIZ(boolean z) {
        RemoteImageView remoteImageView;
        UrlModel urlModel = this.LJII;
        if (urlModel == null || (remoteImageView = this.LIZ.p) == null) {
            return;
        }
        LIZIZ(urlModel, remoteImageView, z, null);
    }

    public C2307971FFo(HomeTopTabItemViewDelegate homeTopTabItemViewDelegate, float f) {
        Intrinsics.checkNotNullParameter(homeTopTabItemViewDelegate, "homeTopTabItemViewDelegate");
        this.LIZ = homeTopTabItemViewDelegate;
        this.LIZIZ = f;
        this.LIZJ = "HomeTopTabAvatarManager";
        this.LJFF = new AnimatorSet();
        this.LJI = "";
    }

    public final void LIZIZ(UrlModel urlModel, RemoteImageView remoteImageView, boolean z, C2307961FFn c2307961FFn) {
        int iRoundToInt;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        if (z && this.LIZIZ > 0.0f) {
            DuxBadgeView duxBadgeView = this.LIZ.q;
            if ((duxBadgeView instanceof DuxBadgeView) && duxBadgeView != null) {
                int i = remoteImageView.getLayoutParams().height;
                float dotSizePx = duxBadgeView.getDotSizePx();
                float translationX = duxBadgeView.getTranslationX();
                float translationY = duxBadgeView.getTranslationY();
                Integer numValueOf = Integer.valueOf(this.LIZ.h.getHeight());
                if (numValueOf.intValue() > 0) {
                    iRoundToInt = numValueOf.intValue();
                } else {
                    Lazy<Integer> lazy = HomeTopTabItemViewDelegate.Q;
                    Integer num = 44;
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                float f = (iRoundToInt - i) / 2;
                float f2 = i;
                lightenImageRequestBuilderLoad.transform(new C0L2X((translationX + f2) / f2, (translationY - f) / f2, dotSizePx / f2, TypedValue.applyDimension(1, this.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) / f2));
            }
        }
        if (c2307961FFn != null) {
            lightenImageRequestBuilderLoad.intoImageView(remoteImageView);
            lightenImageRequestBuilderLoad.display(c2307961FFn);
        } else {
            lightenImageRequestBuilderLoad.intoImageView(remoteImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.1FFn] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.1FFr, java.lang.Runnable] */
    public final void LIZJ(final UrlModel userAvatar, final String componentId, final InterfaceC2308021FFt interfaceC2308021FFt, final boolean z, final boolean z2, final Function0<Unit> callBack) {
        Lifecycle.State currentState;
        boolean z3;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(userAvatar, "userAvatar");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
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
        if (!HpBugFixSwitchAvatarInBackground.LIZ() ? this.LJIIIIZZ || this.LIZLLL : this.LJIIIIZZ || this.LIZLLL || !z3) {
            if (HpBugFixSwitchAvatarInBackground.LIZ()) {
                ?? r4 = new Runnable() { // from class: X.1FFr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!Intrinsics.areEqual(this.a.LJIIIZ, this)) {
                            return;
                        }
                        this.a.LIZJ(userAvatar, componentId, interfaceC2308021FFt, z, z2, callBack);
                    }
                };
                this.LJIIIZ = r4;
                ThreadUtils.LIZJ(100L, r4);
                return;
            }
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.1FFs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(userAvatar, componentId, interfaceC2308021FFt, z, z2, callBack);
                }
            });
            return;
        }
        this.LJIIIZ = null;
        Lazy lazy = HpDotAvatarSwitchEffectExp.LIZ;
        if (this.LIZ.getBadgeStyle() != 2) {
            this.LIZ.getBadgeStyle();
        }
        if (this.LIZLLL) {
            C781380UeD.LIZ(1, 2, componentId);
            if (interfaceC2308021FFt == null) {
                return;
            }
            InterfaceC2308021FFt.LIZ.getClass();
            interfaceC2308021FFt.onFailed(2);
            return;
        }
        CustomRelativeLayout customRelativeLayout = this.LIZ.o;
        if (customRelativeLayout == null) {
            return;
        }
        this.LIZLLL = true;
        if (customRelativeLayout.getVisibility() != 0) {
            customRelativeLayout.setAlpha(0.0f);
        }
        customRelativeLayout.setVisibility(0);
        this.LJI = FormatExtensionKtKt.toJSONString(userAvatar);
        RemoteImageView remoteImageView = this.LIZ.p;
        if (remoteImageView == null) {
            return;
        }
        LIZIZ(userAvatar, remoteImageView, z2, new DummyImageDisplayListener() { // from class: X.1FFn
            public boolean LIZIZ = true;

            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
                super.onRelease(uri);
                if (!HpBugFixSwitchAvatarInBackground.LIZ() || !this.LIZIZ) {
                    return;
                }
                C1BTG c1btg = C1BTG.LIZIZ;
                String str = this.LIZJ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showAvatarByDefault onRelease() uri = ");
                sb.append(uri);
                c1btg.LIZLLL(str, StringBuilderCache.release(sb));
                this.LIZIZ = false;
                this.LIZJ.LIZLLL = false;
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) throws Resources.NotFoundException, NumberFormatException {
                if (!this.LIZIZ) {
                    return;
                }
                this.LIZIZ = false;
                C2307971FFo c2307971FFo = this.LIZJ;
                String str = componentId;
                InterfaceC2308021FFt interfaceC2308021FFt2 = interfaceC2308021FFt;
                c2307971FFo.LIZ.LJJIJLIJ(0, true);
                C781380UeD.LIZ(1, 1, str);
                if (interfaceC2308021FFt2 != null) {
                    InterfaceC2308021FFt.LIZ.getClass();
                    interfaceC2308021FFt2.onFailed(1);
                }
                c2307971FFo.LIZLLL = false;
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) throws Resources.NotFoundException, NumberFormatException {
                CustomRelativeLayout customRelativeLayout2;
                RemoteImageView remoteImageView2;
                DuxBadgeView duxBadgeView;
                View contentView;
                DuxBadgeView duxBadgeView2;
                final CustomRelativeLayout customRelativeLayout3;
                RemoteImageView remoteImageView3;
                DuxBadgeView duxBadgeView3;
                final View contentView2;
                final DuxBadgeView duxBadgeView4;
                View view2;
                long j;
                int i;
                ObjectAnimator objectAnimatorOfFloat;
                if (!this.LIZIZ) {
                    return;
                }
                this.LIZIZ = false;
                C2307971FFo c2307971FFo = this.LIZJ;
                UrlModel urlModel = userAvatar;
                String str = componentId;
                InterfaceC2308021FFt interfaceC2308021FFt2 = interfaceC2308021FFt;
                if (!Intrinsics.areEqual(c2307971FFo.LJI, FormatExtensionKtKt.toJSONString(urlModel))) {
                    c2307971FFo.LIZ.LJJIJLIJ(0, true);
                    C781380UeD.LIZ(1, 4, str);
                    if (interfaceC2308021FFt2 != null) {
                        new Throwable("uri change");
                        InterfaceC2308021FFt.LIZ.getClass();
                        interfaceC2308021FFt2.onFailed(1);
                    }
                    c2307971FFo.LIZLLL = false;
                    return;
                }
                c2307971FFo.LJII = urlModel;
                if (z) {
                    final C2307971FFo c2307971FFo2 = this.LIZJ;
                    final UrlModel urlModel2 = userAvatar;
                    final String str2 = componentId;
                    final InterfaceC2308021FFt interfaceC2308021FFt3 = interfaceC2308021FFt;
                    Function0<Unit> function0 = callBack;
                    HomeTopTabItemViewDelegate homeTopTabItemViewDelegate = c2307971FFo2.LIZ;
                    if (homeTopTabItemViewDelegate != null && (customRelativeLayout3 = homeTopTabItemViewDelegate.o) != null && (remoteImageView3 = homeTopTabItemViewDelegate.p) != null && (duxBadgeView3 = homeTopTabItemViewDelegate.q) != null && (contentView2 = homeTopTabItemViewDelegate.getContentView()) != null) {
                        HomeTopTabItemViewDelegate homeTopTabItemViewDelegate2 = c2307971FFo2.LIZ;
                        if (homeTopTabItemViewDelegate2 != null) {
                            duxBadgeView4 = homeTopTabItemViewDelegate2.f10384m;
                        } else {
                            duxBadgeView4 = null;
                        }
                        if (c2307971FFo2.LJ) {
                            view2 = null;
                            j = 0;
                        } else {
                            view2 = contentView2;
                            j = 200;
                        }
                        final float alpha = contentView2.getAlpha();
                        if (view2 != null) {
                            customRelativeLayout3.setAlpha(0.0f);
                            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", view2.getAlpha(), 0.0f);
                            objectAnimatorOfFloat.setDuration(200L);
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04Ga
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    contentView2.setVisibility(0);
                                    contentView2.setAlpha(alpha);
                                    DuxBadgeView duxBadgeView5 = duxBadgeView4;
                                    if (duxBadgeView5 != null) {
                                        duxBadgeView5.setAlpha(1.0f);
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    contentView2.setVisibility(4);
                                    contentView2.setAlpha(alpha);
                                    DuxBadgeView duxBadgeView5 = duxBadgeView4;
                                    if (duxBadgeView5 != null) {
                                        duxBadgeView5.setAlpha(0.0f);
                                    }
                                }
                            });
                            objectAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) duxBadgeView4, 165));
                            i = 2;
                        } else {
                            i = 2;
                            objectAnimatorOfFloat = null;
                        }
                        float[] fArr = new float[i];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(remoteImageView3, "alpha", fArr);
                        objectAnimatorOfFloat2.setDuration(250L).setStartDelay(j);
                        float[] fArr2 = new float[i];
                        // fill-array-data instruction
                        fArr2[0] = 0.0f;
                        fArr2[1] = 1.0f;
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(duxBadgeView3, "alpha", fArr2);
                        objectAnimatorOfFloat3.setDuration(250L).setStartDelay(j);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.1CS7
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                customRelativeLayout3.setAlpha(1.0f);
                            }
                        });
                        float[] fArr3 = new float[i];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(customRelativeLayout3, "scaleX", fArr3);
                        objectAnimatorOfFloat4.setDuration(250L).setStartDelay(j);
                        float[] fArr4 = new float[i];
                        // fill-array-data instruction
                        fArr4[0] = 0.0f;
                        fArr4[1] = 1.0f;
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(customRelativeLayout3, "scaleY", fArr4);
                        objectAnimatorOfFloat5.setDuration(250L).setStartDelay(j);
                        if (objectAnimatorOfFloat != null) {
                            c2307971FFo2.LJFF.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
                        } else {
                            c2307971FFo2.LJFF.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
                        }
                        TimonTransmit.android_animation_Animator_addListener(c2307971FFo2.LJFF, new AnimatorListenerAdapter(customRelativeLayout3, str2, interfaceC2308021FFt3, urlModel2) { // from class: X.1FFp
                            public DelegateAnimatorListener _d_p;
                            public final /* synthetic */ View b;
                            public final /* synthetic */ String c;
                            public final /* synthetic */ InterfaceC2308021FFt d;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                this.a.LJ = true;
                                View view3 = this.b;
                                if (view3 != null) {
                                    view3.setVisibility(0);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) throws Resources.NotFoundException, NumberFormatException {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C2307971FFo c2307971FFo3 = this.a;
                                String str3 = this.c;
                                InterfaceC2308021FFt interfaceC2308021FFt4 = this.d;
                                if (interfaceC2308021FFt4 != null) {
                                    InterfaceC2308021FFt.LIZ.getClass();
                                    interfaceC2308021FFt4.onFailed(3);
                                }
                                c2307971FFo3.LIZLLL = false;
                                c2307971FFo3.LJ = false;
                                C781380UeD.LIZ(1, 3, str3);
                                c2307971FFo3.LIZ.LJJIJLIJ(0, true);
                                TimonTransmit.android_animation_Animator_removeListener(c2307971FFo3.LJFF, this);
                                c2307971FFo3.LJFF = new AnimatorSet();
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation, boolean z4) throws Resources.NotFoundException, NumberFormatException {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C2307971FFo c2307971FFo3 = this.a;
                                String str3 = this.c;
                                c2307971FFo3.LIZLLL = false;
                                C781380UeD.LIZ(0, 0, str3);
                                c2307971FFo3.LIZ.LJJIJLIJ(1, true);
                                TimonTransmit.android_animation_Animator_removeListener(c2307971FFo3.LJFF, this);
                                c2307971FFo3.LJFF = new AnimatorSet();
                            }
                        });
                        c2307971FFo2.LJFF.start();
                        function0.invoke();
                    }
                } else {
                    C2307971FFo c2307971FFo3 = this.LIZJ;
                    String str3 = componentId;
                    Function0<Unit> function02 = callBack;
                    HomeTopTabItemViewDelegate homeTopTabItemViewDelegate3 = c2307971FFo3.LIZ;
                    if (homeTopTabItemViewDelegate3 != null && (customRelativeLayout2 = homeTopTabItemViewDelegate3.o) != null && (remoteImageView2 = homeTopTabItemViewDelegate3.p) != null && (duxBadgeView = homeTopTabItemViewDelegate3.q) != null && (contentView = homeTopTabItemViewDelegate3.getContentView()) != null) {
                        HomeTopTabItemViewDelegate homeTopTabItemViewDelegate4 = c2307971FFo3.LIZ;
                        if (homeTopTabItemViewDelegate4 != null) {
                            duxBadgeView2 = homeTopTabItemViewDelegate4.f10384m;
                        } else {
                            duxBadgeView2 = null;
                        }
                        float alpha2 = contentView.getAlpha();
                        contentView.setVisibility(4);
                        contentView.setAlpha(alpha2);
                        if (duxBadgeView2 != null) {
                            duxBadgeView2.setAlpha(0.0f);
                        }
                        customRelativeLayout2.setAlpha(1.0f);
                        customRelativeLayout2.setVisibility(0);
                        duxBadgeView.setAlpha(1.0f);
                        remoteImageView2.setAlpha(1.0f);
                        HomeTopTabItemViewDelegate homeTopTabItemViewDelegate5 = c2307971FFo3.LIZ;
                        if (homeTopTabItemViewDelegate5 != null) {
                            homeTopTabItemViewDelegate5.LJJIJLIJ(1, true);
                        }
                        c2307971FFo3.LJ = true;
                        c2307971FFo3.LIZLLL = false;
                        c2307971FFo3.LJIIIIZZ = false;
                        C781380UeD.LIZ(0, 0, str3);
                        function02.invoke();
                    }
                }
                InterfaceC2308021FFt interfaceC2308021FFt4 = interfaceC2308021FFt;
                if (interfaceC2308021FFt4 != null) {
                    interfaceC2308021FFt4.onComplete();
                }
            }
        });
    }
}
