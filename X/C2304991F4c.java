package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304991F4c<T> {
    public final List<C1F4J<T>> LIZ = new ArrayList();

    public final void LIZ(C1F4H<? super T> format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format instanceof C1F4J) {
            ((ArrayList) this.LIZ).add(format);
        } else {
            if (format instanceof C1F4M) {
                Iterator<T> it = ((C1F4M) format).LIZ.iterator();
                while (it.hasNext()) {
                    ((ArrayList) this.LIZ).add(it.next());
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
