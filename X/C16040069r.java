package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16040069r {
    public final C16042069t LIZ;
    public final C15981067k LIZIZ;
    public final C16041069s LIZJ;
    public final Map<Class<InterfaceC16039069q<LayerContext>>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>> LIZLLL;
    public final C16038069p LJ;
    public final LayerContext LJFF;
    public final InterfaceC16043069u LJI;

    /* JADX WARN: Type inference failed for: r1v0, types: [T extends com.bytedance.android.live.core.tetris.layer.LayerContext, com.bytedance.android.live.core.tetris.layer.LayerContext, java.lang.Object] */
    public C16040069r(C069J config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = new C16042069t(config);
        this.LIZIZ = new C15981067k(config);
        this.LIZJ = new C16041069s(config);
        this.LJFF = config.LIZIZ;
        this.LJI = config.LJIIIIZZ;
        Map<Class<InterfaceC16039069q<LayerContext>>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>> mapEmptyMap = config.LJI.LIZIZ.LJI;
        if (mapEmptyMap != null && (!mapEmptyMap.isEmpty())) {
            Iterator<Map.Entry<Class<InterfaceC16039069q<LayerContext>>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>>> it = mapEmptyMap.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext> value = it.next().getValue();
                ?? r1 = config.LIZIZ;
                value.getClass();
                Intrinsics.checkNotNullParameter(r1, "<set-?>");
                value.LIZ = r1;
            }
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.LIZLLL = mapEmptyMap;
        this.LJ = mapEmptyMap.isEmpty() ^ true ? new C16038069p(config, mapEmptyMap) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LayerDescriptorList LIZ(LayerDescriptorList descriptorList) {
        Pair<InterfaceC16039069q<LayerContext>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>> pairLIZ;
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<LayerDescriptor<? extends LayerContext>> it = descriptorList.iterator();
        while (it.hasNext()) {
            LayerDescriptor<? extends LayerContext> next = it.next();
            Intrinsics.checkNotNullParameter(next, "<this>");
            ElementType elementTypeLJIILLIIL = next.LJIILLIIL(this.LJFF);
            this.LIZ.getClass();
            if (WidgetService.getInstance().isLayerLoaded(next.getClass().getCanonicalName())) {
                linkedHashMap.put(elementTypeLJIILLIIL, this.LIZ.LIZ);
            } else if (this.LIZIZ.LIZ(next)) {
                linkedHashMap.put(elementTypeLJIILLIIL, this.LIZIZ.LIZLLL);
            } else {
                this.LIZJ.getClass();
                if (!next.innerCanLoad(r0.LIZ)) {
                    linkedHashMap.put(elementTypeLJIILLIIL, this.LIZJ.LIZIZ);
                } else {
                    C16038069p c16038069p = this.LJ;
                    if (c16038069p != 0 && (pairLIZ = c16038069p.LIZ(next)) != null) {
                        linkedHashMap.put(elementTypeLJIILLIIL, this.LJ.LIZIZ);
                        AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext> second = pairLIZ.getSecond();
                        Object arrayList = linkedHashMap2.get(second);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap2.put(second, arrayList);
                        }
                        ((ArrayList) arrayList).add(pairLIZ.getFirst());
                    } else {
                        layerDescriptorList.add(next);
                    }
                }
            }
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            ((AbstractC16046069x) entry.getKey()).LIZ((List) entry.getValue());
        }
        InterfaceC16043069u interfaceC16043069u = this.LJI;
        Intrinsics.checkNotNullParameter(interfaceC16043069u, "<this>");
        if (interfaceC16043069u.supportDebugInfo()) {
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry2.getKey());
                sb.append('-');
                sb.append((String) entry2.getValue());
                arrayList2.add(StringBuilderCache.release(sb));
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(arrayList2), ", ", null, null, 0, null, null, 62, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(interfaceC16043069u.hashCode());
            sb2.append("]filter descriptors, size is ");
            sb2.append(linkedHashMap.size());
            sb2.append(", element is [");
            sb2.append(strJoinToString$default);
            sb2.append(']');
            interfaceC16043069u.log(StringBuilderCache.release(sb2));
        }
        return layerDescriptorList;
    }
}
