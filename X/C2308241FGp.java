package X;

import Y.AObjectS148S0100000_8;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.1FGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308241FGp {
    public static final <S extends InterfaceC374030Eek, A> void LIZ(QStateViewModel<S> qStateViewModel, LifecycleOwner lifecycleOwner, KProperty1<S, ? extends A> prop1, Function1<? super A, Unit> action) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(action, "action");
        C374060Een<S> c374060Een = qStateViewModel.b;
        c374060Een.getClass();
        MutableLiveData mutableLiveData = c374060Een.LIZ.LJI;
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8((KProperty1) prop1, (KProperty1<InterfaceC374030Eek, Object>) 93);
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        C23623097i.LIZ(Transformations.map(mutableLiveData, aLambdaS892S0100000_8)).observe(lifecycleOwner, new AObjectS148S0100000_8(action, 0));
    }
}
