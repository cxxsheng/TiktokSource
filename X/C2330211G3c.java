package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.1G3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330211G3c {
    public static final <I extends C090S, S extends InterfaceC374030Eek> void LIZLLL(QStateViewModel<S> qStateViewModel, I event) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        C090R.LIZIZ(qStateViewModel, event, false);
    }

    public static final void LJ(LivePromotionListViewModel livePromotionListViewModel, AbstractC2344901Gjt event) {
        Intrinsics.checkNotNullParameter(livePromotionListViewModel, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        C090R.LIZIZ(livePromotionListViewModel, event, true);
    }

    public static final <I extends C090S, S extends InterfaceC374030Eek> void LIZ(QStateViewModel<S> qStateViewModel, KClass<I> eventKClass, CoroutineDispatcher dispatcher, Function1<? super I, Unit> block) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        C090R.LIZ(qStateViewModel, false, null, dispatcher, eventKClass, block, 4);
    }

    public static final <I extends C090S, S extends InterfaceC374030Eek> void LIZJ(QStateViewModel<S> qStateViewModel, LifecycleOwner lifecycleOwner, KClass<I> eventKClass, Function1<? super I, Unit> block) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(block, "block");
        C090R.LIZ(qStateViewModel, true, lifecycleOwner, null, eventKClass, block, 8);
    }
}
