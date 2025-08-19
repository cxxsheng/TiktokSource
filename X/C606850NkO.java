package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606850NkO {
    public static C606840NkN LIZ(List sortTypeDtoList, WindowLayoutType layoutType, List list) {
        Boolean boolLIZLLL;
        Intrinsics.checkNotNullParameter(sortTypeDtoList, "sortTypeDtoList");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        C606710NkA c606710NkALIZ = C606700Nk9.LIZ(sortTypeDtoList);
        ArrayList arrayList = null;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C606860NkP dto = (C606860NkP) it.next();
                Intrinsics.checkNotNullParameter(dto, "dto");
                Integer numLIZ = dto.LIZ();
                if (numLIZ != null) {
                    int iIntValue = numLIZ.intValue();
                    String strLIZIZ = dto.LIZIZ();
                    if (strLIZIZ != null && (boolLIZLLL = dto.LIZLLL()) != null) {
                        arrayList.add(new C284780AzB(iIntValue, strLIZIZ, boolLIZLLL.booleanValue(), dto.LIZJ()));
                    }
                }
            }
        }
        return new C606840NkN(c606710NkALIZ, layoutType, arrayList);
    }
}
