package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;

/* renamed from: X.0sQ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630400sQ7<T1, T2, T3, R> implements Function<Object[], R> {
    public final Function3<T1, T2, T3, R> a;

    public C1630400sQ7(Function3<T1, T2, T3, R> function3) {
        this.a = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.functions.Function
    public final Object apply(Object[] objArr) {
        Object[] objArr2 = objArr;
        if (objArr2.length == 3) {
            return this.a.apply(objArr2[0], objArr2[1], objArr2[2]);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Array of size 3 expected but got ");
        sb.append(objArr2.length);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
