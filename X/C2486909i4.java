package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.CommentsMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2486909i4 {
    public static InterfaceC21248117ym LIZIZ() {
        return CommentsMessage__ProtoDecoder.META;
    }

    public static C2487009i5 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2487009i5 c2487009i5 = new C2487009i5();
        CommentsMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommentsMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2487009i5.a = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommentsMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2487009i5.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommentsMessage__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2487009i5.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CommentsMessage__ProtoDecoder.meta_back_ground;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2487009i5.d = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CommentsMessage__ProtoDecoder.meta_action_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2487009i5.e = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CommentsMessage__ProtoDecoder.meta_action_content;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2487009i5.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = CommentsMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2487009i5.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return c2487009i5;
    }
}
