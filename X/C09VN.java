package X;

import com.bytedance.android.live.effect.sticker.api.model.ListMultiAnchorEffectResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VN {
    public static C09VU LIZ(FlexDataNode dataNode) {
        List<C2424909Vk> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09VU c09vu = new C09VU();
        ListMultiAnchorEffectResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListMultiAnchorEffectResponse__ProtoDecoder.meta_multi_anchor_effects;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c09vu.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c09vu;
        }
        c09vu.LIZ = arrayList;
        return c09vu;
    }
}
