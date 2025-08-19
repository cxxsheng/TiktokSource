package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588940Mwb implements InterfaceC588980Mwf {
    public final List<InterfaceC588970Mwe> LIZ = new ArrayList();

    @Override // X.InterfaceC588970Mwe
    public final void onDestroy() {
        Iterator<InterfaceC588970Mwe> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        ((ArrayList) this.LIZ).clear();
    }

    @Override // X.InterfaceC588980Mwf
    public final void LIZ(InterfaceC588970Mwe observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.LIZ).add(observer);
    }
}
