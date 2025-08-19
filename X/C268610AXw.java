package X;

import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardCommentListSyncData;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardCommentListSyncData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268610AXw {
    public static VSMsgBoardCommentListSyncData LIZ(FlexDataNode dataNode) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSMsgBoardCommentListSyncData vSMsgBoardCommentListSyncData = new VSMsgBoardCommentListSyncData();
        VSMsgBoardCommentListSyncData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSMsgBoardCommentListSyncData__ProtoDecoder.meta_next_timestamp;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSMsgBoardCommentListSyncData.nextTimeStamp = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSMsgBoardCommentListSyncData__ProtoDecoder.meta_total_comment_number;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSMsgBoardCommentListSyncData.totalCommentNumber = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VSMsgBoardCommentListSyncData__ProtoDecoder.meta_comments;
        if (dataNode.contains(interfaceC21252217zR3)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR3);
        } else {
            if (vSMsgBoardCommentListSyncData.comments == null) {
                arrayList = new ArrayList<>();
            }
            return vSMsgBoardCommentListSyncData;
        }
        vSMsgBoardCommentListSyncData.comments = arrayList;
        return vSMsgBoardCommentListSyncData;
    }
}
