package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.08lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2255808lt implements InterfaceC2255908lu {
    public final ArrayList<InterfaceC2255908lu> a = new ArrayList<>();

    @Override // X.InterfaceC2255908lu
    public void onReceiveFirstMoveEvent() {
        Iterator<InterfaceC2255908lu> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onReceiveFirstMoveEvent();
        }
    }

    @Override // X.InterfaceC2255908lu
    public void onReceiveUpEvent() {
        Iterator<InterfaceC2255908lu> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onReceiveUpEvent();
        }
    }

    @Override // X.InterfaceC2255908lu
    public final void y70(Integer num, Integer num2) {
        Iterator<InterfaceC2255908lu> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().y70(num, num2);
        }
    }
}
