package X;

import com.google.common.base.Predicate;
import java.util.List;

/* renamed from: X.185b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212688185b {
    public static <T> void LIZ(List<T> list, Predicate<? super T> predicate, int i, int i2) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i2) {
                break;
            } else if (predicate.apply(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i2--;
            if (i2 >= i) {
                list.remove(i2);
            } else {
                return;
            }
        }
    }
}
