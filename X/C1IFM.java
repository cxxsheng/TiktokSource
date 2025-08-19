package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.HeartDiamondInfo;
import com.bytedance.android.live.base.model.user.HeartDiamondInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFM, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFM {
    public static HeartDiamondInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        HeartDiamondInfo heartDiamondInfo = new HeartDiamondInfo();
        HeartDiamondInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HeartDiamondInfo__ProtoDecoder.meta_percent;
        if (dataNode.contains(interfaceC21252217zR)) {
            heartDiamondInfo.heartPercent = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HeartDiamondInfo__ProtoDecoder.meta_heart_diamond_icon;
        if (dataNode.contains(interfaceC21252217zR2)) {
            heartDiamondInfo.heartDiamondIcon = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HeartDiamondInfo__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR3)) {
            heartDiamondInfo.level = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return heartDiamondInfo;
    }
}
