package X;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkedUserInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkerInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkerInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265340ALh {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerInfo__ProtoDecoder.META;
    }

    public static LinkerInfo LIZ(FlexDataNode dataNode) {
        List<LinkedUserInfo> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerInfo linkerInfo = new LinkerInfo();
        ((ReflectiveFlexDataNode) linkerInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerInfo__ProtoDecoder.meta_linked_users;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (linkerInfo.linkedUserInfos == null) {
                arrayList = new ArrayList<>();
            }
            return linkerInfo;
        }
        linkerInfo.linkedUserInfos = arrayList;
        return linkerInfo;
    }
}
