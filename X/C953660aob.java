package X;

import com.bytedance.android.live.base.model.user.ActivityBadges;
import com.bytedance.android.live.base.model.user.ActivityBadges_GradientColor__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953660aob {
    public static ActivityBadges.GradientColor LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ActivityBadges.GradientColor gradientColor = new ActivityBadges.GradientColor();
        ActivityBadges_GradientColor__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ActivityBadges_GradientColor__ProtoDecoder.meta_from;
        if (dataNode.contains(interfaceC21252217zR)) {
            gradientColor.from = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ActivityBadges_GradientColor__ProtoDecoder.meta_to;
        if (dataNode.contains(interfaceC21252217zR2)) {
            gradientColor.to = (String) dataNode.get(interfaceC21252217zR2);
        }
        return gradientColor;
    }
}
