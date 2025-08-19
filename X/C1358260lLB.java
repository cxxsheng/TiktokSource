package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0lLB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358260lLB<KEY, INFO> implements InterfaceC1358270lLC<KEY, INFO> {
    public final List<InterfaceC1358270lLC<KEY, INFO>> LIZ = new ArrayList();

    @Override // X.InterfaceC1358270lLC
    public final void LIZ(Long l, Object obj, Object obj2) {
        Iterator<InterfaceC1358270lLC<KEY, INFO>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(l, obj, obj2);
        }
    }

    @Override // X.InterfaceC1358270lLC
    public final void LIZIZ(int i, int i2, KEY key) {
        Iterator<InterfaceC1358270lLC<KEY, INFO>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(i, i2, key);
        }
    }

    @Override // X.InterfaceC1358270lLC
    public final void LIZJ(KEY key, Long l, Exception exc, INFO info) {
        Iterator<InterfaceC1358270lLC<KEY, INFO>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(key, l, exc, info);
        }
    }
}
