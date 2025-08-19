package X;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* renamed from: X.13od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class BinderC20166013od extends Binder {
    public final Map<String, List<InterfaceC20165913oc>> a = new HashMap();

    public final void LIZ(String str, InterfaceC20165913oc interfaceC20165913oc) {
        synchronized (this.a) {
            List list = (List) ((HashMap) this.a).computeIfAbsent(str, new Function() { // from class: X.13oe
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return new ArrayList();
                }
            });
            if (list.contains(interfaceC20165913oc)) {
                return;
            }
            list.add(interfaceC20165913oc);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String string = parcel.readString();
            int i3 = parcel.readInt();
            Bundle bundle = parcel.readBundle(BinderC20166013od.class.getClassLoader());
            synchronized (this.a) {
                List list = (List) ((HashMap) this.a).get(string);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC20165913oc) it.next()).LIZ(i3, string, bundle);
                    }
                }
            }
            parcel2.writeNoException();
            return true;
        }
        return super.onTransact(i, parcel, parcel2, i2);
    }
}
