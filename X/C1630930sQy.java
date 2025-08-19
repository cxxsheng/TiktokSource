package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function7;

/* renamed from: X.0sQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630930sQy<T1, T2, T3, T4, T5, T6, T7, R> implements Function<Object[], R> {
    public final Function7<T1, T2, T3, T4, T5, T6, T7, R> a;

    public C1630930sQy(Function7<T1, T2, T3, T4, T5, T6, T7, R> function7) {
        this.a = function7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.functions.Function
    public final Object apply(Object[] objArr) {
        Object[] objArr2 = objArr;
        if (objArr2.length == 7) {
            return this.a.apply(objArr2[0], objArr2[1], objArr2[2], objArr2[3], objArr2[4], objArr2[5], objArr2[6]);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Array of size 7 expected but got ");
        sb.append(objArr2.length);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
