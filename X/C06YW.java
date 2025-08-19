package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06YW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06YW {
    public static final void LIZ(List<C06YQ> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<C06YQ> it = list.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }
}
