package X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0AvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282350AvG {
    public static final Map<String, WeakReference<InterfaceC1661570tEO>> LIZ = new LinkedHashMap();

    public static InterfaceC1661570tEO LIZ(String str) {
        Reference reference;
        if (str != null && (reference = (Reference) ((LinkedHashMap) LIZ).get(str)) != null) {
            return (InterfaceC1661570tEO) reference.get();
        }
        return null;
    }
}
