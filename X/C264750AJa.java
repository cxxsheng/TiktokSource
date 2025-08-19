package X;

import com.bytedance.android.livesdk.gift.model.GroupShowUsersResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264750AJa {
    public static InterfaceC21248117ym LIZIZ() {
        return GroupShowUsersResponse__ProtoDecoder.META;
    }

    public static C264760AJb LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C264760AJb c264760AJb = new C264760AJb();
        GroupShowUsersResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GroupShowUsersResponse__ProtoDecoder.meta_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c264760AJb.LIZ = (C266510APu) dataNode.get(interfaceC21252217zR);
        }
        return c264760AJb;
    }
}
