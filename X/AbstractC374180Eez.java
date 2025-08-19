package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$6;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$8;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.0Eez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC374180Eez<Event> extends ViewModel {
    public final CoroutineDispatcher a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();

    public abstract MutableSharedFlow<Event> Yk1();

    public CoroutineDispatcher Zk1() {
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Yk1().resetReplayCache();
    }

    public final void el1(Function0<? extends Event> producer) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        Yk1().tryEmit(producer.invoke());
    }

    public Flow fl1(MutableSharedFlow mutableSharedFlow, boolean z) {
        Intrinsics.checkNotNullParameter(mutableSharedFlow, "<this>");
        if (z) {
            return FlowKt.drop(mutableSharedFlow, 1);
        }
        return mutableSharedFlow;
    }

    public static void al1(C374190Ef0 c374190Ef0, LifecycleOwner lifecycleOwner, KProperty1 prop1, KProperty1 prop2, KProperty1 prop3, KProperty1 prop4, Function5 subscribe) {
        CoroutineDispatcher upstreamDispatcher = c374190Ef0.a;
        Lifecycle.State state = Lifecycle.State.CREATED;
        c374190Ef0.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(upstreamDispatcher, "upstreamDispatcher");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subscribe, "subscribe");
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, new ALambdaS945S0100000_8((Function1) null, (Function1<? super Throwable, Unit>) 22), new BaseEventViewModel$selectSubscribe$8(lifecycleOwner, state, c374190Ef0, false, false, upstreamDispatcher, prop1, prop2, prop3, prop4, subscribe, null), 3);
    }

    public static void cl1(AbstractC374180Eez abstractC374180Eez, LifecycleOwner lifecycleOwner, PropertyReference1Impl prop1, PropertyReference1Impl prop2, boolean z, Function3 subscribe, int i) {
        CoroutineDispatcher upstreamDispatcher;
        Lifecycle.State state;
        boolean z2 = z;
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 16) != 0) {
            upstreamDispatcher = abstractC374180Eez.Zk1();
        } else {
            upstreamDispatcher = null;
        }
        if ((i & 32) != 0) {
            state = Lifecycle.State.CREATED;
        } else {
            state = null;
        }
        abstractC374180Eez.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(upstreamDispatcher, "upstreamDispatcher");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subscribe, "subscribe");
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, new ALambdaS945S0100000_8((Function1) null, (Function1<? super Throwable, Unit>) 20), new BaseEventViewModel$selectSubscribe$4(lifecycleOwner, state, abstractC374180Eez, false, z2, upstreamDispatcher, prop1, prop2, subscribe, null), 3);
    }

    public static void bl1(AbstractC374180Eez abstractC374180Eez, LifecycleOwner lifecycleOwner, PropertyReference1Impl prop1, PropertyReference1Impl prop2, PropertyReference1Impl prop3, Function1 function1, Function4 subscribe, int i) {
        boolean z;
        CoroutineDispatcher upstreamDispatcher;
        Lifecycle.State state;
        Function1 function12 = function1;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 32) != 0) {
            upstreamDispatcher = abstractC374180Eez.Zk1();
        } else {
            upstreamDispatcher = null;
        }
        if ((i & 64) != 0) {
            state = Lifecycle.State.CREATED;
        } else {
            state = null;
        }
        if ((i & 128) != 0) {
            function12 = null;
        }
        abstractC374180Eez.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(upstreamDispatcher, "upstreamDispatcher");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subscribe, "subscribe");
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, new ALambdaS945S0100000_8(function12, (Function1<? super Throwable, Unit>) 21), new BaseEventViewModel$selectSubscribe$6(lifecycleOwner, state, abstractC374180Eez, false, z, upstreamDispatcher, prop1, prop2, prop3, subscribe, null), 3);
    }

    public static void dl1(AbstractC374180Eez abstractC374180Eez, LifecycleOwner lifecycleOwner, PropertyReference1Impl prop, boolean z, boolean z2, Function1 function1, Function2 subscribe, int i) {
        CoroutineDispatcher upstreamDispatcher;
        Lifecycle.State state;
        Function1 function12 = function1;
        boolean z3 = z2;
        boolean z4 = z;
        if ((i & 2) != 0) {
            z4 = true;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            upstreamDispatcher = abstractC374180Eez.Zk1();
        } else {
            upstreamDispatcher = null;
        }
        if ((i & 16) != 0) {
            state = Lifecycle.State.CREATED;
        } else {
            state = null;
        }
        if ((i & 32) != 0) {
            function12 = null;
        }
        abstractC374180Eez.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        Intrinsics.checkNotNullParameter(prop, "prop");
        Intrinsics.checkNotNullParameter(upstreamDispatcher, "upstreamDispatcher");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subscribe, "subscribe");
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, new ALambdaS945S0100000_8(function12, (Function1<? super Throwable, Unit>) 19), new BaseEventViewModel$selectSubscribe$2(lifecycleOwner, state, abstractC374180Eez, z3, z4, upstreamDispatcher, prop, subscribe, null), 3);
    }
}
