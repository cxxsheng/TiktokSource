package com.bytedance.android.live.broadcast.floatview;

import X.AbstractC1457880nvr;
import X.AbstractC1458000nw3;
import X.C0XNL;
import X.C1457720nvb;
import X.C1457790nvi;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import Y.AConsumerS117S0100000_30;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatMessageView;
import com.bytedance.android.live.broadcast.floatview.MessagePriority;
import com.bytedance.android.live.broadcast.floatview.datacontext.BroadcastFloatContext;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.widget.EdgeTransparentView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class BroadcastFloatMessageView extends EdgeTransparentView {
    public AnimatorSet l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5598m;
    public Disposable n;
    public final Lazy o;
    public MessagePriority p;
    public final Lazy q;
    public AbstractC1457880nvr<AbstractC1458000nw3<BaseLiveMessage, C1457790nvi<BaseLiveMessage>>> r;
    public final HashMap<Integer, AbstractC1458000nw3<BaseLiveMessage, C1457790nvi<BaseLiveMessage>>> s;

    private final LayoutInflater getInflater() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LayoutInflater) value;
    }

    private final LinkedHashMap<MessagePriority, LinkedList<C1457790nvi<BaseLiveMessage>>> getMessageMap() {
        return (LinkedHashMap) this.o.getValue();
    }

    private final Pair<MessagePriority, C1457790nvi<BaseLiveMessage>> getNextMessage() {
        LinkedList<C1457790nvi<BaseLiveMessage>> linkedList;
        C1457790nvi<BaseLiveMessage> c1457790nviRemoveFirst;
        for (MessagePriority messagePriority : getMessageMap().keySet()) {
            Intrinsics.checkNotNullExpressionValue(messagePriority, "next(...)");
            MessagePriority messagePriority2 = messagePriority;
            if (getMessageMap().get(messagePriority2) != null && (!r0.isEmpty()) && messagePriority2.getPriority() > this.p.getPriority() && (linkedList = getMessageMap().get(messagePriority2)) != null && (c1457790nviRemoveFirst = linkedList.removeFirst()) != null) {
                return new Pair<>(messagePriority2, c1457790nviRemoveFirst);
            }
        }
        return null;
    }

    public final boolean LIZJ() {
        for (MessagePriority messagePriority : getMessageMap().keySet()) {
            Intrinsics.checkNotNullExpressionValue(messagePriority, "next(...)");
            MessagePriority messagePriority2 = messagePriority;
            if (getMessageMap().get(messagePriority2) != null && (!r0.isEmpty()) && messagePriority2.getPriority() > this.p.getPriority()) {
                return true;
            }
        }
        return false;
    }

    public final void LIZLLL() {
        final AbstractC1458000nw3<BaseLiveMessage, C1457790nvi<BaseLiveMessage>> abstractC1458000nw3LIZIZ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<HashMap<MessagePriority, Integer>> interfaceC1162204ZtEl1;
        HashMap<MessagePriority, Integer> value;
        int iIntValue;
        if (LIZJ()) {
            AnimatorSet animatorSet = this.l;
            if (animatorSet != null && animatorSet.isRunning()) {
                AnimatorSet animatorSet2 = this.l;
                if (animatorSet2 != null) {
                    animatorSet2.end();
                    return;
                }
                return;
            }
            Disposable disposable = this.n;
            if (disposable != null && !disposable.isDisposed()) {
                this.p = MessagePriority.NONE;
                Disposable disposable2 = this.n;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            }
            Pair<MessagePriority, C1457790nvi<BaseLiveMessage>> nextMessage = getNextMessage();
            if (nextMessage == null) {
                return;
            }
            MessagePriority first = nextMessage.getFirst();
            C1457790nvi<BaseLiveMessage> second = nextMessage.getSecond();
            AbstractC1457880nvr<AbstractC1458000nw3<BaseLiveMessage, C1457790nvi<BaseLiveMessage>>> abstractC1457880nvr = this.r;
            if (abstractC1457880nvr != null) {
                if (this.s.containsKey(Integer.valueOf(abstractC1457880nvr.LIZ(second)))) {
                    abstractC1458000nw3LIZIZ = this.s.remove(Integer.valueOf(abstractC1457880nvr.LIZ(second)));
                } else {
                    abstractC1458000nw3LIZIZ = abstractC1457880nvr.LIZIZ(getInflater(), abstractC1457880nvr.LIZ(second), second);
                }
                if (abstractC1458000nw3LIZIZ != null) {
                    if (!abstractC1458000nw3LIZIZ.LIZ(second)) {
                        LIZLLL();
                        return;
                    }
                    AnimatorSet animatorSet3 = this.l;
                    if (animatorSet3 != null && animatorSet3.isRunning()) {
                        return;
                    }
                    Disposable disposable3 = this.n;
                    if (disposable3 != null && !disposable3.isDisposed()) {
                        return;
                    }
                    BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
                    if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtEl1 = broadcastFloatContextLIZ.el1()) != null && (value = interfaceC1162204ZtEl1.getValue()) != null) {
                        Integer num = value.get(first);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        value.put(first, Integer.valueOf(iIntValue + 1));
                    }
                    BroadcastFloatContext broadcastFloatContextLIZ2 = C1457720nvb.LIZ();
                    if (broadcastFloatContextLIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) broadcastFloatContextLIZ2.h.LIZ(broadcastFloatContextLIZ2, BroadcastFloatContext.k[6])) != null) {
                        interfaceC1162304Zu.setValue(first);
                    }
                    this.p = first;
                    View view = abstractC1458000nw3LIZIZ.LIZ;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                        view = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-2, -1));
                    view.setTag(new Pair(second, abstractC1458000nw3LIZIZ));
                    addView(view);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.l = animatorSet4;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", UtilityKotlinExtentionsKt.LJIIIZ(60.0f), 0.0f);
                    objectAnimatorOfFloat.setDuration(250L);
                    objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                    AnimatorSet.Builder builderPlay = animatorSet4.play(objectAnimatorOfFloat);
                    if (getChildCount() >= 2 && builderPlay != null) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getChildAt(getChildCount() - 2), "translationY", 0.0f, -UtilityKotlinExtentionsKt.LJIIIZ(60.0f));
                        objectAnimatorOfFloat2.setDuration(250L);
                        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                        builderPlay.with(objectAnimatorOfFloat2);
                    }
                    AnimatorSet animatorSet5 = this.l;
                    if (animatorSet5 != null) {
                        TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.0nvq
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Disposable disposable4;
                                Pair pair;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                BroadcastFloatMessageView broadcastFloatMessageView = this.a;
                                AbstractC1458000nw3<BaseLiveMessage, C1457790nvi<BaseLiveMessage>> abstractC1458000nw3 = abstractC1458000nw3LIZIZ;
                                while (broadcastFloatMessageView.getChildCount() >= 2) {
                                    Object tag = broadcastFloatMessageView.getChildAt(0).getTag();
                                    if ((tag instanceof Pair) && (pair = (Pair) tag) != null) {
                                        C1457790nvi<BaseLiveMessage> c1457790nvi = (C1457790nvi) pair.getFirst();
                                        Object second2 = pair.getSecond();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(broadcastFloatMessageView, 0);
                                        AbstractC1457880nvr<AbstractC1458000nw3<BaseLiveMessage, C1457790nvi<BaseLiveMessage>>> abstractC1457880nvr2 = broadcastFloatMessageView.r;
                                        if (abstractC1457880nvr2 != null && second2 != null) {
                                            broadcastFloatMessageView.s.put(Integer.valueOf(abstractC1457880nvr2.LIZ(c1457790nvi)), second2);
                                        }
                                    }
                                }
                                Disposable disposable5 = broadcastFloatMessageView.n;
                                if (disposable5 != null && !disposable5.isDisposed() && (disposable4 = broadcastFloatMessageView.n) != null) {
                                    disposable4.dispose();
                                }
                                if (broadcastFloatMessageView.LIZJ()) {
                                    broadcastFloatMessageView.n = Observable.timer(700L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(broadcastFloatMessageView, 142), 91), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(32), 91));
                                    return;
                                }
                                if (abstractC1458000nw3.LIZJ() > 0) {
                                    broadcastFloatMessageView.n = Observable.timer(abstractC1458000nw3.LIZJ(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(broadcastFloatMessageView, 143), 91), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(33), 91));
                                } else {
                                    if (abstractC1458000nw3.LIZJ() != 0) {
                                        return;
                                    }
                                    broadcastFloatMessageView.p = MessagePriority.NONE;
                                    broadcastFloatMessageView.LIZLLL();
                                }
                            }
                        });
                    }
                    AnimatorSet animatorSet6 = this.l;
                    if (animatorSet6 == null) {
                        return;
                    }
                    animatorSet6.start();
                }
            }
        }
    }

    public final void setAdapter(AbstractC1457880nvr<AbstractC1458000nw3<BaseLiveMessage, C1457790nvi<BaseLiveMessage>>> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.r = adapter;
    }

    @Override // com.bytedance.android.livesdk.widget.EdgeTransparentView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.flo2.BroadcastFloatMessageView", "com_bytedance_android_live_broadcast_floatview_BroadcastFloatMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastFloatMessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(131));
        this.p = MessagePriority.NONE;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 138));
        this.s = new HashMap<>();
        LIZ(UtilityKotlinExtentionsKt.LJIIIZ(5), 3);
    }

    public final void LIZIZ(MessagePriority messagePriority, C1457790nvi<BaseLiveMessage> c1457790nvi) {
        int size;
        LinkedList<C1457790nvi<BaseLiveMessage>> linkedList;
        LinkedList<C1457790nvi<BaseLiveMessage>> linkedList2 = getMessageMap().get(messagePriority);
        if (linkedList2 != null) {
            size = linkedList2.size();
        } else {
            size = 0;
        }
        if (size >= new SSettingKey<Integer>() { // from class: X.0nw4
        }.getValue().intValue() && (linkedList = getMessageMap().get(messagePriority)) != null) {
            linkedList.removeFirst();
        }
        LinkedList<C1457790nvi<BaseLiveMessage>> linkedList3 = getMessageMap().get(messagePriority);
        if (linkedList3 != null) {
            linkedList3.add(c1457790nvi);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i == 0) {
            Disposable disposable2 = this.n;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.n) != null) {
                disposable.dispose();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            Collection<LinkedList<C1457790nvi<BaseLiveMessage>>> collectionValues = getMessageMap().values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((LinkedList) it.next()).clear();
            }
            this.s.clear();
            this.p = MessagePriority.NONE;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        int i2;
        if (view != null) {
            if (this.f5598m) {
                i2 = 8388611;
            } else {
                i2 = 8388613;
            }
            LayoutParamExtensionsKt.LJIIIZ(view, i2);
        }
        super.addView(view, i, layoutParams);
    }
}
