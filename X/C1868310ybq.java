package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868310ybq {
    public int LIZ;
    public final HashMap<Object, C1868320ybr> LIZIZ = new HashMap<>();

    public final void LIZ(Object key, Object obj, InterfaceC1870790yfq value, InterfaceC1868330ybs interfaceC1868330ybs) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap<Object, C1868320ybr> map = this.LIZIZ;
        int i = this.LIZ;
        this.LIZ = i + 1;
        map.put(key, new C1868320ybr(key, obj, value, interfaceC1868330ybs, i));
    }
}
