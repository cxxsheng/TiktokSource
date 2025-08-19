package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.AnonymousClass0639;
import X.C1572805z1;
import X.C1576205zZ;
import X.C15874063h;
import X.C1621630sBy;
import X.C1633706Lc;
import X.InterfaceC1540405tn;
import X.InterfaceC1558705wk;
import X.InterfaceC1558805wl;
import X.InterfaceC1572905z2;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorEffectFilterWidget extends MiddlewareRoomWidget implements InterfaceC1558705wk {
    public InterfaceC1558805wl a;
    public InterfaceC1540405tn b;
    public AnimationSet c;
    public AnimationSet d;
    public final int e = 300;
    public final int f = 50;
    public final int g = CameraPositionSearchWaitTime.DEFAULT;
    public final CompositeDisposable h = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final View m01() {
        InterfaceC1558805wl interfaceC1558805wl = this.a;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.m01();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.h.clear();
        View viewM01 = m01();
        if (viewM01 != null) {
            viewM01.clearAnimation();
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1558705wk.class);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1540405tn interfaceC1540405tn;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        Property<Boolean> propertyDX;
        Disposable disposableLIZ;
        InterfaceC1572905z2 interfaceC1572905z2LIZ2;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ2 = componentContext.LIZ()) != null) {
            interfaceC1540405tn = (InterfaceC1540405tn) interfaceC1572905z2LIZ2.getAbility(InterfaceC1540405tn.class);
        } else {
            interfaceC1540405tn = null;
        }
        this.b = interfaceC1540405tn;
        this.a = C1572805z1.LJI(getComponentContext());
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        if (interfaceC1540405tn2 != null && (propertyDX = interfaceC1540405tn2.DX()) != null && (disposableLIZ = MiddlewareChatChannelUtilsKt.LIZ(propertyDX, new ALambdaS887S0100000_3(this, 485))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.h);
        }
        LayerContext componentContext2 = getComponentContext();
        if (componentContext2 != null && (interfaceC1572905z2LIZ = componentContext2.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1558705wk.class, this);
        }
    }

    public final AnimationSet Ig(boolean z) {
        TextView textViewAg0;
        int width;
        int i;
        int i2;
        int iLJJI = C1621630sBy.LJJI();
        InterfaceC1558805wl interfaceC1558805wl = this.a;
        if (interfaceC1558805wl != null) {
            textViewAg0 = interfaceC1558805wl.Ag0();
        } else {
            textViewAg0 = null;
        }
        if (textViewAg0 != null) {
            width = textViewAg0.getWidth();
        } else {
            width = 0;
        }
        int i3 = (iLJJI - width) / 2;
        AnimationSet animationSet = new AnimationSet(false);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(new LinearOutSlowInInterpolator());
        alphaAnimation.setDuration(this.e);
        if (z) {
            i = -i3;
        } else {
            i = i3;
        }
        float f = i;
        int i4 = this.f;
        if (z) {
            i4 = -i4;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(f, i4, 0.0f, 0.0f);
        translateAnimation.setInterpolator(new LinearOutSlowInInterpolator());
        translateAnimation.setDuration(this.e);
        int i5 = this.f;
        if (z) {
            i2 = -i5;
        } else {
            i2 = i5;
        }
        float f2 = i2;
        if (!z) {
            i5 = -i5;
        }
        TranslateAnimation translateAnimation2 = new TranslateAnimation(f2, i5, 0.0f, 0.0f);
        translateAnimation2.setInterpolator(new LinearInterpolator());
        translateAnimation2.setStartOffset(this.e);
        translateAnimation2.setDuration(this.g);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setStartOffset(this.e + this.g);
        alphaAnimation2.setInterpolator(new FastOutSlowInInterpolator());
        alphaAnimation2.setDuration(this.e);
        int i6 = this.f;
        if (!z) {
            i6 = -i6;
        }
        float f3 = i6;
        if (!z) {
            i3 = -i3;
        }
        TranslateAnimation translateAnimation3 = new TranslateAnimation(f3, i3, 0.0f, 0.0f);
        translateAnimation3.setStartOffset(this.e + this.g);
        translateAnimation3.setInterpolator(new FastOutSlowInInterpolator());
        translateAnimation3.setDuration(this.e);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(translateAnimation2);
        animationSet.addAnimation(alphaAnimation2);
        animationSet.addAnimation(translateAnimation3);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.062Q
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View viewM01 = this.a.m01();
                if (viewM01 != null) {
                    viewM01.setVisibility(4);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View viewM01 = this.a.m01();
                if (viewM01 != null) {
                    viewM01.setVisibility(0);
                }
            }
        });
        return animationSet;
    }

    @Override // X.InterfaceC1558705wk
    public final void showFilterName(String str, boolean z) {
        TextView textViewAg0;
        if (isViewValid() && !TextUtils.isEmpty(str)) {
            InterfaceC1558805wl interfaceC1558805wl = this.a;
            if (interfaceC1558805wl != null && (textViewAg0 = interfaceC1558805wl.Ag0()) != null) {
                textViewAg0.setText(str);
            }
            if (z) {
                if (this.c == null) {
                    this.c = Ig(true);
                } else {
                    View viewM01 = m01();
                    if (viewM01 != null) {
                        viewM01.clearAnimation();
                    }
                }
                View viewM012 = m01();
                if (viewM012 != null) {
                    viewM012.startAnimation(this.c);
                    return;
                }
                return;
            }
            if (this.d == null) {
                this.d = Ig(false);
            } else {
                View viewM013 = m01();
                if (viewM013 != null) {
                    viewM013.clearAnimation();
                }
            }
            View viewM014 = m01();
            if (viewM014 == null) {
                return;
            }
            viewM014.startAnimation(this.d);
        }
    }

    @Override // X.InterfaceC1558705wk
    public final void lh(boolean z, boolean z2) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        View viewAt0;
        Fragment fragment;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewGroup viewGroupSz;
        ViewGroup viewGroupSz2;
        ViewPropertyAnimator duration3;
        ViewPropertyAnimator interpolator3;
        ViewPropertyAnimator duration4;
        ViewPropertyAnimator interpolator4;
        View viewAt02;
        Fragment fragment2;
        AnonymousClass0639 anonymousClass0639;
        ViewGroup viewGroupSz3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = null;
        if (z) {
            InterfaceC1540405tn interfaceC1540405tn = this.b;
            if (interfaceC1540405tn != null && (fragment2 = interfaceC1540405tn.getFragment()) != null) {
                MutableLiveData<AnonymousClass0639> mutableLiveData = ((C15874063h) ViewModelProviders.of(fragment2).get(C15874063h.class)).a;
                InterfaceC1558805wl interfaceC1558805wl = this.a;
                if (interfaceC1558805wl != null && (viewGroupSz3 = interfaceC1558805wl.Sz()) != null) {
                    anonymousClass0639 = new AnonymousClass0639(viewGroupSz3.getWidth(), false, z2);
                } else {
                    anonymousClass0639 = null;
                }
                mutableLiveData.setValue(anonymousClass0639);
            }
            InterfaceC1558805wl interfaceC1558805wl2 = this.a;
            if (interfaceC1558805wl2 != null && (viewAt02 = interfaceC1558805wl2.At0()) != null) {
                viewPropertyAnimatorAnimate2 = viewAt02.animate();
            } else {
                viewPropertyAnimatorAnimate2 = null;
            }
            View viewM01 = m01();
            if (viewM01 != null) {
                viewPropertyAnimatorAnimate3 = viewM01.animate();
            }
            if (z2) {
                if (viewPropertyAnimatorAnimate2 != null) {
                    viewPropertyAnimatorAnimate2.alpha(0.0f);
                }
                if (viewPropertyAnimatorAnimate3 != null) {
                    viewPropertyAnimatorAnimate3.alpha(0.0f);
                }
            } else {
                InterfaceC1558805wl interfaceC1558805wl3 = this.a;
                if (interfaceC1558805wl3 != null && (viewGroupSz2 = interfaceC1558805wl3.Sz()) != null) {
                    float width = viewGroupSz2.getWidth();
                    if (viewPropertyAnimatorAnimate2 != null) {
                        viewPropertyAnimatorAnimate2.x(width);
                    }
                }
                InterfaceC1558805wl interfaceC1558805wl4 = this.a;
                if (interfaceC1558805wl4 != null && (viewGroupSz = interfaceC1558805wl4.Sz()) != null) {
                    float width2 = viewGroupSz.getWidth();
                    if (viewPropertyAnimatorAnimate3 != null) {
                        viewPropertyAnimatorAnimate3.x(width2);
                    }
                }
            }
            if (viewPropertyAnimatorAnimate2 != null && (duration4 = viewPropertyAnimatorAnimate2.setDuration(200L)) != null && (interpolator4 = duration4.setInterpolator(new C1576205zZ())) != null) {
                interpolator4.start();
            }
            if (viewPropertyAnimatorAnimate3 != null && (duration3 = viewPropertyAnimatorAnimate3.setDuration(200L)) != null && (interpolator3 = duration3.setInterpolator(new C1576205zZ())) != null) {
                interpolator3.start();
                return;
            }
            return;
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        if (interfaceC1540405tn2 != null && (fragment = interfaceC1540405tn2.getFragment()) != null) {
            ((C15874063h) ViewModelProviders.of(fragment).get(C15874063h.class)).a.setValue(new AnonymousClass0639(0.0f, true, z2));
        }
        InterfaceC1558805wl interfaceC1558805wl5 = this.a;
        if (interfaceC1558805wl5 != null && (viewAt0 = interfaceC1558805wl5.At0()) != null) {
            viewPropertyAnimatorAnimate = viewAt0.animate();
        } else {
            viewPropertyAnimatorAnimate = null;
        }
        View viewM012 = m01();
        if (viewM012 != null) {
            viewPropertyAnimatorAnimate3 = viewM012.animate();
        }
        if (z2) {
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.alpha(1.0f);
            }
            if (viewPropertyAnimatorAnimate3 != null) {
                viewPropertyAnimatorAnimate3.alpha(1.0f);
            }
        } else {
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.x(0.0f);
            }
            if (viewPropertyAnimatorAnimate3 != null) {
                viewPropertyAnimatorAnimate3.x(0.0f);
            }
        }
        if (viewPropertyAnimatorAnimate != null && (duration2 = viewPropertyAnimatorAnimate.setDuration(200L)) != null && (interpolator2 = duration2.setInterpolator(new C1576205zZ())) != null) {
            interpolator2.start();
        }
        if (viewPropertyAnimatorAnimate3 == null || (duration = viewPropertyAnimatorAnimate3.setDuration(200L)) == null || (interpolator = duration.setInterpolator(new C1576205zZ())) == null) {
            return;
        }
        interpolator.start();
    }
}
