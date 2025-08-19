package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230020i0L {
    public final ArrayList<C1B8J> LIZ;
    public final List<C1B8J> LIZIZ;

    public C1230020i0L() {
        ArrayList<C1B8J> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        this.LIZIZ = arrayList;
    }

    public final void LIZ(C1B8J component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ.add(component);
    }

    public final void LIZIZ(C1B8J component, boolean z) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (z) {
            LIZ(component);
        }
    }
}
