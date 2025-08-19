package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.GetChannelUserListResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580080r6x {
    public static C1580090r6y LIZ(FlexDataNode dataNode) {
        List<C1580140r73> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1580090r6y c1580090r6y = new C1580090r6y();
        GetChannelUserListResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GetChannelUserListResponse__ProtoDecoder.meta_has_more;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1580090r6y.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GetChannelUserListResponse__ProtoDecoder.meta_total;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1580090r6y.LIZJ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GetChannelUserListResponse__ProtoDecoder.meta_max_member_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1580090r6y.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GetChannelUserListResponse__ProtoDecoder.meta_is_full;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1580090r6y.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GetChannelUserListResponse__ProtoDecoder.meta_user_list;
        if (dataNode.contains(interfaceC21252217zR5)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR5);
        } else {
            if (c1580090r6y.LJ == null) {
                arrayList = new ArrayList<>();
            }
            return c1580090r6y;
        }
        c1580090r6y.LJ = arrayList;
        return c1580090r6y;
    }
}
