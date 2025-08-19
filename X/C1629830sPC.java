package X;

import io.reactivex.functions.Function;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: X.0sPC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629830sPC<T> implements Function<List<T>, List<T>> {
    public final Comparator<? super T> a;

    public C1629830sPC(Comparator<? super T> comparator) {
        this.a = comparator;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        List list = (List) obj;
        Collections.sort(list, this.a);
        return list;
    }
}
