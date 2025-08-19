package X;

import com.bytedance.android.live.effect.sticker.api.model.MultiAnchorEffect__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2424809Vj {
    public static C2424909Vk LIZ(FlexDataNode dataNode) {
        List<Long> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2424909Vk c2424909Vk = new C2424909Vk();
        MultiAnchorEffect__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MultiAnchorEffect__ProtoDecoder.meta_anchor_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2424909Vk.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MultiAnchorEffect__ProtoDecoder.meta_effect_ids;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (c2424909Vk.LIZIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c2424909Vk;
        }
        c2424909Vk.LIZIZ = arrayList;
        return c2424909Vk;
    }
}
