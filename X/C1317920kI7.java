package X;

import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0kI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317920kI7 {
    public static Map LIZ() {
        ArrayList arrayList;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1317600kHb.LJJJJIZL.getClass();
        AddictionMaskStructList addictionMaskStructListLIZ = C1317630kHe.LIZ();
        ArrayList arrayList3 = new ArrayList();
        Iterator<C1318000kIF> it = addictionMaskStructListLIZ.iterator();
        while (it.hasNext()) {
            String strLIZ = it.next().LIZ();
            if (strLIZ != null) {
                arrayList3.add(strLIZ);
            }
        }
        linkedHashMap.put("activity", arrayList3);
        C1317600kHb.LJJJJIZL.getClass();
        C1317950kIA c1317950kIALIZJ = C1317630kHe.LIZJ();
        if (c1317950kIALIZJ != null) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(C0G0D.LIZ(c1317950kIALIZJ.LIZ()));
            arrayList4.addAll(C0G0D.LIZ(c1317950kIALIZJ.LIZIZ()));
            AddictionMaskStructList addictionMaskStructListLIZJ = c1317950kIALIZJ.LIZJ();
            ArrayList arrayList5 = null;
            if (addictionMaskStructListLIZJ != null) {
                arrayList = new ArrayList();
                Iterator<C1318000kIF> it2 = addictionMaskStructListLIZJ.iterator();
                while (it2.hasNext()) {
                    String strLIZ2 = it2.next().LIZ();
                    if (strLIZ2 != null) {
                        arrayList.add(strLIZ2);
                    }
                }
            } else {
                arrayList = null;
            }
            linkedHashMap.put("relax_day", C0G0D.LIZ(arrayList));
            AddictionMaskStructList addictionMaskStructListLIZLLL = c1317950kIALIZJ.LIZLLL();
            if (addictionMaskStructListLIZLLL != null) {
                arrayList2 = new ArrayList();
                Iterator<C1318000kIF> it3 = addictionMaskStructListLIZLLL.iterator();
                while (it3.hasNext()) {
                    String strLIZ3 = it3.next().LIZ();
                    if (strLIZ3 != null) {
                        arrayList2.add(strLIZ3);
                    }
                }
            } else {
                arrayList2 = null;
            }
            linkedHashMap.put("relax_night", C0G0D.LIZ(arrayList2));
            ArrayList arrayList6 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                String strLIZ4 = ((C1318000kIF) it4.next()).LIZ();
                if (strLIZ4 != null) {
                    arrayList6.add(strLIZ4);
                }
            }
            linkedHashMap.put("block", arrayList6);
            AddictionMaskStructList addictionMaskStructListLJ = c1317950kIALIZJ.LJ();
            if (addictionMaskStructListLJ != null) {
                arrayList5 = new ArrayList();
                Iterator<C1318000kIF> it5 = addictionMaskStructListLJ.iterator();
                while (it5.hasNext()) {
                    String strLIZ5 = it5.next().LIZ();
                    if (strLIZ5 != null) {
                        arrayList5.add(strLIZ5);
                    }
                }
            }
            linkedHashMap.put("sleep", C0G0D.LIZ(arrayList5));
        }
        return linkedHashMap;
    }
}
