package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.redpacket.api.LuckyBoxRushListResult_Result__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21094917a4 {
    public static C21095017a5 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21095017a5 c21095017a5 = new C21095017a5();
        LuckyBoxRushListResult_Result__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LuckyBoxRushListResult_Result__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c21095017a5.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LuckyBoxRushListResult_Result__ProtoDecoder.meta_label_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c21095017a5.LJ = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LuckyBoxRushListResult_Result__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c21095017a5.LIZ = (IBaseUser) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LuckyBoxRushListResult_Result__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c21095017a5.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LuckyBoxRushListResult_Result__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c21095017a5.LIZIZ = (IImageModel) dataNode.get(interfaceC21252217zR5);
        }
        return c21095017a5;
    }
}
