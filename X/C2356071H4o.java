package X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rx.exceptions.Exceptions;

/* renamed from: X.1H4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356071H4o implements InterfaceC2356081H4p {
    public List<InterfaceC2356081H4p> a;
    public volatile boolean b;

    public C2356071H4o() {
    }

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.b;
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        if (!this.b) {
            synchronized (this) {
                if (this.b) {
                    return;
                }
                this.b = true;
                List<InterfaceC2356081H4p> list = this.a;
                ArrayList arrayList = null;
                this.a = null;
                if (list != null) {
                    Iterator<InterfaceC2356081H4p> it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().unsubscribe();
                        } catch (Throwable th) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(th);
                        }
                    }
                    Exceptions.throwIfAny(arrayList);
                }
            }
        }
    }

    public C2356071H4o(InterfaceC2356081H4p interfaceC2356081H4p) {
        LinkedList linkedList = new LinkedList();
        this.a = linkedList;
        linkedList.add(interfaceC2356081H4p);
    }

    public C2356071H4o(InterfaceC2356081H4p... interfaceC2356081H4pArr) {
        this.a = new LinkedList(Arrays.asList(interfaceC2356081H4pArr));
    }

    public final void LIZ(InterfaceC2356081H4p interfaceC2356081H4p) {
        if (interfaceC2356081H4p.isUnsubscribed()) {
            return;
        }
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    List linkedList = this.a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.a = linkedList;
                    }
                    linkedList.add(interfaceC2356081H4p);
                    return;
                }
            }
        }
        interfaceC2356081H4p.unsubscribe();
    }
}
