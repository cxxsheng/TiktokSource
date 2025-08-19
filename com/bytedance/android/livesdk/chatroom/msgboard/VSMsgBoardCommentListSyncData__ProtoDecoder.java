package com.bytedance.android.livesdk.chatroom.msgboard;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C268610AXw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSMsgBoardCommentListSyncData__ProtoDecoder implements IProtoDecoder<VSMsgBoardCommentListSyncData> {
    public static final C268610AXw Companion;
    public static final InterfaceC21248117ym<VSMsgBoardCommentListSyncData> META;
    public static final InterfaceC21252217zR meta_comments;
    public static final InterfaceC21252217zR meta_next_timestamp;
    public static final InterfaceC21252217zR meta_total_comment_number;
    public final long __Kcp__timeStamp = 1754540395305L;

    static {
        C268610AXw c268610AXw = new C268610AXw();
        Companion = c268610AXw;
        C21247917yk c21247917yk = new C21247917yk("next_timestamp", 2, C0A2Z.LIZJ, null);
        meta_next_timestamp = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("total_comment_number", 3, C260330A2a.LIZJ, null);
        meta_total_comment_number = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("comments", 1, new C1607280rop(C260390A2g.LIZJ), null);
        meta_comments = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        VSMsgBoardCommentListSyncData__ProtoDecoder$Companion$META$1 vSMsgBoardCommentListSyncData__ProtoDecoder$Companion$META$1 = new VSMsgBoardCommentListSyncData__ProtoDecoder$Companion$META$1(c268610AXw);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommentsSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(VSMsgBoardCommentListSyncData.class, c21247617yh, arrayList, vSMsgBoardCommentListSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VSMsgBoardCommentListSyncData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C268610AXw.LIZ(flexDataNode);
    }
}
