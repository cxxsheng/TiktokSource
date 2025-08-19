package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.linkpanel.model.ActiveUser;
import com.bytedance.android.live.liveinteract.linkpanel.model.ActiveUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A96, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A96 {
    public static ActiveUser LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ActiveUser activeUser = new ActiveUser();
        ((ReflectiveFlexDataNode) activeUser.getDataNode()).setupFieldValueMapFrom(dataNode);
        ActiveUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ActiveUser__ProtoDecoder.meta_is_active;
        if (dataNode.contains(interfaceC21252217zR)) {
            activeUser.isActive = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ActiveUser__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            activeUser.user = (IBaseUser) dataNode.get(interfaceC21252217zR2);
        }
        return activeUser;
    }
}
