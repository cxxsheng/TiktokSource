package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NL5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NL5 {
    public final LinkedHashSet<C0NL4> LIZ = new LinkedHashSet<>();

    public final void LIZ(C0NL6<? extends C0NPE> holder, C0NPE vo, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(vo, "vo");
        Iterator<C0NL4> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(holder, vo, i);
        }
    }
}
