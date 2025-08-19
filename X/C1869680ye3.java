package X;

import com.bytedance.locallife.tempo2.UpdateSource;
import com.bytedance.locallife.tempo2.basic.UpdateType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ye3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869680ye3 {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list, UpdateSource updateSource) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(updateSource, "updateSource");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1869690ye4 c1869690ye4 = (C1869690ye4) it.next();
            int i = C1869670ye2.LIZ[c1869690ye4.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    String str = "_updateData";
                    if (i != 3 && i != 4) {
                        if (i == 5) {
                            arrayList.add(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(c1869690ye4.LIZIZ, "_updateProps", c1869690ye4.LJFF)));
                            arrayList.add(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(c1869690ye4.LIZIZ, "_updateData", c1869690ye4.LJI)));
                            arrayList.add(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(c1869690ye4.LIZIZ, "onUpdate", c1869690ye4.LIZLLL, c1869690ye4.LJ, Integer.valueOf(updateSource.ordinal()))));
                        }
                    } else {
                        Object[] objArr = new Object[3];
                        objArr[0] = c1869690ye4.LIZIZ;
                        UpdateType updateType = c1869690ye4.LIZ;
                        UpdateType updateType2 = UpdateType.UPDATE_PROPS;
                        if (updateType == updateType2) {
                            str = "_updateProps";
                        }
                        objArr[1] = str;
                        if (updateType == updateType2) {
                            map = c1869690ye4.LJFF;
                        } else {
                            map = c1869690ye4.LJI;
                        }
                        objArr[2] = map;
                        arrayList.add(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(objArr)));
                        arrayList.add(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(c1869690ye4.LIZIZ, "onUpdate", c1869690ye4.LIZLLL, c1869690ye4.LJ, Integer.valueOf(updateSource.ordinal()))));
                    }
                } else {
                    arrayList.add(new C1874110ylC("Tempo", "createComponent", CollectionsKt__CollectionsKt.listOf(c1869690ye4.LIZJ, c1869690ye4.LIZIZ, c1869690ye4.LJFF, c1869690ye4.LJI)));
                    arrayList.add(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c1869690ye4.LIZIZ, "onLoad"})));
                }
            } else {
                arrayList.add(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(c1869690ye4.LIZIZ, "onDestroy")));
                arrayList.add(new C1874110ylC("Tempo", "destroyComponent", CollectionsKt__CollectionsJVMKt.listOf(c1869690ye4.LIZIZ)));
            }
        }
        return arrayList;
    }
}
