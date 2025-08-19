package X;

import Y.AComparatorS90S0000000_40;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.playerkit.configpickerimpl.data.ConditionConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.13Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20045913Os {
    public List<String> LIZ;

    public final void LIZIZ(C20046313Ow c20046313Ow) {
        if (this.LIZ == null) {
            this.LIZ = (List) C423301e0.LIZ(c20046313Ow.LJ, new TypeToken<List<String>>() { // from class: X.08B0
            }.getType());
        }
    }

    public final ConditionConfig LIZ(List<ConditionConfig> list) {
        String str;
        List<String> list2 = this.LIZ;
        if (list2 != null && list2.size() != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) list;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ConditionConfig conditionConfig = (ConditionConfig) it.next();
                ArrayList arrayList3 = new ArrayList();
                Map<String, List<String>> mapLIZ = conditionConfig.LIZ();
                Map<String, List<String>> mapLIZLLL = conditionConfig.LIZLLL();
                if (mapLIZ != null) {
                    arrayList3.addAll(mapLIZ.keySet());
                }
                if (mapLIZLLL != null) {
                    arrayList3.addAll(mapLIZLLL.keySet());
                }
                if (arrayList3.size() != 0) {
                    int size = arrayList3.size();
                    char[] cArr = new char[size];
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            int iIndexOf = this.LIZ.indexOf(arrayList3.get(i));
                            if (iIndexOf < 0) {
                                str = null;
                                break;
                            }
                            cArr[i] = (char) (iIndexOf + 48);
                            i++;
                        } else {
                            Arrays.sort(cArr);
                            str = new String(cArr);
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(new C13P1(conditionConfig, str));
                    }
                }
            }
            Collections.sort(arrayList, new AComparatorS90S0000000_40(0));
            if (arrayList.size() == 0) {
                return (ConditionConfig) arrayList2.get(0);
            }
            return ((C13P1) arrayList.get(0)).LIZ;
        }
        return (ConditionConfig) ((ArrayList) list).get(0);
    }
}
