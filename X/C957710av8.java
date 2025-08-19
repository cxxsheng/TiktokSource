package X;

import com.bytedance.android.live.base.model.user.MutualFollowUser;
import com.bytedance.android.live.base.model.user.MutualFollowUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0av8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957710av8 {
    public static MutualFollowUser LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MutualFollowUser mutualFollowUser = new MutualFollowUser();
        MutualFollowUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MutualFollowUser__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            mutualFollowUser.nickName = (String) dataNode.get(interfaceC21252217zR);
        }
        return mutualFollowUser;
    }
}
