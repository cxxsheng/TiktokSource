package com.bytedance.android.live.profit.redpacket;

import X.C17SF;
import X.C21074217Sf;
import X.C909600ZfX;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RedPacket implements C17SF {
    public final PublishSubject<C21074217Sf> LIZ;
    public final Observable<C21074217Sf> LIZIZ;
    public final String LIZJ;
    public final StateMachine<RedPacketState, RedPacketAction, Unit> LIZLLL;

    @Override // X.C17SF
    public final Observable<C21074217Sf> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C17SF
    public final RedPacketState getState() {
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

    public final void LIZIZ(RedPacketAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZLLL.transition(action, null);
    }

    public RedPacket(RedPacketState initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        PublishSubject<C21074217Sf> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZ = publishSubjectCreate;
        this.LIZIZ = RxUtilKt.LJ(publishSubjectCreate);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacket@");
        sb.append(KotlinUtilsKt.LIZLLL(this));
        this.LIZJ = StringBuilderCache.release(sb);
        this.LIZLLL = C909600ZfX.LIZ(new ALambdaS516S0200000_43(initialState, this, 34));
    }
}
