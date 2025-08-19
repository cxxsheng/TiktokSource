package X;

import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData;
import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583610rCe {
    public static IntercomChangeSyncData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        IntercomChangeSyncData intercomChangeSyncData = new IntercomChangeSyncData();
        IntercomChangeSyncData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = IntercomChangeSyncData__ProtoDecoder.meta_close_reason;
        if (dataNode.contains(interfaceC21252217zR)) {
            intercomChangeSyncData.closeReason = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = IntercomChangeSyncData__ProtoDecoder.meta_intercom_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            intercomChangeSyncData.intercomStatus = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return intercomChangeSyncData;
    }
}
