package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VsTopicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VsTopicInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262790ABm {
    public static VsTopicInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VsTopicInfo vsTopicInfo = new VsTopicInfo();
        VsTopicInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VsTopicInfo__ProtoDecoder.meta_challenge_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            vsTopicInfo.challengeId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VsTopicInfo__ProtoDecoder.meta_see_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vsTopicInfo.timePoint = (C0ABG) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VsTopicInfo__ProtoDecoder.meta_challenge_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            vsTopicInfo.title = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VsTopicInfo__ProtoDecoder.meta_is_commerce;
        if (dataNode.contains(interfaceC21252217zR4)) {
            vsTopicInfo.isCommerce = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VsTopicInfo__ProtoDecoder.meta_play_count;
        if (dataNode.contains(interfaceC21252217zR5)) {
            vsTopicInfo.playCount = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = VsTopicInfo__ProtoDecoder.meta_cover;
        if (dataNode.contains(interfaceC21252217zR6)) {
            vsTopicInfo.cover = (IImageModel) dataNode.get(interfaceC21252217zR6);
        }
        return vsTopicInfo;
    }
}
