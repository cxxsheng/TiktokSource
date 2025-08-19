package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowViewFactory;
import com.bytedance.android.ec.window.base.dynamicview.provider.CommonViewFactory;
import com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1L, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O1L extends DynamicViewFactory {
    public static final C0O1L LIZIZ = new C0O1L();
    public static final LinkedHashSet<DynamicViewFactory> LIZJ = SetsKt__SetsKt.linkedSetOf(WindowViewFactory.LIZIZ, CommonViewFactory.LIZIZ);

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final Map<String, Function4<String, String, C0O1Z, AbstractC616910O1m, AbstractC616920O1n<?, ?>>> LIZ() {
        LinkedHashSet<DynamicViewFactory> linkedHashSet = LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator<DynamicViewFactory> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ());
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = MapsKt__MapsKt.plus((Map) next, (Map) it2.next());
            }
            return (Map) next;
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final C0O1U LIZJ(String str) {
        Iterator<DynamicViewFactory> it = LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            DynamicViewFactory next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0O1U c0o1uLIZJ = next.LIZJ(str);
            if (c0o1uLIZJ != null) {
                return c0o1uLIZJ;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final boolean LIZLLL(String viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        LinkedHashSet<DynamicViewFactory> linkedHashSet = LIZJ;
        if (!(linkedHashSet instanceof Collection) || !linkedHashSet.isEmpty()) {
            Iterator<DynamicViewFactory> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (it.next().LIZLLL(viewType)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final UIViewGroup<? extends ViewGroup, ?, ?, ?> LIZIZ(String viewType, String scene, String uniqueId, C0O1Z uiParam, JsonObject jsonObject, List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>> children, AbstractC616910O1m abstractC616910O1m) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        Intrinsics.checkNotNullParameter(children, "children");
        Iterator<DynamicViewFactory> it = LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            DynamicViewFactory next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            UIViewGroup<? extends ViewGroup, ?, ?, ?> uIViewGroupLIZIZ = next.LIZIZ(viewType, scene, uniqueId, uiParam, jsonObject, children, abstractC616910O1m);
            if (uIViewGroupLIZIZ != null) {
                return uIViewGroupLIZIZ;
            }
        }
        return null;
    }
}
