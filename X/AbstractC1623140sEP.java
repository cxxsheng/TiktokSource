package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sEP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1623140sEP implements InterfaceC1953607eF<C1888507Lc> {
    public final HashMap<String, C1623350sEk> a = new HashMap<>();

    public final C1623350sEk LIZJ() {
        return this.a.get("ready");
    }

    public final C1623350sEk LJIIL() {
        return this.a.get("showing");
    }

    @Override // X.InterfaceC1953607eF
    public Integer v1(int i) {
        return -1;
    }

    @Override // X.InterfaceC1953607eF
    public final List<C1888507Lc> LIZIZ(String key) {
        List list;
        Intrinsics.checkNotNullParameter(key, "key");
        C1623350sEk c1623350sEk = this.a.get(key);
        if (c1623350sEk == null || (list = c1623350sEk.LIZ) == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // X.InterfaceC1953507eE
    public final void LJJL(String str) {
        Iterator<Map.Entry<String, C1623350sEk>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            C1623350sEk value = it.next().getValue();
            value.getClass();
            value.LIZ.clear();
            value.LIZIZ.clear();
        }
    }

    @Override // X.InterfaceC1953607eF
    public final void LJIIJ(String key, InterfaceC1623380sEn<C1888507Lc> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1623350sEk c1623350sEk = this.a.get(key);
        if (c1623350sEk != null) {
            c1623350sEk.LIZIZ.add(observer);
        }
    }
}
