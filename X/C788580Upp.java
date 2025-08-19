package X;

import com.bytedance.android.anniex.scene.next.base.PredictElementType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Upp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788580Upp implements InterfaceC788570Upo {
    public final ConcurrentMap<String, C788590Upq> LIZ = new ConcurrentHashMap();

    @Override // X.InterfaceC788570Upo
    public final void evaluate(String actualNextSceneId, Map<String, C788600Upr> predictionsMap) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(actualNextSceneId, "actualNextSceneId");
        Intrinsics.checkNotNullParameter(predictionsMap, "predictionsMap");
        for (Map.Entry entry : ((LinkedHashMap) predictionsMap).entrySet()) {
            Object key = entry.getKey();
            C788600Upr c788600Upr = (C788600Upr) entry.getValue();
            if (c788600Upr.LIZ == PredictElementType.SceneId) {
                List<C788450Upc<?>> list = c788600Upr.LIZIZ;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    T t2 = ((C788450Upc) it.next()).LIZIZ;
                    if ((t2 instanceof String) && t2 != 0) {
                        arrayList.add(t2);
                    }
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LIZ;
                Object c788590Upq = concurrentHashMap.get(key);
                if (c788590Upq == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(key, (c788590Upq = new C788590Upq(0)))) != null) {
                    c788590Upq = objPutIfAbsent;
                }
                C788590Upq c788590Upq2 = (C788590Upq) c788590Upq;
                c788590Upq2.LIZ++;
                if (!arrayList.isEmpty()) {
                    if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.first((List) arrayList), actualNextSceneId)) {
                        c788590Upq2.LIZIZ++;
                    }
                    if (arrayList.contains(actualNextSceneId)) {
                        c788590Upq2.LIZJ++;
                        C789440UrD c789440UrD = C789440UrD.LIZ;
                        if (((ConcurrentHashMap) C789440UrD.LIZIZ).containsKey(actualNextSceneId)) {
                            c788590Upq2.LIZLLL++;
                        } else {
                            c788590Upq2.LJ++;
                        }
                    }
                }
            }
        }
    }
}
