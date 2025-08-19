package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.ProjectDTaskInfo__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2448409br {
    public static InterfaceC21248117ym LIZIZ() {
        return ProjectDTaskInfo__ProtoDecoder.META;
    }

    public static C1941407cH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1941407cH c1941407cH = new C1941407cH();
        ProjectDTaskInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProjectDTaskInfo__ProtoDecoder.meta_award_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1941407cH.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProjectDTaskInfo__ProtoDecoder.meta_left_task_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1941407cH.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProjectDTaskInfo__ProtoDecoder.meta_fallback_context;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1941407cH.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProjectDTaskInfo__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1941407cH.d = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ProjectDTaskInfo__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c1941407cH.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c1941407cH;
    }
}
