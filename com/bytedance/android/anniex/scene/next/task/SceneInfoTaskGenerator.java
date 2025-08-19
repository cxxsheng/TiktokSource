package com.bytedance.android.anniex.scene.next.task;

import X.AbstractC789500UrJ;
import X.C788450Upc;
import X.C789470UrG;
import X.C789590UrS;
import X.InterfaceC788620Upt;
import com.bytedance.android.anniex.scene.data.SceneDbManager;
import com.bytedance.android.anniex.scene.next.base.PredictElementType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SceneInfoTaskGenerator implements InterfaceC788620Upt<List<? extends C788450Upc<String>>, C789590UrS> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(19));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(18));

    @Override // X.InterfaceC788620Upt
    public final List<AbstractC789500UrJ<C789590UrS>> LIZ(PredictElementType elementType, List<? extends C788450Upc<String>> list) {
        List<? extends C788450Upc<String>> value = list;
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList arrayList = new ArrayList();
        SceneDbManager sceneDbManager = (SceneDbManager) this.LIZ.getValue();
        if (sceneDbManager != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C788450Upc) it.next()).LIZIZ);
            }
            Iterator it2 = ((ArrayList) sceneDbManager.LJI(arrayList2)).iterator();
            while (it2.hasNext()) {
                C789590UrS c789590UrS = (C789590UrS) it2.next();
                Iterator it3 = ((List) this.LIZIZ.getValue()).iterator();
                while (it3.hasNext()) {
                    it3.next().getClass();
                    arrayList.add(C789470UrG.LIZ(c789590UrS));
                }
            }
        }
        return arrayList;
    }
}
