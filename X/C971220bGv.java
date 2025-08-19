package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971220bGv implements InterfaceC971230bGw {
    public final Set<InterfaceC971230bGw> LIZ = new LinkedHashSet();

    @Override // X.InterfaceC971230bGw
    public final void LIZ(C971210bGu newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Iterator<InterfaceC971230bGw> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(newUser);
        }
    }
}
