package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.AdminInfo;
import com.bytedance.android.live.base.model.user.AdminInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFN, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFN {
    public static AdminInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AdminInfo adminInfo = new AdminInfo();
        AdminInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdminInfo__ProtoDecoder.meta_admin_badge;
        if (dataNode.contains(interfaceC21252217zR)) {
            adminInfo.adminImage = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdminInfo__ProtoDecoder.meta_is_admin;
        if (dataNode.contains(interfaceC21252217zR2)) {
            adminInfo.isAdmin = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return adminInfo;
    }
}
