package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02M6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02M6 {
    public static C02M8 LIZ(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((C02M5) obj).LIZIZ() != null && (!StringsKt__StringsKt.isBlank(r1.LIZIZ()))) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C02M5 c02m5 = (C02M5) it.next();
            arrayList.add(new C02M7(c02m5.LIZIZ(), String.valueOf(c02m5.LIZ())));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C02M8(arrayList);
    }
}
