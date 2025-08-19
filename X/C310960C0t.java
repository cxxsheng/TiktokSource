package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310960C0t {
    public final List<InterfaceC311280C1z> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C310960C0t(List<? extends InterfaceC311280C1z> mIconFilters) {
        Intrinsics.checkNotNullParameter(mIconFilters, "mIconFilters");
        this.LIZ = mIconFilters;
    }

    public final List<C0C1L> LIZ(List<? extends C0C1L> icons) {
        Intrinsics.checkNotNullParameter(icons, "icons");
        ArrayList arrayList = new ArrayList();
        for (C0C1L c0c1l : icons) {
            Iterator<InterfaceC311280C1z> it = this.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!it.next().LIZ(c0c1l)) {
                        break;
                    }
                } else {
                    arrayList.add(c0c1l);
                    break;
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }
}
