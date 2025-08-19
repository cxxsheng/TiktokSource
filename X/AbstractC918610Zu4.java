package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0Zu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC918610Zu4 extends AbstractC918570Zu0 {
    public final void LJII(int i, int i2) {
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            InterfaceC918830ZuQ interfaceC918830ZuQ = (InterfaceC918830ZuQ) it.next();
            if (interfaceC918830ZuQ instanceof InterfaceC918840ZuR) {
                ((InterfaceC918840ZuR) interfaceC918830ZuQ).LJIJ();
            }
        }
    }
}
