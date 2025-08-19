package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxRushListResult_Result__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASD {
    public static C0ASE LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASE c0ase = new C0ASE();
        LuckyBoxRushListResult_Result__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LuckyBoxRushListResult_Result__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ase.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LuckyBoxRushListResult_Result__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ase.LIZ = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LuckyBoxRushListResult_Result__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ase.LIZLLL = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LuckyBoxRushListResult_Result__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ase.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return c0ase;
    }
}
