package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jsg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C510070Jsg {
    public static final void LIZ(LifecycleOwner owner, MutableLiveData mutableLiveData, Function1 observer) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        mutableLiveData.observe(owner, new C510060Jsf(new ALambdaS896S0100000_12(observer, (Function1<? super Long, Unit>) 589)));
    }
}
