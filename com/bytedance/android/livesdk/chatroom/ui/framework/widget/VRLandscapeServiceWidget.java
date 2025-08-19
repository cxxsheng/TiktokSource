package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C06VI;
import X.C1560805x5;
import X.C1572805z1;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1689206ch;
import X.InterfaceC1162204Zt;
import X.InterfaceC1540405tn;
import X.InterfaceC1558805wl;
import X.InterfaceC1591810rPs;
import X.InterfaceC1613830rzO;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VRLandscapeServiceWidget extends MiddlewareRoomWidget {
    public InterfaceC1558805wl a;
    public InterfaceC1540405tn b;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
    }

    public final LottieAnimationView sG() {
        InterfaceC1558805wl interfaceC1558805wl = this.a;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.sG();
        }
        return null;
    }

    public final LinearLayout un0() {
        InterfaceC1558805wl interfaceC1558805wl = this.a;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.un0();
        }
        return null;
    }

    public final void Ig() {
        if (sG() != null && un0() != null) {
            LottieAnimationView lottieAnimationViewSG = sG();
            if (lottieAnimationViewSG != null) {
                lottieAnimationViewSG.removeAllAnimatorListeners();
            }
            LinearLayout linearLayoutUn0 = un0();
            if (linearLayoutUn0 != null) {
                linearLayoutUn0.setVisibility(8);
            }
        }
    }

    public final void Kg() {
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtH2;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS != null && (interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS)) != null && (interfaceC1162204ZtH2 = interfaceC1591810rPsLJI.H2()) != null && (observableOnValueChanged = interfaceC1162204ZtH2.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 515), 282));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJI;
        InterfaceC918970Zue interfaceC918970Zue;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = null;
        if (componentContext != null) {
            interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(componentContext);
        }
        this.b = interfaceC1540405tnLIZIZ;
        this.a = C1572805z1.LJI(getComponentContext());
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS != null && (interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(c1627510sLS)) != null && (interfaceC1162204ZtLJIJI = interfaceC1613830rzOLIZLLL.LJIJI()) != null) {
            if (interfaceC1162204ZtLJIJI.getValue().booleanValue()) {
                Kg();
                return;
            }
            Observable<Boolean> observableOnValueChanged = interfaceC1162204ZtLJIJI.onValueChanged();
            if (observableOnValueChanged == null || (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(this))) == null) {
                return;
            }
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), 282));
        }
    }

    public final void Jg(final boolean z) {
        if (sG() != null && un0() != null) {
            LiveVrContext.z.getClass();
            final C06VI c06viLIZ = C1560805x5.LIZ();
            if (c06viLIZ == null) {
                return;
            }
            LottieAnimationView lottieAnimationViewSG = sG();
            if (lottieAnimationViewSG != null) {
                lottieAnimationViewSG.removeAllAnimatorListeners();
            }
            LottieAnimationView lottieAnimationViewSG2 = sG();
            if (lottieAnimationViewSG2 != null) {
                lottieAnimationViewSG2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.063s
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (z) {
                            this.Ig();
                            c06viLIZ.EW();
                            return;
                        }
                        LottieAnimationView lottieAnimationViewSG3 = this.sG();
                        if (lottieAnimationViewSG3 != null) {
                            lottieAnimationViewSG3.setImageAssetsFolder("swipe_upDown/images");
                            lottieAnimationViewSG3.setAnimation("swipe_upDown/swipeUpDown.json");
                        }
                        this.Jg(true);
                        LottieAnimationView lottieAnimationViewSG4 = this.sG();
                        if (lottieAnimationViewSG4 == null) {
                            return;
                        }
                        lottieAnimationViewSG4.playAnimation();
                    }
                });
            }
        }
    }
}
