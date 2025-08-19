package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoData;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoData__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.PanelArea;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2518509nA {
    public static InterfaceC21248117ym LIZIZ() {
        return MorePanelInfoData__ProtoDecoder.META;
    }

    public static MorePanelInfoData LIZ(FlexDataNode dataNode) {
        List<PanelArea> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MorePanelInfoData morePanelInfoData = new MorePanelInfoData();
        MorePanelInfoData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MorePanelInfoData__ProtoDecoder.meta_area_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (morePanelInfoData.areaList == null) {
                arrayList = new ArrayList<>();
            }
            return morePanelInfoData;
        }
        morePanelInfoData.areaList = arrayList;
        return morePanelInfoData;
    }
}
