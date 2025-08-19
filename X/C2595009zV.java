package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail;
import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2595009zV {
    public static InterfaceC21248117ym LIZIZ() {
        return DoubleLikeUserDetail__ProtoDecoder.META;
    }

    public static DoubleLikeUserDetail LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        DoubleLikeUserDetail doubleLikeUserDetail = new DoubleLikeUserDetail();
        DoubleLikeUserDetail__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DoubleLikeUserDetail__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            doubleLikeUserDetail.user = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DoubleLikeUserDetail__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            doubleLikeUserDetail.count = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return doubleLikeUserDetail;
    }
}
