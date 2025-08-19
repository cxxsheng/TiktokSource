package X;

import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.base.model.user.UserExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265060AKf {
    public static InterfaceC21248117ym LIZIZ() {
        return UserExtra__ProtoDecoder.META;
    }

    public static UserExtra LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UserExtra userExtra = new UserExtra();
        UserExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserExtra__ProtoDecoder.meta_anonymous_is_silence;
        if (dataNode.contains(interfaceC21252217zR)) {
            userExtra.anonymousIsSilence = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserExtra__ProtoDecoder.meta_mystery_detail_jump_schema;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userExtra.mysteryDetailJumpSchema = (String) dataNode.get(interfaceC21252217zR2);
        }
        return userExtra;
    }
}
