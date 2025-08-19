package X;

import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.playerkit.configpickerimpl.data.ConditionConfig;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: X.13Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20045813Or implements InterfaceC777530UVg<List<List<ConditionConfig>>> {
    public C20046313Ow LIZ;
    public List<List<ConditionConfig>> LIZIZ;
    public List<ConditionConfig> LIZJ;

    public final List<List<ConditionConfig>> LIZ() {
        Type type = new TypeToken<List<ConditionConfig>>() { // from class: X.13P0
        }.getType();
        Collection collection = (Collection) C423301e0.LIZ(this.LIZ.LIZ, type);
        Collection collection2 = (Collection) C423301e0.LIZ(this.LIZ.LIZIZ, type);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            arrayList.addAll(collection);
        }
        if (collection2 != null) {
            arrayList.addAll(collection2);
        }
        Collections.sort(arrayList, new Comparator<ConditionConfig>() { // from class: X.13Oy
            @Override // java.util.Comparator
            public final int compare(ConditionConfig conditionConfig, ConditionConfig conditionConfig2) {
                return conditionConfig2.LIZJ() - conditionConfig.LIZJ();
            }
        });
        ArrayList arrayList2 = new ArrayList();
        this.LIZJ = arrayList2;
        arrayList2.addAll(arrayList);
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int size2 = 0;
        while (size2 < size) {
            ArrayList arrayList4 = new ArrayList();
            for (int i = 0; i < size - size2; i++) {
                int i2 = size2 + i;
                arrayList4.add(arrayList.get(i2));
                int i3 = i2 + 1;
                if (i3 >= size || ((ConditionConfig) arrayList.get(i3)).LIZJ() >= ((ConditionConfig) arrayList.get(size2)).LIZJ()) {
                }
            }
            arrayList3.add(arrayList4);
            size2 += arrayList4.size();
        }
        return arrayList3;
    }
}
