package X;

import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1568505yK {
    public static final LayerDescriptorList LIZIZ(DescriptorList descriptorList) {
        Intrinsics.checkNotNullParameter(descriptorList, "<this>");
        LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
        layerDescriptorList.addAll(descriptorList.LIZJ());
        layerDescriptorList.addAll(descriptorList.LIZIZ());
        return layerDescriptorList;
    }

    public static final LinkedHashMap<LayerType, LayerDescriptorList> LIZ(DescriptorList descriptorList, boolean z) {
        Intrinsics.checkNotNullParameter(descriptorList, "<this>");
        LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
        if (!z) {
            layerDescriptorList.addAll(descriptorList.LIZJ());
        }
        layerDescriptorList.addAll(descriptorList.LJIIIIZZ());
        layerDescriptorList.addAll(descriptorList.LJFF());
        layerDescriptorList.addAll(descriptorList.LJI());
        layerDescriptorList.addAll(descriptorList.LIZLLL());
        LayerDescriptorList layerDescriptorList2 = new LayerDescriptorList();
        if (!z) {
            layerDescriptorList2.addAll(descriptorList.LIZIZ());
        }
        layerDescriptorList2.addAll(descriptorList.LJII());
        layerDescriptorList2.addAll(descriptorList.LJ());
        LinkedHashMap<LayerType, LayerDescriptorList> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(C15821061g.LIZJ, layerDescriptorList);
        linkedHashMap.put(C15821061g.LJ, layerDescriptorList2);
        return linkedHashMap;
    }
}
