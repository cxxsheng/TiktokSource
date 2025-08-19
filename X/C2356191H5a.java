package X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import rx.exceptions.Exceptions;

/* renamed from: X.1H5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356191H5a implements InterfaceC2356081H4p {
    public Set<InterfaceC2356081H4p> a;
    public volatile boolean b;

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.b;
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() throws Throwable {
        if (!this.b) {
            synchronized (this) {
                if (this.b) {
                    return;
                }
                this.b = true;
                Set<InterfaceC2356081H4p> set = this.a;
                ArrayList arrayList = null;
                this.a = null;
                if (set != null) {
                    Iterator<InterfaceC2356081H4p> it = set.iterator();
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

    public final void LIZIZ(InterfaceC2356081H4p interfaceC2356081H4p) {
        Set<InterfaceC2356081H4p> set;
        if (!this.b) {
            synchronized (this) {
                if (!this.b && (set = this.a) != null) {
                    boolean zRemove = ((HashSet) set).remove(interfaceC2356081H4p);
                    if (zRemove) {
                        interfaceC2356081H4p.unsubscribe();
                    }
                }
            }
        }
    }

    public final void LIZ(InterfaceC2356081H4p interfaceC2356081H4p) {
        if (interfaceC2356081H4p.isUnsubscribed()) {
            return;
        }
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    if (this.a == null) {
                        this.a = new HashSet(4);
                    }
                    this.a.add(interfaceC2356081H4p);
                    return;
                }
            }
        }
        interfaceC2356081H4p.unsubscribe();
    }
}
