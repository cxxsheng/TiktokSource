package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0Ef3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374220Ef3 {
    public static final void LIZJ(QStateViewModel qStateViewModel, LifecycleOwner lifecycleOwner, PropertyReference1Impl prop1, Function2 action) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(action, "action");
        qStateViewModel.b.LIZ(lifecycleOwner, Lifecycle.State.STARTED, prop1, action);
    }

    public static final void LIZ(C933440aHz c933440aHz, LifecycleOwner lifecycleOwner, PropertyReference1Impl prop1, PropertyReference1Impl prop2, Function3 action) {
        Intrinsics.checkNotNullParameter(c933440aHz, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(action, "action");
        c933440aHz.b.LIZIZ(lifecycleOwner, Lifecycle.State.STARTED, prop1, prop2, action);
    }

    public static final void LIZIZ(C933440aHz c933440aHz, LifecycleOwner lifecycleOwner, KProperty1 prop1, KProperty1 prop2, KProperty1 prop3, KProperty1 prop4, KProperty1 prop5, KProperty1 prop6, KProperty1 prop7, Function8 action) {
        Intrinsics.checkNotNullParameter(c933440aHz, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(prop5, "prop5");
        Intrinsics.checkNotNullParameter(prop6, "prop6");
        Intrinsics.checkNotNullParameter(prop7, "prop7");
        Intrinsics.checkNotNullParameter(action, "action");
        C374070Eeo<S> c374070Eeo = c933440aHz.b;
        Lifecycle.State repeatOnLifecycleState = Lifecycle.State.STARTED;
        c374070Eeo.getClass();
        Intrinsics.checkNotNullParameter(repeatOnLifecycleState, "repeatOnLifecycleState");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new StateRepository$observePartOfState$7(lifecycleOwner, repeatOnLifecycleState, c374070Eeo, prop1, prop2, prop3, prop4, prop5, prop6, prop7, action, null), 3, null);
    }
}
