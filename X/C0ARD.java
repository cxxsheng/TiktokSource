package X;

import com.bytedance.android.livesdk.chatroom.model.InteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.InteractListResponse_ExclusiveList__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARD {
    public static InteractListResponse.ExclusiveList LIZ(FlexDataNode dataNode) {
        List<Long> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InteractListResponse.ExclusiveList exclusiveList = new InteractListResponse.ExclusiveList();
        ((ReflectiveFlexDataNode) exclusiveList.getDataNode()).setupFieldValueMapFrom(dataNode);
        InteractListResponse_ExclusiveList__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InteractListResponse_ExclusiveList__ProtoDecoder.meta_playmodes;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (exclusiveList.playModes == null) {
                arrayList = new ArrayList<>();
            }
            return exclusiveList;
        }
        exclusiveList.playModes = arrayList;
        return exclusiveList;
    }
}
