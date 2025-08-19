package X;

import com.bytedance.android.live.base.model.user.DressVisitorInfo;
import com.bytedance.android.live.base.model.user.DressVisitorInfo__ProtoDecoder;
import com.bytedance.android.live.base.model.user.VisitorStatistic;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0arz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955760arz {
    public static DressVisitorInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        DressVisitorInfo dressVisitorInfo = new DressVisitorInfo();
        DressVisitorInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DressVisitorInfo__ProtoDecoder.meta_button_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            dressVisitorInfo.buttonStatus = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DressVisitorInfo__ProtoDecoder.meta_statistic;
        if (dataNode.contains(interfaceC21252217zR2)) {
            dressVisitorInfo.visitorStatistic = (VisitorStatistic) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DressVisitorInfo__ProtoDecoder.meta_achievement_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            dressVisitorInfo.achievementType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DressVisitorInfo__ProtoDecoder.meta_jump_schema;
        if (dataNode.contains(interfaceC21252217zR4)) {
            dressVisitorInfo.jumpSchema = (String) dataNode.get(interfaceC21252217zR4);
        }
        return dressVisitorInfo;
    }
}
