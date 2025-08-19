package X;

import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.arch.event.EventFunc$collect$1;
import com.bytedance.android.ec.core.arch.event.EventFunc$observeEvent$1;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.090R, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C090R {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(QStateViewModel stateViewModel, C090S event, boolean z) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(stateViewModel, "stateViewModel");
        Intrinsics.checkNotNullParameter(event, "event");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) stateViewModel.a.getValue();
        String qualifiedName = Reflection.getOrCreateKotlinClass(event.getClass()).getQualifiedName();
        Object c2332908yK = concurrentHashMap.get(qualifiedName);
        if (c2332908yK == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(qualifiedName, (c2332908yK = new C2332908yK(SharedFlowKt.MutableSharedFlow$default(0, 10, null, 4, null))))) != null) {
            c2332908yK = objPutIfAbsent;
        }
        C2332908yK c2332908yK2 = (C2332908yK) c2332908yK;
        if (z) {
            if (c2332908yK2.LIZJ) {
                c2332908yK2.LIZ.tryEmit(event);
                return;
            } else {
                c2332908yK2.LIZLLL = event;
                return;
            }
        }
        c2332908yK2.LIZ.tryEmit(event);
    }

    public static void LIZ(QStateViewModel stateViewModel, boolean z, LifecycleOwner lifecycleOwner, CoroutineContext coroutineContext, KClass eventKClass, Function1 block, int i) {
        Object objPutIfAbsent;
        CoroutineContext dispatcher = coroutineContext;
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            lifecycleOwner2 = null;
        }
        if ((i & 8) != 0) {
            dispatcher = EmptyCoroutineContext.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stateViewModel, "stateViewModel");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(block, "block");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) stateViewModel.a.getValue();
        String qualifiedName = eventKClass.getQualifiedName();
        Object c2332908yK = concurrentHashMap.get(qualifiedName);
        if (c2332908yK == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(qualifiedName, (c2332908yK = new C2332908yK(SharedFlowKt.MutableSharedFlow$default(0, 10, null, 4, null))))) != null) {
            c2332908yK = objPutIfAbsent;
        }
        C2332908yK c2332908yK2 = (C2332908yK) c2332908yK;
        c2332908yK2.LIZJ = true;
        if (z) {
            Intrinsics.checkNotNull(lifecycleOwner2);
            BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycleOwner2.getLifecycle()), null, null, new EventFunc$observeEvent$1(lifecycleOwner2, c2332908yK2, dispatcher, block, null), 3, null);
        } else {
            CoroutineScope coroutineScopeLIZ = C548130LUy.LIZ(stateViewModel);
            Intrinsics.checkNotNull(c2332908yK2);
            BuildersKt__Builders_commonKt.launch$default(coroutineScopeLIZ, dispatcher, null, new EventFunc$collect$1(c2332908yK2, block, null), 2, null);
        }
    }
}
