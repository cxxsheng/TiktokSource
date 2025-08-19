package X;

import com.bytedance.android.live.base.model.user.MyLiveCarouselItem;
import com.bytedance.android.live.base.model.user.ProfileUpperArea;
import com.bytedance.android.live.base.model.user.ProfileUpperArea__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ary, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955750ary {
    public static ProfileUpperArea LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileUpperArea profileUpperArea = new ProfileUpperArea();
        ProfileUpperArea__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileUpperArea__ProtoDecoder.meta_carousel;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileUpperArea.carousel = (MyLiveCarouselItem) dataNode.get(interfaceC21252217zR);
        }
        return profileUpperArea;
    }
}
