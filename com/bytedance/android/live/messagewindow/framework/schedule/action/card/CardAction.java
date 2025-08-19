package com.bytedance.android.live.messagewindow.framework.schedule.action.card;

import X.AbstractC1625780sIf;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.messagewindow.framework.schedule.action.AbsAction;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class CardAction extends AbsAction<Integer> {
    public CallbackRunnable _d_p;
    public final CompositeDisposable d;

    public final void LIZ(int i) {
        Integer newState = Integer.valueOf(i);
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.b.LIZJ(newState);
        if (i == 3) {
            this.b.onComplete();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardAction(AbstractC1625780sIf cmd) {
        super(cmd, 1);
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        RxUtilKt.LIZIZ(this.c.subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(27), 36), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(86), 36), new AActionS592S0100000_32(this, 0)), compositeDisposable);
    }
}
