package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QK9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QK9 implements C0QKE {
    public final ArrayList<C0QKE> a = new ArrayList<>();

    @Override // X.C0QKE
    public final void LJJLIIIJJIZ(C0PH9 room) {
        Intrinsics.checkNotNullParameter(room, "room");
        Iterator<C0QKE> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJJLIIIJJIZ(room);
        }
    }
}
