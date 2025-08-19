package com.bytedance.android.live.core.utils.functional;

import com.bytedance.android.live.core.utils.functional.Function;
import java.util.Objects;

/* loaded from: classes34.dex */
public interface Function<T, R> {
    <V> Function<T, V> andThen(Function<? super R, ? extends V> function);

    R apply(T t2);

    <V> Function<V, R> compose(Function<? super V, ? extends T> function);

    /* renamed from: com.bytedance.android.live.core.utils.functional.Function$-CC, reason: invalid class name */
    public final /* synthetic */ class CC<T, R> {
        public static Function $default$andThen(final Function function, final Function function2) {
            Objects.requireNonNull(function2);
            return new Function() { // from class: X.061J
                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final /* synthetic */ Function andThen(Function function3) {
                    return Function.CC.$default$andThen(this, function3);
                }

                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final Object apply(Object obj) {
                    return function2.apply(function.apply(obj));
                }

                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final /* synthetic */ Function compose(Function function3) {
                    return Function.CC.$default$compose(this, function3);
                }
            };
        }

        public static Function $default$compose(final Function function, final Function function2) {
            Objects.requireNonNull(function2);
            return new Function() { // from class: X.061I
                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final /* synthetic */ Function andThen(Function function3) {
                    return Function.CC.$default$andThen(this, function3);
                }

                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final Object apply(Object obj) {
                    return function.apply(function2.apply(obj));
                }

                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final /* synthetic */ Function compose(Function function3) {
                    return Function.CC.$default$compose(this, function3);
                }
            };
        }
    }
}
