package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026690ciO {
    public static String LIZ(String originGrassType, Map map) {
        String str;
        Intrinsics.checkNotNullParameter(originGrassType, "originGrassType");
        if (map != null && (str = (String) map.get(originGrassType)) != null) {
            return str;
        }
        return originGrassType;
    }
}
