package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.01YY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YY {
    public static final List<String> LIZ(List<String> list) {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - 1296000;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Long.parseLong((String) obj) > jCurrentTimeMillis) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }
}
