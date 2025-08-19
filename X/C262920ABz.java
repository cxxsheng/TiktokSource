package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.TopicToast;
import com.bytedance.android.livesdkapi.depend.model.live.episode.TopicToast__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262920ABz {
    public static TopicToast LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TopicToast topicToast = new TopicToast();
        TopicToast__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TopicToast__ProtoDecoder.meta_end_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            topicToast.endTime = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TopicToast__ProtoDecoder.meta_toast_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            topicToast.toastId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TopicToast__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            topicToast.content = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TopicToast__ProtoDecoder.meta_start_time;
        if (dataNode.contains(interfaceC21252217zR4)) {
            topicToast.startTime = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TopicToast__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR5)) {
            topicToast.schema = (String) dataNode.get(interfaceC21252217zR5);
        }
        return topicToast;
    }
}
