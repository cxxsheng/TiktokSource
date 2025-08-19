package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.event.EventFunc;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.1B7M, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B7M {
    public static final <I extends InterfaceC23453090u, S extends InterfaceC374080Eep> void LIZJ(QStateViewModel<S> qStateViewModel, I event) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        EventFunc.LIZJ(qStateViewModel, event, false);
    }

    public static final <I extends InterfaceC23453090u, S extends InterfaceC374080Eep> void LIZ(QStateViewModel<S> qStateViewModel, KClass<I> eventKClass, CoroutineDispatcher dispatcher, Function1<? super I, Unit> block) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        EventFunc.LIZIZ(qStateViewModel, false, null, dispatcher, eventKClass, block, 4);
    }

    public static final <I extends InterfaceC23453090u, S extends InterfaceC374080Eep> void LIZIZ(QStateViewModel<S> qStateViewModel, LifecycleOwner lifecycleOwner, KClass<I> eventKClass, Function1<? super I, Unit> block) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(block, "block");
        EventFunc.LIZIZ(qStateViewModel, true, lifecycleOwner, null, eventKClass, block, 8);
    }
}
