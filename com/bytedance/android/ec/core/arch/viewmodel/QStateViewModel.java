package com.bytedance.android.ec.core.arch.viewmodel;

import X.C374050Eem;
import X.C374060Een;
import X.C548130LUy;
import X.InterfaceC374030Eek;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;

/* loaded from: classes47.dex */
public abstract class QStateViewModel<S extends InterfaceC374030Eek> extends QViewModel {
    public final Lazy a;
    public final C374060Een<S> b;
    public final S c;

    public final S Yk1() {
        return this.b.LIZ.LJFF;
    }

    public final void setState(Function1<? super S, ? extends S> producer) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        C374060Een<S> c374060Een = this.b;
        c374060Een.getClass();
        C374050Eem<S> c374050Eem = c374060Een.LIZ;
        c374050Eem.getClass();
        ChannelResult.m3534isSuccessimpl(c374050Eem.LIZJ.mo3514trySendJP2dKIU(producer));
    }

    public final void withState(Function1<? super S, Unit> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C374060Een<S> c374060Een = this.b;
        c374060Een.getClass();
        C374050Eem<S> c374050Eem = c374060Een.LIZ;
        c374050Eem.getClass();
        ChannelResult.m3534isSuccessimpl(c374050Eem.LIZLLL.mo3514trySendJP2dKIU(consumer));
    }

    public QStateViewModel(S initializeState) {
        Intrinsics.checkNotNullParameter(initializeState, "initializeState");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(5));
        C374060Een<S> c374060Een = new C374060Een<>(initializeState, C548130LUy.LIZ(this));
        this.b = c374060Een;
        this.c = c374060Een.LIZ.LJFF;
    }
}
