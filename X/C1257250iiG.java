package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("AppLogLargeObjectOptAB")
/* renamed from: X.0iiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257250iiG {

    @Group(isDefault = true, value = "默认")
    public static final C1257270iiI LIZ = new C1257270iiI();
    public static volatile C1257270iiI LIZIZ = null;

    public static int LIZ(String str) {
        if (LIZIZ == null || LIZIZ.LIZJ == null || !LIZIZ.LIZJ.containsKey(str)) {
            return -1;
        }
        return LIZIZ.LIZJ.get(str).intValue();
    }
}
