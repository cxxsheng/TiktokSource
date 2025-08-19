package X;

import Y.AObjectS4S0410000_1;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.10yG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19461310yG {
    public static void LIZJ(NextLiveData nextLiveData, LifecycleOwner owner, PropertyReference1Impl prop1, Function1 observer) {
        AFLambdaS451S0000000_38 equals = AFLambdaS451S0000000_38.get$arr$(4);
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ(nextLiveData, owner, new ALambdaS897S0100000_13((KProperty1) prop1, (KProperty1<Object, Object>) 175), true, equals, observer);
    }

    public static final void LIZ(NextLiveData nextLiveData, LifecycleOwner owner, Function1 valueSelector, boolean z, Function2 equals, Function1 observer) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(observer, "observer");
        nextLiveData.observe(owner, new AObjectS4S0410000_1(valueSelector, observer, equals, z, 0));
    }
}
