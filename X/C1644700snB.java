package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftComboInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0snB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644700snB {
    public static C1644710snC LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1644710snC c1644710snC = new C1644710snC();
        GiftComboInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftComboInfo__ProtoDecoder.meta_combo_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1644710snC.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GiftComboInfo__ProtoDecoder.meta_combo_effect_img;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1644710snC.LIZIZ = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return c1644710snC;
    }
}
