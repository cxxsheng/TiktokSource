package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Function;

/* renamed from: X.0sR0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630950sR0<T1, T2, T3, T4, T5, T6, T7, T8, R> implements Function<Object[], R> {
    @Override // io.reactivex.functions.Function
    public final Object apply(Object[] objArr) {
        Object[] objArr2 = objArr;
        if (objArr2.length != 8) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Array of size 8 expected but got ");
            sb.append(objArr2.length);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw null;
    }
}
