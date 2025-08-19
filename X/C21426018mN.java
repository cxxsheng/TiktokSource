package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18mN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21426018mN {
    public static InterfaceC21427718me LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap<String, InterfaceC21427718me> map = C21427318ma.LIZLLL;
        InterfaceC21427718me c21427318ma = map.get(eventName);
        if (c21427318ma == null) {
            c21427318ma = new C21427318ma(eventName);
            map.put(eventName, c21427318ma);
        }
        return c21427318ma;
    }
}
