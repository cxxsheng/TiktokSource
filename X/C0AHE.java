package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerUsers;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerUsers__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHE {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerUsers__ProtoDecoder.META;
    }

    public static LinkerUsers LIZ(FlexDataNode dataNode) {
        List<User> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerUsers linkerUsers = new LinkerUsers();
        ((ReflectiveFlexDataNode) linkerUsers.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerUsers__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerUsers__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerUsers.count = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerUsers__ProtoDecoder.meta_users_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (linkerUsers.usersInfo == null) {
                arrayList = new ArrayList<>();
            }
            return linkerUsers;
        }
        linkerUsers.usersInfo = arrayList;
        return linkerUsers;
    }
}
