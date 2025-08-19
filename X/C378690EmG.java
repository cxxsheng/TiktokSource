package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0EmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378690EmG {
    public static List LIZ() {
        UCTable.Companion.getClass();
        UCTable[] uCTableArrValues = UCTable.values();
        ArrayList arrayList = new ArrayList();
        for (UCTable uCTable : uCTableArrValues) {
            if (uCTable.isNotDowngrade()) {
                arrayList.add(uCTable);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((UCTable) next).isMultiSync()) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }
}
