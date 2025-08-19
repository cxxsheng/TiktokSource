package X;

import com.bytedance.android.livesdk.chatroom.model.SyncStreamResponseData;
import com.bytedance.android.livesdk.chatroom.model.SyncStreamResponseData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2478409gh {
    public static SyncStreamResponseData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SyncStreamResponseData syncStreamResponseData = new SyncStreamResponseData();
        ((ReflectiveFlexDataNode) syncStreamResponseData.getDataNode()).setupFieldValueMapFrom(dataNode);
        SyncStreamResponseData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SyncStreamResponseData__ProtoDecoder.meta_status_code;
        if (dataNode.contains(interfaceC21252217zR)) {
            syncStreamResponseData.status_code = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return syncStreamResponseData;
    }
}
