package X;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.0Krq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535030Krq<T> {
    public final HashSet<InterfaceC535040Krr<T>> LIZ = new HashSet<>();
    public T LIZIZ;

    public final void onEvent(String str, String str2, T t2) {
        this.LIZIZ = t2;
        Iterator<InterfaceC535040Krr<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onEvent(str, str2, t2);
        }
    }
}
