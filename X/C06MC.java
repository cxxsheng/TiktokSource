package X;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06MC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06MC {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Object obj, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        boolean z = false;
        for (Object obj2 : linkedHashMap.keySet()) {
            if (z) {
                return obj2;
            }
            if (Intrinsics.areEqual(obj2, obj)) {
                z = true;
            }
        }
        return null;
    }
}
