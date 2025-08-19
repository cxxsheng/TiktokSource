package X;

import java.util.Map;

/* renamed from: X.0gza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191110gza {
    public static C1191120gzb LIZ(Map map) {
        if (map == null) {
            return null;
        }
        String str = (String) map.get("enter_from_second");
        String str2 = (String) map.get("content_type");
        if (str == null || str.length() == 0) {
            return null;
        }
        return new C1191120gzb(str, str2);
    }
}
