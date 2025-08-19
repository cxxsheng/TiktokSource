package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869980yeX {
    public int LIZ;
    public final HashMap<Object, C1869970yeW> LIZIZ = new HashMap<>();

    public final void LIZ(Object key, String[] strArr, InterfaceC1870800yfr value, InterfaceC1870030yec interfaceC1870030yec) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap<Object, C1869970yeW> map = this.LIZIZ;
        int i = this.LIZ;
        this.LIZ = i + 1;
        map.put(key, new C1869970yeW(key, strArr, value, interfaceC1870030yec, i));
    }
}
