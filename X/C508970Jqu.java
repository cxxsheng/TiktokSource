package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C508970Jqu {
    public static final void LIZ(LifecycleOwner lifecycleOwner, MutableLiveData mutableLiveData, Function1 callback) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        mutableLiveData.observe(lifecycleOwner, new C508960Jqt(new ALambdaS896S0100000_12(callback, (Function1<? super Long, Unit>) 231)));
    }
}
