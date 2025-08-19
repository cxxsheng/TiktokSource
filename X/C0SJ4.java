package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJ4, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SJ4 {
    public final Map<Class<? extends C0SJM<?, ?>>, C0SJM<?, ?>> LIZ = new LinkedHashMap();

    public final List<C0SJM<?, ?>> LIZ(AbstractC756710TfW strategyGroup) {
        Intrinsics.checkNotNullParameter(strategyGroup, "strategyGroup");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList(((LinkedHashMap) this.LIZ).values());
        ArrayList arrayList = new ArrayList();
        for (Object obj : mutableList) {
            if (strategyGroup.LIZ.contains(Integer.valueOf(((C0SJM) obj).LJFF()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
