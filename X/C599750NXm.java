package X;

import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicModule;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeActivityResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599750NXm {
    public static C599670NXe LIZ(ECStoreHomeActivityResponse response) {
        ArrayList arrayList;
        C599810NXs c599810NXs;
        List<C599660NXd> components;
        Intrinsics.checkNotNullParameter(response, "response");
        C599670NXe c599670NXe = new C599670NXe();
        ECStoreDynamicModule dynamicModule = response.getDynamicModule();
        C599820NXt c599820NXt = null;
        if (dynamicModule != null && (components = dynamicModule.getComponents()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(components, 10));
            Iterator<T> it = components.iterator();
            while (it.hasNext()) {
                arrayList.add(C599640NXb.LIZ((C599660NXd) it.next()));
            }
        } else {
            arrayList = null;
        }
        c599670NXe.LIZ = arrayList;
        c599670NXe.LIZIZ = response.getExtraSchema();
        c599670NXe.LIZJ = response.getFloatSchema();
        List<C599780NXp> marqueeBubble = response.getMarqueeBubble();
        if (marqueeBubble == null) {
            c599810NXs = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (C599780NXp c599780NXp : marqueeBubble) {
                arrayList2.add(new C599790NXq(c599780NXp.LIZJ(), c599780NXp.LIZLLL(), c599780NXp.LIZ(), c599780NXp.LIZIZ()));
            }
            c599810NXs = new C599810NXs(arrayList2);
        }
        c599670NXe.LIZLLL = c599810NXs;
        List<C599760NXn> multiMarqueeBubble = response.getMultiMarqueeBubble();
        if (multiMarqueeBubble != null) {
            ArrayList arrayList3 = new ArrayList();
            for (C599760NXn c599760NXn : multiMarqueeBubble) {
                arrayList3.add(new C599770NXo(c599760NXn.LIZJ(), c599760NXn.LIZLLL(), c599760NXn.LIZ(), c599760NXn.LIZIZ()));
            }
            c599820NXt = new C599820NXt(arrayList3);
        }
        c599670NXe.LJ = c599820NXt;
        c599670NXe.LJFF = response.getBlock();
        return c599670NXe;
    }
}
