package com.bytedance.android.live.messagewindow.preview.widget;

import X.AbstractC1625090sHY;
import X.C07YS;
import X.C07YY;
import X.C1408320mdv;
import X.C1408330mdw;
import X.C1623850sFY;
import X.C1623960sFj;
import X.C1624050sFs;
import X.C1624060sFt;
import X.C1624070sFu;
import X.C1624090sFw;
import X.C1624220sG9;
import X.InterfaceC1623860sFZ;
import X.InterfaceC1623900sFd;
import X.InterfaceC1624080sFv;
import X.InterfaceC1625290sHs;
import Y.AUListenerS216S0100000_32;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.messagewindow.framework.context.CardContext;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public abstract class PreviewMsgWinCommonWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC1625290sHs<AbstractC1625090sHY> {
    public final String a = "PreviewMsgWinCommonWidget";
    public final Map<AbstractC1625090sHY, C1624050sFs> b = new ConcurrentHashMap();
    public ViewGroup c;

    public C1624090sFw Jg() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public String LLIZ() {
        return this.a;
    }

    public final CardContext Ig() {
        C1623850sFY c1623850sFY = CardContext.o;
        DataCenter dataCenter = this.dataCenter;
        c1623850sFY.getClass();
        InterfaceC1623860sFZ interfaceC1623860sFZLIZ = C1623850sFY.LIZ(dataCenter);
        if (interfaceC1623860sFZLIZ instanceof CardContext) {
            return (CardContext) interfaceC1623860sFZLIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1625290sHs
    public final void K3() {
        List<AbstractC1625090sHY> list;
        InterfaceC1623900sFd interfaceC1623900sFd;
        Set setKeySet = ((ConcurrentHashMap) this.b).keySet();
        if ((!setKeySet.isEmpty()) && (list = CollectionsKt___CollectionsKt.toList(setKeySet)) != null) {
            for (AbstractC1625090sHY abstractC1625090sHY : list) {
                abstractC1625090sHY.dismiss();
                CardContext cardContextIg = Ig();
                if (cardContextIg != null && (interfaceC1623900sFd = cardContextIg.i) != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder.LIZLLL(LLIZ());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release window, ");
                    sb.append(abstractC1625090sHY.b);
                    cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
                    interfaceC1623900sFd.LIZ(cardAlogParamsBuilder.LIZIZ());
                }
            }
        }
        ((ConcurrentHashMap) this.b).clear();
    }

    @Override // X.InterfaceC1625290sHs
    public final void I8(AbstractC1625090sHY window, Function0 finish) throws Throwable {
        C1624090sFw c1624090sFwJg;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (((ConcurrentHashMap) this.b).get(window) != null) {
            C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_container_loaded");
            InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ != null) {
                interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
            }
            j6(window, true, new ALambdaS863S0100000_32(finish, (Function0<Unit>) 25));
            return;
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null && (c1624090sFwJg = Jg()) != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            c1624090sFwJg.LIZLLL(context, viewGroup, window, new ALambdaS642S0200000_32(this, window, 2));
        }
        if (!window.isShowing()) {
            window.LJFF(ICardLifecycle$State.Showed);
        }
        finish.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1625290sHs
    public final void k0(AbstractC1625090sHY window, Function0 finish) {
        LiveTetris liveTetris;
        LiveTetris liveTetris2;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(finish, "finish");
        C1624050sFs c1624050sFs = (C1624050sFs) ((ConcurrentHashMap) this.b).get(window);
        if (c1624050sFs != null) {
            WidgetElement widgetElement = c1624050sFs.LIZIZ;
            if (widgetElement != null) {
                View view = c1624050sFs.LIZ;
                if (view != null) {
                    view.clearAnimation();
                }
                if (C1408330mdw.LIZ.getValue().booleanValue()) {
                    if (widgetElement.isWidgetInitialized()) {
                        if ((this instanceof LiveTetris) && (liveTetris2 = (LiveTetris) this) != null) {
                            liveTetris2.LJJJ(widgetElement);
                        }
                    } else {
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ != null) {
                            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_msgwindow_unloadwindow_fail");
                            c1624220sG9.LIZJ(TuplesKt.to("card_id", window.b));
                            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
                        }
                        if (C1408320mdv.LIZ.getValue().booleanValue()) {
                            finish.invoke();
                            return;
                        }
                    }
                } else if ((this instanceof LiveTetris) && (liveTetris = (LiveTetris) this) != null) {
                    liveTetris.LJJJ(widgetElement);
                }
            } else {
                View view2 = c1624050sFs.LIZ;
                if (view2 != null) {
                    view2.clearAnimation();
                    ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view2);
                    if (viewGroupLJIILLIIL != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, view2);
                    }
                }
            }
        }
        ((ConcurrentHashMap) this.b).remove(window);
        if (window.isShowing() || (window.LJJIII() && window.LJ() == ICardLifecycle$State.Stored)) {
            window.LJFF(ICardLifecycle$State.Hidden);
        }
        window.LJFF(ICardLifecycle$State.Destroyed);
        finish.invoke();
    }

    @Override // X.InterfaceC1625290sHs
    /* renamed from: Kg, reason: merged with bridge method [inline-methods] */
    public final void j6(AbstractC1625090sHY window, boolean z, Function0<Unit> finish) {
        View view;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(finish, "finish");
        C1624050sFs c1624050sFs = (C1624050sFs) ((ConcurrentHashMap) this.b).get(window);
        if (c1624050sFs != null && (view = c1624050sFs.LIZ) != null) {
            view.clearAnimation();
            UtilityKotlinExtentionsKt.LJJIFFI(view, z);
            if (z) {
                if (!window.isShowing()) {
                    window.LJFF(ICardLifecycle$State.Showed);
                }
            } else if (window.isShowing()) {
                window.LJFF(ICardLifecycle$State.Hidden);
            }
        }
        finish.invoke();
    }

    @Override // X.InterfaceC1625290sHs
    public final void k6(AbstractC1625090sHY window, CardConstraint constraint, Function0 finish) {
        View view;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        Intrinsics.checkNotNullParameter(finish, "finish");
        C1624050sFs c1624050sFs = (C1624050sFs) ((ConcurrentHashMap) this.b).get(window);
        if (c1624050sFs != null && (view = c1624050sFs.LIZ) != null && Jg() != null) {
            C1624090sFw.LIZJ(view, constraint);
        }
        finish.invoke();
    }

    @Override // X.InterfaceC1625290sHs
    public final void r5(AbstractC1625090sHY window, InterfaceC1624080sFv interfaceC1624080sFv, boolean z, Function1 listener) {
        boolean z2;
        View view;
        boolean z3;
        Animator animatorLIZIZ;
        ValueAnimator valueAnimator;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final C1624060sFt innerListenerRef = C1624070sFu.LIZ(new ALambdaS916S0100000_32(C1624070sFu.LIZ(listener), 57));
        if (!z && !window.isShowing()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Intrinsics.checkNotNullParameter(innerListenerRef, "innerListenerRef");
            Function0<Unit> function0 = innerListenerRef.LIZ;
            if (function0 != null) {
                function0.invoke();
            }
            Function0<Unit> function02 = innerListenerRef.LIZIZ;
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        C1624050sFs c1624050sFs = (C1624050sFs) ((ConcurrentHashMap) this.b).get(window);
        if (c1624050sFs != null && (view = c1624050sFs.LIZ) != null && interfaceC1624080sFv != null) {
            if (interfaceC1624080sFv.LIZJ(view, z, innerListenerRef) || !true) {
                return;
            }
            if (interfaceC1624080sFv != null) {
                if (z) {
                    animatorLIZIZ = interfaceC1624080sFv.LIZ(view);
                } else {
                    animatorLIZIZ = interfaceC1624080sFv.LIZIZ(view);
                }
                if (animatorLIZIZ != null) {
                    view.clearAnimation();
                    animatorLIZIZ.setTarget(view);
                    animatorLIZIZ.removeAllListeners();
                    TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ, new Animator.AnimatorListener() { // from class: X.0sFq
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Function0<Unit> function03 = innerListenerRef.LIZJ;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Function0<Unit> function03 = innerListenerRef.LIZIZ;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Function0<Unit> function03 = innerListenerRef.LIZLLL;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Function0<Unit> function03 = innerListenerRef.LIZ;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    });
                    if ((animatorLIZIZ instanceof ValueAnimator) && (valueAnimator = (ValueAnimator) animatorLIZIZ) != null) {
                        valueAnimator.addUpdateListener(new AUListenerS216S0100000_32(innerListenerRef, 1));
                    }
                    animatorLIZIZ.start();
                    return;
                }
            }
            if (!z3) {
                return;
            }
        }
        Intrinsics.checkNotNullParameter(innerListenerRef, "innerListenerRef");
        Function0<Unit> function03 = innerListenerRef.LIZ;
        if (function03 != null) {
            function03.invoke();
        }
        Function0<Unit> function04 = innerListenerRef.LIZIZ;
        if (function04 == null) {
            return;
        }
        function04.invoke();
    }
}
