package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.DressSuitInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0arx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955740arx {
    public static DressSuitInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        DressSuitInfo dressSuitInfo = new DressSuitInfo();
        DressSuitInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DressSuitInfo__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            dressSuitInfo.name = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DressSuitInfo__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR2)) {
            dressSuitInfo.schema = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DressSuitInfo__ProtoDecoder.meta_badge;
        if (dataNode.contains(interfaceC21252217zR3)) {
            dressSuitInfo.badge = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DressSuitInfo__ProtoDecoder.meta_suit_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            dressSuitInfo.suitId = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = DressSuitInfo__ProtoDecoder.meta_user_suit_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            dressSuitInfo.userSuitId = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = DressSuitInfo__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR6)) {
            dressSuitInfo.scene = ((Integer) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = DressSuitInfo__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR7)) {
            dressSuitInfo.extra = (String) dataNode.get(interfaceC21252217zR7);
        }
        return dressSuitInfo;
    }
}
