package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.Contributor;
import com.bytedance.android.live.base.model.user.Contributor__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFO, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFO {
    public static Contributor LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Contributor contributor = new Contributor();
        Contributor__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Contributor__ProtoDecoder.meta_ranking;
        if (dataNode.contains(interfaceC21252217zR)) {
            contributor.rankImage = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Contributor__ProtoDecoder.meta_contribution_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            contributor.contributionCount = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Contributor__ProtoDecoder.meta_index;
        if (dataNode.contains(interfaceC21252217zR3)) {
            contributor.index = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return contributor;
    }
}
