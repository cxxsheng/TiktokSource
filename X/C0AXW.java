package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.ActivityRewardInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXW {
    public static InterfaceC21248117ym LIZIZ() {
        return ActivityRewardInfo__ProtoDecoder.META;
    }

    public static C0AXX LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AXX c0axx = new C0AXX();
        ActivityRewardInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ActivityRewardInfo__ProtoDecoder.meta_StoryTag;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0axx.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ActivityRewardInfo__ProtoDecoder.meta_Badge;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0axx.LIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return c0axx;
    }
}
