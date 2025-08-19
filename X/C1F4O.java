package X;

import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.datetime.internal.format.OptionalFormatStructure;
import kotlinx.datetime.internal.format.SignedFormatStructure;

/* renamed from: X.1F4O, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F4O {
    public static final <T> void LIZ(List<C1F4G<T>> list, C1F4H<? super T> c1f4h) {
        if (c1f4h instanceof C1F4P) {
            list.add(((C1F4P) c1f4h).LIZ);
            return;
        }
        if (c1f4h instanceof C1F4M) {
            Iterator<T> it = ((C1F4M) c1f4h).LIZ.iterator();
            while (it.hasNext()) {
                LIZ(list, (C1F4H) it.next());
            }
            return;
        }
        if (c1f4h instanceof C1F46) {
            return;
        }
        if (c1f4h instanceof SignedFormatStructure) {
            LIZ(list, ((SignedFormatStructure) c1f4h).LIZ);
            return;
        }
        if (c1f4h instanceof C1F4N) {
            C1F4N c1f4n = (C1F4N) c1f4h;
            LIZ(list, c1f4n.LIZ);
            Iterator<T> it2 = c1f4n.LIZIZ.iterator();
            while (it2.hasNext()) {
                LIZ(list, (C1F4H) it2.next());
            }
            return;
        }
        if (c1f4h instanceof OptionalFormatStructure) {
            LIZ(list, ((OptionalFormatStructure) c1f4h).LIZIZ);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
