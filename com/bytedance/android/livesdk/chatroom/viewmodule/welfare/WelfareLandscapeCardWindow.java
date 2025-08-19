package com.bytedance.android.livesdk.chatroom.viewmodule.welfare;

import X.AbstractC1625090sHY;
import X.C1624120sFz;
import X.InterfaceC1360680lP5;
import X.InterfaceC1624080sFv;
import X.InterfaceC1624110sFy;
import android.animation.Animator;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.WelfareLandscapeCardWindow;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.right.WelfareProjectBottomRightCardWidget;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class WelfareLandscapeCardWindow extends AbstractC1625090sHY {

    /* renamed from: m, reason: collision with root package name */
    public final DataCenter f6391m;
    public ScaleAnimation n;
    public boolean o;

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625110sHa
    public final DataCenter getDataCenter() {
        return this.f6391m;
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZI() {
        DataCenter dataCenter = this.f6391m;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_welfare_component_show", Boolean.FALSE);
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJ() {
        DataCenter dataCenter = this.f6391m;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_welfare_component_show", Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1625070sHW
    public final InterfaceC1624110sFy<?, ?> content() {
        C1624120sFz c1624120sFz = InterfaceC1624110sFy.LIZ;
        final Class<WelfareProjectBottomRightCardWidget> cls = WelfareProjectBottomRightCardWidget.class;
        final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 1098);
        c1624120sFz.getClass();
        return new InterfaceC1360680lP5() { // from class: X.0lP6
            public final /* synthetic */ Function1<C1358900lMD, ViewGroup> LIZLLL = null;

            @Override // X.InterfaceC1624110sFy
            public final Class<? extends Widget> LIZ(Unit params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return cls;
            }

            @Override // X.InterfaceC1360680lP5
            public final void LIZJ(Widget widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Function1<Object, Unit> function1 = aLambdaS914S0100000_30;
                if (function1 != null) {
                    function1.invoke(widget);
                }
            }

            @Override // X.InterfaceC1360680lP5
            public final ViewGroup LIZIZ(C1358900lMD params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Function1<C1358900lMD, ViewGroup> function1 = this.LIZLLL;
                if (function1 != null) {
                    return function1.invoke(params);
                }
                return null;
            }
        };
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIJZLJL() {
        CardConstraint cardConstraint = this.f;
        cardConstraint.getClass();
        CardConstraint cardConstraint2 = new CardConstraint(cardConstraint);
        cardConstraint2.LIZIZ(CardConstraint.Position.BottomRight);
        cardConstraint2.LIZ(new ALambdaS916S0100000_32(this, 243));
        LJJIJL(cardConstraint2);
        LJIILL(new InterfaceC1624080sFv() { // from class: X.0sG4
            @Override // X.InterfaceC1624080sFv
            public final Animator LIZ(View view) {
                return null;
            }

            @Override // X.InterfaceC1624080sFv
            public final Animator LIZIZ(View view) {
                return null;
            }

            @Override // X.InterfaceC1624080sFv
            public final boolean LIZJ(final View animView, boolean z, final C1624060sFt listener) {
                Intrinsics.checkNotNullParameter(animView, "animView");
                Intrinsics.checkNotNullParameter(listener, "listener");
                ScaleAnimation scaleAnimation = this.LIZ.n;
                if (scaleAnimation != null) {
                    scaleAnimation.cancel();
                }
                if (z) {
                    if (this.LIZ.o) {
                        Function0<Unit> function0 = listener.LIZ;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        Function0<Unit> function02 = listener.LIZIZ;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        UtilityKotlinExtentionsKt.LJIJI(animView);
                        if (!LIVE_WELFARE_CONFIG.INSTANCE.getValue().isToolbarAnimatedEnable()) {
                            this.LIZ.LJJIZ(animView);
                            return true;
                        }
                        Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                        final WelfareLandscapeCardWindow welfareLandscapeCardWindow = this.LIZ;
                        handlerLIZIZ.postDelayed(new Runnable() { // from class: X.0sG6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                welfareLandscapeCardWindow.LJJIZ(animView);
                            }
                        }, 500L);
                        return true;
                    }
                    UtilityKotlinExtentionsKt.LJIL(animView);
                    animView.setScaleX(1.0f);
                    animView.setScaleY(1.0f);
                    animView.setAlpha(1.0f);
                    Function0<Unit> function03 = listener.LIZ;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    Function0<Unit> function04 = listener.LIZIZ;
                    if (function04 == null) {
                        return true;
                    }
                    function04.invoke();
                    return true;
                }
                WelfareLandscapeCardWindow welfareLandscapeCardWindow2 = this.LIZ;
                if (welfareLandscapeCardWindow2.o) {
                    ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.0f, 1, 0.8f);
                    scaleAnimation2.setDuration(360L);
                    welfareLandscapeCardWindow2.n = scaleAnimation2;
                    ScaleAnimation scaleAnimation3 = this.LIZ.n;
                    if (scaleAnimation3 != null) {
                        scaleAnimation3.setAnimationListener(new Animation.AnimationListener() { // from class: X.0sG5
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation) {
                                Function0<Unit> function05 = listener.LIZ;
                                if (function05 != null) {
                                    function05.invoke();
                                }
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                animView.setVisibility(8);
                                Function0<Unit> function05 = listener.LIZIZ;
                                if (function05 != null) {
                                    function05.invoke();
                                }
                            }
                        });
                    }
                    animView.startAnimation(this.LIZ.n);
                    return true;
                }
                UtilityKotlinExtentionsKt.LJIJI(animView);
                Function0<Unit> function05 = listener.LIZ;
                if (function05 != null) {
                    function05.invoke();
                }
                Function0<Unit> function06 = listener.LIZIZ;
                if (function06 == null) {
                    return true;
                }
                function06.invoke();
                return true;
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WelfareLandscapeCardWindow(DataCenter dataCenter) {
        CardTypeAndPriority cardTypeAndPriority = CardTypeAndPriority.WelfareProject;
        super(dataCenter, cardTypeAndPriority.getType(), cardTypeAndPriority.getPriority());
        this.f6391m = dataCenter;
        this.o = true;
    }

    public final void LJJIZ(View view) {
        if (view == null) {
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.0f, 1, 0.8f);
        scaleAnimation.setDuration(440L);
        this.n = scaleAnimation;
        UtilityKotlinExtentionsKt.LJIL(view);
        view.startAnimation(this.n);
    }
}
