package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0WzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845580WzZ {
    public static final ViewModelLazy LIZ(Fragment fragment, KClass viewModelClass, Function0 storeProducer, Function0 function0) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        if (function0 == null) {
            function0 = AFLambdaS318S0000000_20.get$arr$(84);
        }
        return new ViewModelLazy(viewModelClass, storeProducer, function0, 0);
    }
}
