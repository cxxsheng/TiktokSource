package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ActionConfig;
import com.bytedance.android.live.base.model.user.ActionConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0avX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957960avX {
    public static ActionConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ActionConfig actionConfig = new ActionConfig();
        ActionConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ActionConfig__ProtoDecoder.meta_action_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            actionConfig.actionType = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ActionConfig__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR2)) {
            actionConfig.action = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ActionConfig__ProtoDecoder.meta_enable;
        if (dataNode.contains(interfaceC21252217zR3)) {
            actionConfig.enable = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ActionConfig__ProtoDecoder.meta_click_text;
        if (dataNode.contains(interfaceC21252217zR4)) {
            actionConfig.tips = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ActionConfig__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR5)) {
            actionConfig.title = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ActionConfig__ProtoDecoder.meta_scheme;
        if (dataNode.contains(interfaceC21252217zR6)) {
            actionConfig.scheme = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ActionConfig__ProtoDecoder.meta_extra_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            actionConfig.extraInfo = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ActionConfig__ProtoDecoder.meta_action_name;
        if (dataNode.contains(interfaceC21252217zR8)) {
            actionConfig.actionName = (String) dataNode.get(interfaceC21252217zR8);
        }
        return actionConfig;
    }
}
