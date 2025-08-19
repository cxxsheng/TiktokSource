package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0Bux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307640Bux {
    public static final <T> void LIZIZ(MutableLiveData<T> mutableLiveData, Function1<? super T, ? extends T> reducer) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        T value = mutableLiveData.getValue();
        if (value != null) {
            tInvoke = reducer.invoke(value);
        } else {
            tInvoke = null;
        }
        mutableLiveData.setValue(tInvoke);
    }

    public static final void LIZ(MutableLiveData mutableLiveData, LifecycleOwner lifecycleOwner, KProperty1 prop1, Observer action) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(action, "action");
        LiveData liveDataLIZ = C0LXJ.LIZ(mutableLiveData, prop1);
        Intrinsics.checkNotNullParameter(liveDataLIZ, "<this>");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataLIZ, new C307630Buw(new ALambdaS890S0100000_6(mediatorLiveData, (MediatorLiveData<Boolean>) 581)));
        mediatorLiveData.observe(lifecycleOwner, action);
    }
}
