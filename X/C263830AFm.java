package X;

import com.bytedance.android.live.base.model.follow.PlaceHolder;
import com.bytedance.android.live.base.model.follow.PlaceHolder__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263830AFm {
    public static InterfaceC21248117ym LIZIZ() {
        return PlaceHolder__ProtoDecoder.META;
    }

    public static PlaceHolder LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PlaceHolder placeHolder = new PlaceHolder();
        PlaceHolder__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PlaceHolder__ProtoDecoder.meta_msg;
        if (dataNode.contains(interfaceC21252217zR)) {
            placeHolder.msg = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PlaceHolder__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            placeHolder.type = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return placeHolder;
    }
}
