package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545590qDK {
    public final List<InterfaceC1545600qDL> LIZ = new ArrayList();

    public final void LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1545600qDL) it.next()).onEvent(eventName);
        }
    }
}
