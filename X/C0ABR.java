package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData_TimeRange__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABR {
    public static CommentSpecialEffectData.TimeRange LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CommentSpecialEffectData.TimeRange timeRange = new CommentSpecialEffectData.TimeRange();
        ((ReflectiveFlexDataNode) timeRange.getDataNode()).setupFieldValueMapFrom(dataNode);
        CommentSpecialEffectData_TimeRange__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommentSpecialEffectData_TimeRange__ProtoDecoder.meta_end_offset;
        if (dataNode.contains(interfaceC21252217zR)) {
            timeRange.endOffset = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommentSpecialEffectData_TimeRange__ProtoDecoder.meta_start_offset;
        if (dataNode.contains(interfaceC21252217zR2)) {
            timeRange.startOffset = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return timeRange;
    }
}
