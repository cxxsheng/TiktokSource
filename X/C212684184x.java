package X;

import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import java.util.ArrayDeque;
import java.util.Collection;

/* renamed from: X.184x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212684184x {
    public static <E> ArrayDeque<E> LIZ(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return new ArrayDeque<>((Collection) iterable);
        }
        ArrayDeque<E> arrayDeque = new ArrayDeque<>();
        Preconditions.checkNotNull(iterable);
        Iterators.LIZ(arrayDeque, iterable.iterator());
        return arrayDeque;
    }
}
