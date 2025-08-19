package X;

import com.bytedance.android.livesdk.message.model.TaskRewardToastMessage;
import com.bytedance.android.livesdk.message.model.TaskRewardToastMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2429509Xe {
    public static InterfaceC21248117ym LIZIZ() {
        return TaskRewardToastMessage__ProtoDecoder.META;
    }

    public static TaskRewardToastMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TaskRewardToastMessage taskRewardToastMessage = new TaskRewardToastMessage();
        ((ReflectiveFlexDataNode) taskRewardToastMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        TaskRewardToastMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TaskRewardToastMessage__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            taskRewardToastMessage.mTaskRewardStruct = (C09Z8) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TaskRewardToastMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            taskRewardToastMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return taskRewardToastMessage;
    }
}
