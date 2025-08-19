package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0LXJ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXJ {
    public static final LiveData LIZ(MutableLiveData mutableLiveData, KProperty1 prop1) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        return Transformations.map(mutableLiveData, new ALambdaS897S0100000_13(prop1, (KProperty1<Object, Object>) 24));
    }
}
