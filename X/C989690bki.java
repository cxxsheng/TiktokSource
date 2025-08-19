package X;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989690bki {
    public final List<C992010boS> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new C992010boS());

    public final void LIZ(InterfaceC992870bpq eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((C992010boS) it.next()).LIZ(eventListener);
        }
    }
}
