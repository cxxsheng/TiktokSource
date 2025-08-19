package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.common;

import X.AbstractC1456330ntM;
import X.C04YG;
import X.C1457080nuZ;
import X.C1458270nwU;
import X.C1458280nwV;
import X.C1458660nx7;
import X.C1458690nxA;
import X.C1458710nxC;
import X.C1458720nxD;
import X.C1458810nxM;
import X.C1458820nxN;
import X.C1458830nxO;
import X.C1458850nxQ;
import X.C1458900nxV;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C902903Ya;
import X.C952503hA;
import X.C952603hB;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import Y.AUListenerS208S0200000_1;
import Y.AUListenerS214S0100000_30;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.view.FullPanelView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.BallTouchListener;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.RoomStateTouchListener;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS1015S0100000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class FloatPivotView {
    public final ViewGravity LIZ;
    public final C1458810nxM LIZIZ;
    public final C1458820nxN LIZJ;
    public final FullExpandedView LIZLLL;
    public C1458720nxD LJ;
    public final C1458710nxC LJFF;
    public final C1457080nuZ LJI;

    public final void LIZJ() {
        this.LJFF.LIZIZ();
        C1458810nxM c1458810nxM = this.LIZIZ;
        c1458810nxM.d.LIZIZ();
        c1458810nxM.e.LIZIZ();
        C1458820nxN c1458820nxN = this.LIZJ;
        c1458820nxN.d.LIZIZ();
        c1458820nxN.e.LIZIZ();
        this.LIZLLL.d.LIZIZ();
    }

    public final void LIZ() {
        InterfaceC1162204Zt<String> interfaceC1162204ZtAo1;
        Observable<String> observableOnValueChanged;
        Observable<String> observableObserveOn;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Observable<T> observableObserveOn2;
        Disposable disposableSubscribe2;
        this.LJFF.LIZ();
        C1458810nxM c1458810nxM = this.LIZIZ;
        c1458810nxM.d.LIZ();
        c1458810nxM.e.LIZ();
        C1458820nxN c1458820nxN = this.LIZJ;
        c1458820nxN.d.LIZ();
        c1458820nxN.e.LIZ();
        FullExpandedView fullExpandedView = this.LIZLLL;
        fullExpandedView.d.LIZ();
        C1458660nx7 c1458660nx7 = fullExpandedView.d;
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(fullExpandedView, 63);
        c1458660nx7.getClass();
        FullPanelView fullPanelView = c1458660nx7.g;
        fullPanelView.getClass();
        fullPanelView.l = aLambdaS914S0100000_30;
        C1458280nwV c1458280nwV = fullPanelView.j;
        if (c1458280nwV != null) {
            c1458280nwV.g = aLambdaS914S0100000_30;
        }
        C1458270nwU c1458270nwU = fullPanelView.k;
        if (c1458270nwU != null) {
            c1458270nwU.d = aLambdaS914S0100000_30;
        }
        if (FloatWindowSetting.LJI()) {
            C1457080nuZ c1457080nuZ = fullExpandedView.f5581t;
            if (c1457080nuZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c1457080nuZ.w.LIZ(c1457080nuZ, C1457080nuZ.E[21])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (observableObserveOn2 = publishSubjectOnEvent.observeOn(AndroidSchedulers.mainThread())) != 0 && (disposableSubscribe2 = observableObserveOn2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(fullExpandedView, 64), 44))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, fullExpandedView.y);
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtAo1 = roomContextLIZLLL.Ao1()) != null && (observableOnValueChanged = interfaceC1162204ZtAo1.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null) {
                final AFLambdaS354S0000000_2 aFLambdaS354S0000000_2 = AFLambdaS354S0000000_2.get$arr$(3);
                Observable<String> observableFilter = observableObserveOn.filter(new Predicate(aFLambdaS354S0000000_2) { // from class: X.0nxa
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS354S0000000_2, "function");
                        this.a = aFLambdaS354S0000000_2;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter != null && (disposableSubscribe = observableFilter.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(fullExpandedView, 65), 44))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, fullExpandedView.y);
                }
            }
        }
        this.LIZIZ.LIZIZ();
        this.LIZJ.LIZLLL();
        this.LIZLLL.LJIIJ();
    }

    public final void LJIIIIZZ(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LJ = position;
        this.LIZIZ.LIZLLL(position);
        this.LIZLLL.LJIJ(position);
        this.LIZJ.LJI(position);
    }

    public final void LJI(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        int i = position.LIZ;
        int i2 = C1458830nxO.LIZ;
        C952503hA.LIZIZ(i, C1458830nxO.LJII(this.LIZ), position.LIZIZ, new ALambdaS914S0100000_30(this, 57), new ALambdaS861S0100000_30(this, 42)).start();
    }

    public final void LJII(C1458850nxQ stateMachine) {
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        C1458810nxM c1458810nxM = this.LIZIZ;
        c1458810nxM.getClass();
        C1458900nxV c1458900nxV = c1458810nxM.d;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1458900nxV.g, new BallTouchListener(stateMachine, c1458900nxV));
        C1458820nxN c1458820nxN = this.LIZJ;
        c1458820nxN.getClass();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1458820nxN.d.g.P1(), new RoomStateTouchListener(stateMachine, c1458820nxN.d, c1458820nxN.e));
        FullExpandedView fullExpandedView = this.LIZLLL;
        fullExpandedView.getClass();
        fullExpandedView.D = new FullPanelTouchListener(stateMachine, fullExpandedView.d);
    }

    public final void LJIIJ(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LJ = position;
        this.LIZIZ.LIZIZ();
        this.LIZLLL.LJIIJ();
        this.LIZJ.LJI(position);
        this.LIZJ.LJFF();
        LIZIZ(position, ViewSize.LJII);
    }

    public final void LJIIL(AbstractC1456330ntM message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1458810nxM c1458810nxM = this.LIZIZ;
        c1458810nxM.getClass();
        if (message.LJFF().getLevel() >= 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showSpecialMessage source low level ");
            sb.append(message.LJFF());
            FloatWindowDebugLog.LIZIZ("SnappedView", StringBuilderCache.release(sb));
        } else {
            MessageController messageControllerLIZ = c1458810nxM.LIZ();
            if (messageControllerLIZ != null) {
                messageControllerLIZ.LJIIIIZZ(message);
            }
        }
        C1458820nxN c1458820nxN = this.LIZJ;
        c1458820nxN.getClass();
        MessageController messageControllerLIZJ = c1458820nxN.LIZJ();
        if (messageControllerLIZJ != null) {
            messageControllerLIZJ.LJIIIIZZ(message);
        }
        this.LIZLLL.LJIILLIIL(message);
    }

    public final void LJFF(MessageSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1458810nxM c1458810nxM = this.LIZIZ;
        c1458810nxM.getClass();
        MessageController messageControllerLIZ = c1458810nxM.LIZ();
        if (messageControllerLIZ != null) {
            messageControllerLIZ.LJ(source);
        }
        C1458820nxN c1458820nxN = this.LIZJ;
        c1458820nxN.getClass();
        MessageController messageControllerLIZJ = c1458820nxN.LIZJ();
        if (messageControllerLIZJ != null) {
            messageControllerLIZJ.LJ(source);
        }
        final FullExpandedView fullExpandedView = this.LIZLLL;
        fullExpandedView.getClass();
        AbstractC1456330ntM abstractC1456330ntM = fullExpandedView.u;
        if (abstractC1456330ntM != null && source == abstractC1456330ntM.LJFF()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" hideSpecialMessage ");
            sb.append(source);
            FloatWindowDebugLog.LIZIZ("FullExpandedView", StringBuilderCache.release(sb));
            fullExpandedView.u = null;
            FrameLayout frameLayoutLJIIIIZZ = fullExpandedView.LJIIIIZZ();
            if (frameLayoutLJIIIIZZ != null) {
                frameLayoutLJIIIIZZ.setClickable(false);
            }
            if (fullExpandedView.LJIIIZ()) {
                FrameLayout frameLayoutLJIIIIZZ2 = fullExpandedView.LJIIIIZZ();
                Intrinsics.checkNotNullExpressionValue(frameLayoutLJIIIIZZ2, "<get-specialMessageLayout>(...)");
                for (View view : UtilityKotlinExtentionsKt.LJII(frameLayoutLJIIIIZZ2)) {
                    if (view.getVisibility() == 0) {
                        if (view != null) {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                            objectAnimatorOfFloat.setDuration(800L);
                            Intrinsics.checkNotNull(objectAnimatorOfFloat);
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0ac4
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationStart(animation);
                                    FrameLayout frameLayoutLJIIIIZZ3 = fullExpandedView.LJIIIIZZ();
                                    if (frameLayoutLJIIIIZZ3 != null) {
                                        frameLayoutLJIIIIZZ3.setVisibility(8);
                                    }
                                    FrameLayout frameLayoutLJIIIIZZ4 = fullExpandedView.LJIIIIZZ();
                                    if (frameLayoutLJIIIIZZ4 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLJIIIIZZ4);
                                    }
                                }
                            });
                            objectAnimatorOfFloat.start();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public final void LJIILIIL(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LJFF.g, iArr);
        C1458830nxO.LJIILIIL(iArr[0], this.LIZ);
        ViewSize viewSize = ViewSize.LJFF;
        this.LIZIZ.LIZLLL(new C1458720nxD((int) (C1458830nxO.LJIIJ(this.LIZ) - viewSize.LIZIZ()), position.LIZIZ));
        C1458810nxM c1458810nxM = this.LIZIZ;
        c1458810nxM.getClass();
        c1458810nxM.LJ(viewSize);
        c1458810nxM.d.g.setVisibility(0);
        C1458720nxD c1458720nxD = this.LIZIZ.d.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSnapAnimator ");
        sb.append(this.LIZ);
        sb.append(" snapX: ");
        sb.append(C1458830nxO.LJIIJJI(this.LIZ));
        sb.append(" y:");
        sb.append(position.LIZIZ);
        sb.append(" fixwindow x ");
        sb.append(iArr[0]);
        FloatWindowDebugLog.LIZIZ("FloatPivotView", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("上报移动前 fixwindow x :");
        sb2.append(iArr[0]);
        sb2.append(",getSnapX: ");
        sb2.append(C1458830nxO.LJIIJJI(this.LIZ));
        sb2.append(" getMinScreenX ");
        sb2.append(C1458830nxO.LJIIJ(this.LIZ));
        sb2.append(" MARGIN_SNAP_DISTANCE:");
        sb2.append(C1458830nxO.LJ);
        FloatWindowTrace.LJII(0, "game_float_window_window_safe_border", StringBuilderCache.release(sb2));
        C952503hA.LIZIZ(c1458720nxD.LIZ, C1458830nxO.LJIIJJI(this.LIZ), c1458720nxD.LIZIZ, new ALambdaS914S0100000_30(this, 60), new ALambdaS861S0100000_30(this, 43)).start();
    }

    public final void LJIIIZ(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZIZ.LIZIZ();
        this.LIZJ.LJI(position);
        this.LIZLLL.LJIJ(position);
        this.LJ = position;
        if (FloatWindowSetting.LJI()) {
            final C1458820nxN halfExpandedView = this.LIZJ;
            final FullExpandedView fullExpandedView = this.LIZLLL;
            Intrinsics.checkNotNullParameter(halfExpandedView, "halfExpandedView");
            Intrinsics.checkNotNullParameter(fullExpandedView, "fullExpandedView");
            ViewSize viewSize = ViewSize.LJII;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(viewSize.LIZ * 1.0f, 30.0f);
            valueAnimatorOfFloat.setDuration(160L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS214S0100000_30(halfExpandedView, 2));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0nxK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    halfExpandedView.LIZLLL();
                    View view = (View) fullExpandedView.i.getValue();
                    Intrinsics.checkNotNullExpressionValue(view, "<get-ballBackgroundView>(...)");
                    view.setAlpha(1 - (fullExpandedView.LIZJ() / 100));
                    View view2 = (View) fullExpandedView.i.getValue();
                    Intrinsics.checkNotNullExpressionValue(view2, "<get-ballBackgroundView>(...)");
                    view2.setVisibility(0);
                }
            });
            Animator animatorLIZ = new C952603hB((viewSize.LIZ * 1.0f) / C1458690nxA.LIZ().LIZ, 1.0f, (viewSize.LIZIZ * 1.0f) / C1458690nxA.LIZ().LIZIZ, 1.0f, 2.0f, 1.0f, new ALambdaS1015S0100000_30(fullExpandedView, 1)).LIZ();
            animatorLIZ.setDuration(250L);
            animatorLIZ.setStartDelay(60L);
            TimonTransmit.android_animation_Animator_addListener(animatorLIZ, new AnimatorListenerAdapter() { // from class: X.0nx9
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    View view = (View) fullExpandedView.i.getValue();
                    Intrinsics.checkNotNullExpressionValue(view, "<get-ballBackgroundView>(...)");
                    view.setVisibility(4);
                    fullExpandedView.LIZ().setAlpha(0.0f);
                    fullExpandedView.LIZIZ().setVisibility(8);
                    fullExpandedView.LIZLLL().setVisibility(0);
                    fullExpandedView.LJIIZILJ().setVisibility(0);
                }
            });
            float fLIZJ = fullExpandedView.LIZJ() + (((100.0f - fullExpandedView.LIZJ()) / 340) * 160.0f);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(100.0f, fLIZJ);
            valueAnimatorOfFloat2.setDuration(180L);
            valueAnimatorOfFloat2.setStartDelay(60L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS214S0100000_30(fullExpandedView, 3));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(fLIZJ, fullExpandedView.LIZJ());
            valueAnimatorOfFloat3.setDuration(160L);
            valueAnimatorOfFloat3.setStartDelay(240L);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS214S0100000_30(fullExpandedView, 4));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.0nxH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    fullExpandedView.LJIIL();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    fullExpandedView.LIZIZ().setVisibility(0);
                    fullExpandedView.LIZ().setVisibility(0);
                    fullExpandedView.LJIIZILJ().setVisibility(8);
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, animatorLIZ, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
            C902903Ya.LIZ(animatorSet, new ALambdaS914S0100000_30(this, 58));
            this.LJI.Zk1().setValue(Boolean.TRUE);
            animatorSet.start();
        } else {
            final C1458820nxN halfExpandedView2 = this.LIZJ;
            final FullExpandedView fullExpandedView2 = this.LIZLLL;
            Intrinsics.checkNotNullParameter(halfExpandedView2, "halfExpandedView");
            Intrinsics.checkNotNullParameter(fullExpandedView2, "fullExpandedView");
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS214S0100000_30(halfExpandedView2, 0));
            valueAnimatorOfFloat4.setDuration(100L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0nxG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ViewSize viewSize2 = ViewSize.LJII;
                    fullExpandedView2.LJIJI(viewSize2);
                    fullExpandedView2.LIZIZ().setVisibility(8);
                    fullExpandedView2.LIZ().setVisibility(8);
                    fullExpandedView2.LIZLLL().setVisibility(0);
                    fullExpandedView2.LJIIZILJ().setVisibility(0);
                    fullExpandedView2.LJIIZILJ().setAlpha(1.0f);
                    C952503hA.LJ(viewSize2.LIZIZ(), viewSize2.LIZ(), fullExpandedView2.LJIIZILJ());
                }
            });
            ViewSize viewSize2 = ViewSize.LJII;
            Animator animatorLIZ2 = new C952603hB((viewSize2.LIZ * 1.0f) / C1458690nxA.LIZ().LIZ, 1.0f, (viewSize2.LIZIZ * 1.0f) / C1458690nxA.LIZ().LIZIZ, 1.0f, 2.0f, 1.0f, new ALambdaS1015S0100000_30(fullExpandedView2, 0)).LIZ();
            animatorLIZ2.setDuration(100L);
            TimonTransmit.android_animation_Animator_addListener(animatorLIZ2, new AnimatorListenerAdapter() { // from class: X.0nxJ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    fullExpandedView2.LIZIZ().setAlpha(0.0f);
                    fullExpandedView2.LIZ().setAlpha(0.0f);
                    fullExpandedView2.LIZIZ().setVisibility(0);
                    fullExpandedView2.LIZ().setVisibility(0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    halfExpandedView2.LIZLLL();
                }
            });
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat5.setDuration(100L);
            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS214S0100000_30(fullExpandedView2, 1));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat5, new AnimatorListenerAdapter() { // from class: X.0nxI
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    fullExpandedView2.LJIIZILJ().setVisibility(8);
                    fullExpandedView2.LJIIL();
                }
            });
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playSequentially(valueAnimatorOfFloat4, animatorLIZ2, valueAnimatorOfFloat5);
            animatorSet2.start();
        }
        LIZIZ(position, C1458690nxA.LIZ());
    }

    public final void LJIIJJI(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZIZ.LIZIZ();
        this.LIZJ.LJI(position);
        this.LIZLLL.LJIJ(position);
        this.LJ = position;
        if (FloatWindowSetting.LJI()) {
            final C1458820nxN halfExpandedView = this.LIZJ;
            final FullExpandedView fullExpandedView = this.LIZLLL;
            Intrinsics.checkNotNullParameter(halfExpandedView, "halfExpandedView");
            Intrinsics.checkNotNullParameter(fullExpandedView, "fullExpandedView");
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fullExpandedView.LIZJ(), 100.0f);
            valueAnimatorOfFloat.setDuration(160L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS214S0100000_30(fullExpandedView, 7));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0nxY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    fullExpandedView.LJIIJ();
                }
            });
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(28.0f, ViewSize.LJII.LIZ * 1.0f);
            valueAnimatorOfFloat2.setDuration(160L);
            valueAnimatorOfFloat2.setStartDelay(60L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS214S0100000_30(halfExpandedView, 8));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0nxS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    halfExpandedView.LJFF();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    C1458820nxN c1458820nxN = halfExpandedView;
                    c1458820nxN.LJ(c1458820nxN.LIZIZ());
                    halfExpandedView.d.g.setVisibility(0);
                    View view = (View) fullExpandedView.i.getValue();
                    Intrinsics.checkNotNullExpressionValue(view, "<get-ballBackgroundView>(...)");
                    view.setVisibility(4);
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            C902903Ya.LIZ(animatorSet, new ALambdaS914S0100000_30(this, 59));
            this.LJI.Zk1().setValue(Boolean.TRUE);
            animatorSet.start();
            return;
        }
        final C1458820nxN halfExpandedView2 = this.LIZJ;
        final FullExpandedView fullExpandedView2 = this.LIZLLL;
        Intrinsics.checkNotNullParameter(halfExpandedView2, "halfExpandedView");
        Intrinsics.checkNotNullParameter(fullExpandedView2, "fullExpandedView");
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setDuration(100L);
        C952503hA.LIZLLL(C1621630sBy.LIZJ(12.0f), fullExpandedView2.LJIIZILJ());
        View viewLJIIZILJ = fullExpandedView2.LJIIZILJ();
        ViewSize viewSize = ViewSize.LJ;
        C952503hA.LJ(C1458690nxA.LIZ().LIZIZ(), C1458690nxA.LIZ().LIZ(), viewLJIIZILJ);
        fullExpandedView2.LJIIZILJ().setAlpha(0.0f);
        fullExpandedView2.LJIIZILJ().setVisibility(0);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS214S0100000_30(fullExpandedView2, 5));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.04Wz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
            }
        });
        ViewSize viewSize2 = ViewSize.LJII;
        Animator animatorLIZ = new C952603hB(1.0f, (viewSize2.LIZ * 1.0f) / C1458690nxA.LIZ().LIZ, 1.0f, (viewSize2.LIZIZ * 1.0f) / C1458690nxA.LIZ().LIZIZ, 1.0f, 2.0f, new ALambdaS1015S0100000_30(fullExpandedView2, 2)).LIZ();
        animatorLIZ.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(animatorLIZ, new AnimatorListenerAdapter() { // from class: X.04X0
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
            }
        });
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS214S0100000_30(halfExpandedView2, 6));
        valueAnimatorOfFloat4.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0nxR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                halfExpandedView2.LJFF();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                View viewLJIIZILJ2 = fullExpandedView2.LJIIZILJ();
                ViewSize viewSize3 = ViewSize.LJII;
                C952503hA.LJ(viewSize3.LIZIZ(), viewSize3.LIZ(), viewLJIIZILJ2);
                halfExpandedView2.LJII(viewSize3);
                halfExpandedView2.LIZ().setAlpha(0.0f);
                halfExpandedView2.d.g.setAlpha(1.0f);
                halfExpandedView2.d.g.P1().setAlpha(1.0f);
                halfExpandedView2.LIZ().setVisibility(0);
                halfExpandedView2.d.g.P1().setVisibility(0);
                halfExpandedView2.d.g.setVisibility(0);
                fullExpandedView2.LJIIZILJ().setAlpha(0.0f);
                fullExpandedView2.LJIIZILJ().setVisibility(8);
                fullExpandedView2.LJIIJ();
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(valueAnimatorOfFloat3, animatorLIZ, valueAnimatorOfFloat4);
        animatorSet2.start();
    }

    public FloatPivotView(FragmentActivity context, ViewGravity gravity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.LIZ = gravity;
        this.LIZIZ = new C1458810nxM(context, gravity, new ALambdaS914S0100000_30(this, 61));
        this.LIZJ = new C1458820nxN(context, gravity, new ALambdaS914S0100000_30(this, 54));
        this.LIZLLL = new FullExpandedView(context, gravity);
        this.LJ = new C1458720nxD(0, 0);
        this.LJFF = new C1458710nxC(context, gravity);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        this.LJI = (C1457080nuZ) c1627510sLSLJFF;
    }

    public final void LJIILJJIL(C1458720nxD fromPosition, C1458720nxD toPosition) {
        Intrinsics.checkNotNullParameter(fromPosition, "fromPosition");
        Intrinsics.checkNotNullParameter(toPosition, "toPosition");
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 62);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fromPosition.LIZ, toPosition.LIZ);
        valueAnimatorOfFloat.setDuration(C952503hA.LIZ(fromPosition.LIZ, toPosition.LIZ));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(aLambdaS914S0100000_30, fromPosition, 1));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.start();
    }

    public final void LIZIZ(C1458720nxD position, ViewSize targetSize) {
        float f;
        float f2;
        int i = C1458830nxO.LIZ;
        ViewGravity viewGravity = this.LIZ;
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
        float fLIZIZ = position.LIZ + targetSize.LIZIZ();
        float fLJ = fLIZIZ - C1458830nxO.LJ(viewGravity);
        float fLIZ = (position.LIZIZ + targetSize.LIZ()) - C1458830nxO.LJFF();
        if (fLJ > 0.0f) {
            f = position.LIZ - fLJ;
        } else {
            f = position.LIZ;
        }
        if (fLIZ > 0.0f) {
            f2 = position.LIZIZ - fLIZ;
        } else {
            f2 = position.LIZIZ;
        }
        Pair pair = new Pair(Float.valueOf(f), Float.valueOf(f2));
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" x:");
        sb.append(fFloatValue);
        sb.append(" y:");
        sb.append(fFloatValue2);
        FloatWindowDebugLog.LIZIZ("checkSafeBorder", StringBuilderCache.release(sb));
        LJIIIIZZ(new C1458720nxD((int) fFloatValue, (int) fFloatValue2));
    }

    public final void LIZLLL(int i, int i2, int i3) {
        if (FloatWindowSetting.LJI()) {
            C952503hA.LIZJ(i, i2, this.LIZLLL.d.g, new ALambdaS861S0100000_30(this, 38)).start();
        } else {
            C952503hA.LIZIZ(i, i2, i3, new ALambdaS914S0100000_30(this, 55), new ALambdaS861S0100000_30(this, 39)).start();
        }
    }

    public final void LJ(int i, int i2, int i3) {
        if (FloatWindowSetting.LJI()) {
            C952503hA.LIZJ(i, i2, this.LIZJ.d.g, new ALambdaS861S0100000_30(this, 40)).start();
        } else {
            C952503hA.LIZIZ(i, i2, i3, new ALambdaS914S0100000_30(this, 56), new ALambdaS861S0100000_30(this, 41)).start();
        }
    }
}
