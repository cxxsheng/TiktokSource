package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.GradeBuffInfo;
import com.bytedance.android.live.base.model.user.GradeBuffInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATF {
    public static InterfaceC21248117ym LIZIZ() {
        return GradeBuffInfo__ProtoDecoder.META;
    }

    public static GradeBuffInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GradeBuffInfo gradeBuffInfo = new GradeBuffInfo();
        ((ReflectiveFlexDataNode) gradeBuffInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        GradeBuffInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GradeBuffInfo__ProtoDecoder.meta_buff_level;
        if (dataNode.contains(interfaceC21252217zR)) {
            gradeBuffInfo.buffLevel = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GradeBuffInfo__ProtoDecoder.meta_end_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            gradeBuffInfo.endTime = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GradeBuffInfo__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR3)) {
            gradeBuffInfo.status = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GradeBuffInfo__ProtoDecoder.meta_buff_badge;
        if (dataNode.contains(interfaceC21252217zR4)) {
            gradeBuffInfo.buffBadge = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return gradeBuffInfo;
    }
}
