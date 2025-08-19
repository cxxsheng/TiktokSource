package com.bytedance.als.ui.state;

import X.C1014570cOq;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveState2<A, B> {
    public final LiveState<A> LIZ;
    public final LiveState<B> LIZIZ;
    public final LiveState<Pair<A, B>> LIZJ;

    public LiveState2(LiveState<A> first, LiveState<B> second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.LIZ = first;
        this.LIZIZ = second;
        C1014570cOq c1014570cOq = new C1014570cOq();
        this.LIZJ = new LiveState<>(new ALambdaS880S0100000_49(this, 9));
        Lifecycle.Event event = Lifecycle.Event.ON_CREATE;
        Intrinsics.checkNotNullParameter(event, "event");
        c1014570cOq.a.handleLifecycleEvent(event);
        Lifecycle.State state = Lifecycle.State.CREATED;
        first.observe(c1014570cOq, state, new ALambdaS933S0100000_49(this, 2));
        second.observe(c1014570cOq, state, new ALambdaS933S0100000_49(this, 3));
    }

    public static void LIZ(LiveState2 liveState2, LifecycleOwner lifecycleOwner, final Function2 callback) {
        Lifecycle.State targetState = Lifecycle.State.STARTED;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        Intrinsics.checkNotNullParameter(callback, "callback");
        liveState2.LIZJ.observe(lifecycleOwner, targetState, new Function1<Pair<Object, Object>, Unit>() { // from class: com.bytedance.als.ui.state.LiveState2$observe$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<Object, Object> pair) {
                Pair<Object, Object> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                callback.invoke(it.getFirst(), it.getSecond());
                return Unit.INSTANCE;
            }
        });
    }
}
