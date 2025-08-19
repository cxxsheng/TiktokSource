package X;

import Y.ACallableS402S0100000_15;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PBC, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PBC {
    public static final <T> T LIZ(Property<AbstractC1443570nYm<T>> property) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        return (T) C1579790r6U.LIZIZ(property.getValue());
    }

    public static final Object LIZIZ(PropertyOwner propertyOwner) {
        Intrinsics.checkNotNullParameter(propertyOwner, "<this>");
        return LIZ(propertyOwner);
    }

    public static final <T> Observable<T> LIZJ(Property<T> property) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Observable<T> observableDefer = Observable.defer(new ACallableS402S0100000_15(property, 1));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        return observableDefer;
    }
}
