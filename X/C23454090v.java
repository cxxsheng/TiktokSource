package X;

import X.C08TW;
import com.ss.android.ugc.aweme.arch.flow.EventFlow$observeEvent$1;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.090v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23454090v<E extends C08TW> {
    public final CoroutineScope LIZ = CoroutineScopeKt.MainScope();
    public final MutableSharedFlow<E> LIZIZ;
    public final SharedFlow<E> LIZJ;

    public C23454090v() {
        MutableSharedFlow<E> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 63, BufferOverflow.SUSPEND);
        this.LIZIZ = MutableSharedFlow;
        this.LIZJ = FlowKt.asSharedFlow(MutableSharedFlow);
    }

    public static Job LIZ(C23454090v c23454090v, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, Function2 action, int i) {
        CoroutineScope scope = coroutineScope;
        CoroutineContext coroutineContext = coroutineDispatcher;
        if ((i & 1) != 0) {
            coroutineContext = null;
        }
        if ((i & 2) != 0) {
            scope = c23454090v.LIZ;
        }
        c23454090v.getClass();
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(action, "action");
        if (coroutineContext == null) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return BuildersKt__Builders_commonKt.launch$default(scope, coroutineContext, null, new EventFlow$observeEvent$1(c23454090v, action, null), 2, null);
    }
}
