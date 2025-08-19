package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0ITa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471190ITa {
    public static final ConcurrentHashMap<String, InterfaceC471220ITd> LIZ = new ConcurrentHashMap<>();

    public static final InterfaceC471220ITd LIZ(int i, String str, boolean z) {
        if (z) {
            return new C0ITZ(str, i);
        }
        return new C0XHO(str, i);
    }
}
