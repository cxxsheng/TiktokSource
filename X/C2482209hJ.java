package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.NobleToastMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09hJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2482209hJ {
    public static InterfaceC21248117ym LIZIZ() {
        return NobleToastMessage__ProtoDecoder.META;
    }

    public static C2482109hI LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2482109hI c2482109hI = new C2482109hI();
        NobleToastMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = NobleToastMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2482109hI.a = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = NobleToastMessage__ProtoDecoder.meta_toast_icon;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2482109hI.b = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = NobleToastMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2482109hI.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2482109hI;
    }
}
