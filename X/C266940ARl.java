package X;

import com.bytedance.android.livesdk.gift.model.GameGiftItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266940ARl {
    public static C266950ARm LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266950ARm c266950ARm = new C266950ARm();
        GameGiftItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameGiftItem__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266950ARm.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameGiftItem__ProtoDecoder.meta_rank_list_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266950ARm.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c266950ARm;
    }
}
