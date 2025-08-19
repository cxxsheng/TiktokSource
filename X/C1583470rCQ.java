package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MsgOptPanel;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MsgOptPanel__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.OptItem;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583470rCQ {
    public static MsgOptPanel LIZ(FlexDataNode dataNode) {
        List<OptItem> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MsgOptPanel msgOptPanel = new MsgOptPanel();
        MsgOptPanel__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MsgOptPanel__ProtoDecoder.meta_item_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (msgOptPanel.itemList == null) {
                arrayList = new ArrayList<>();
            }
            return msgOptPanel;
        }
        msgOptPanel.itemList = arrayList;
        return msgOptPanel;
    }
}
