package X;

import X.InterfaceC374080Eep;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.state.CoroutinesStateStore$setupTriggerFlushQueues$1;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0Eeq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374090Eeq<S extends InterfaceC374080Eep> {
    public final CoroutineScope LIZ;
    public final CoroutineContext LIZIZ;
    public final Channel<Function1<S, S>> LIZJ;
    public final Channel<Function1<S, Unit>> LIZLLL;
    public final MutableSharedFlow<S> LJ;
    public volatile S LJFF;
    public final SharedFlow LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C374090Eeq(InterfaceC374080Eep initialState, CoroutineScope scope) {
        EmptyCoroutineContext contextOverride = EmptyCoroutineContext.INSTANCE;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(contextOverride, "contextOverride");
        this.LIZ = scope;
        this.LIZIZ = contextOverride;
        this.LIZJ = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, null, null, 6, null);
        this.LIZLLL = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, null, null, 6, null);
        MutableSharedFlow<S> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
        MutableSharedFlow.tryEmit(initialState);
        this.LJ = MutableSharedFlow;
        this.LJFF = initialState;
        this.LJI = FlowKt.asSharedFlow(MutableSharedFlow);
        BuildersKt__Builders_commonKt.launch$default(scope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(contextOverride), null, new CoroutinesStateStore$setupTriggerFlushQueues$1(this, null), 2, null);
    }
}
