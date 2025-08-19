package com.bytedance.android.live.profit.lottery;

import X.C1479960oVT;
import X.C909600ZfX;
import X.InterfaceC1476180oPN;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class Lottery implements InterfaceC1476180oPN {
    public final PublishSubject<C1479960oVT> LIZ;
    public final PublishSubject LIZIZ;
    public final String LIZJ;
    public final StateMachine<LotteryState, LotteryAction, Unit> LIZLLL;

    @Override // X.InterfaceC1476180oPN
    public final PublishSubject LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1476180oPN
    public final LotteryState getState() {
        return this.LIZLLL.LIZIZ();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append('(');
        sb.append(getState());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Lottery(LotteryState initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        PublishSubject<C1479960oVT> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZ = publishSubjectCreate;
        this.LIZIZ = publishSubjectCreate;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Lottery@");
        sb.append(KotlinUtilsKt.LIZLLL(this));
        this.LIZJ = StringBuilderCache.release(sb);
        this.LIZLLL = C909600ZfX.LIZ(new ALambdaS516S0200000_43(initialState, this, 24));
    }

    public final void LIZIZ(LotteryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("to action = ");
        sb.append(action.getClass().getSimpleName());
        LotteryTraceMonitor.LIZIZ("lottery_action_change", StringBuilderCache.release(sb));
        this.LIZLLL.transition(action, null);
    }
}
