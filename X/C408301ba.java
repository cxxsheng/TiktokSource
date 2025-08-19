package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C408301ba {
    public static final boolean LIZ(Map<Integer, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Collection<Boolean> collectionValues = map.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }
}
