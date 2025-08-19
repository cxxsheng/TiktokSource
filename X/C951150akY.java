package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.LiveAnchorRankHonor;
import com.bytedance.android.live.base.model.user.LiveAnchorRankHonor__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951150akY {
    public static LiveAnchorRankHonor LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveAnchorRankHonor liveAnchorRankHonor = new LiveAnchorRankHonor();
        LiveAnchorRankHonor__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveAnchorRankHonor__ProtoDecoder.meta_honor_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            liveAnchorRankHonor.honorTitle = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveAnchorRankHonor__ProtoDecoder.meta_icon_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            liveAnchorRankHonor.iconUrl = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return liveAnchorRankHonor;
    }
}
