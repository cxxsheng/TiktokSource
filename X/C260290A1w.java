package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.HistoryMentionChatResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260290A1w {
    public static C260300A1x LIZ(FlexDataNode dataNode) {
        List<C260270A1u> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C260300A1x c260300A1x = new C260300A1x();
        HistoryMentionChatResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HistoryMentionChatResponse__ProtoDecoder.meta_messages;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c260300A1x.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c260300A1x;
        }
        c260300A1x.LIZ = arrayList;
        return c260300A1x;
    }
}
