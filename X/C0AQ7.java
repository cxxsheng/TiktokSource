package X;

import com.bytedance.android.ec.model.ECUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0AQ7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQ7 {
    public static C612960NuF LIZ(List list, C086Y c086y) {
        String str;
        C0AQ8 c0aq8;
        String firstUrl;
        String firstUrl2;
        String strLIZ;
        if (list == null || c086y == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C0AQ6 c0aq6 = (C0AQ6) obj;
            ECUrlModel eCUrlModelLIZIZ = c0aq6.LIZIZ();
            if (eCUrlModelLIZIZ != null && (firstUrl2 = eCUrlModelLIZIZ.getFirstUrl()) != null && firstUrl2.length() > 0 && (strLIZ = c0aq6.LIZ()) != null && (!StringsKt__StringsKt.isBlank(strLIZ))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            C0AQ6 c0aq62 = (C0AQ6) it.next();
            String strLIZ2 = c0aq62.LIZ();
            if (strLIZ2 != null) {
                ECUrlModel eCUrlModelLIZIZ2 = c0aq62.LIZIZ();
                if (eCUrlModelLIZIZ2 != null && (firstUrl = eCUrlModelLIZIZ2.getFirstUrl()) != null) {
                    str = firstUrl;
                }
                c0aq8 = new C0AQ8(str, strLIZ2);
            } else {
                c0aq8 = null;
            }
            arrayList2.add(c0aq8);
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        String strLIZ3 = c086y.LIZ();
        if (strLIZ3 != null) {
            str = strLIZ3;
        }
        return new C612960NuF(arrayList2, str, c086y.LIZIZ());
    }
}
