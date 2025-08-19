package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowCenterShowInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowCenterShowInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AC7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC7 {
    public static ShowCenterShowInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShowCenterShowInfo showCenterShowInfo = new ShowCenterShowInfo();
        ShowCenterShowInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShowCenterShowInfo__ProtoDecoder.meta_main_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            showCenterShowInfo.mainTitle = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShowCenterShowInfo__ProtoDecoder.meta_tag;
        if (dataNode.contains(interfaceC21252217zR2)) {
            showCenterShowInfo.tag = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShowCenterShowInfo__ProtoDecoder.meta_card_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            showCenterShowInfo.cardColor = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ShowCenterShowInfo__ProtoDecoder.meta_update_status_desc;
        if (dataNode.contains(interfaceC21252217zR4)) {
            showCenterShowInfo.updateStatusDes = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ShowCenterShowInfo__ProtoDecoder.meta_vertical_cover;
        if (dataNode.contains(interfaceC21252217zR5)) {
            showCenterShowInfo.verticalCover = (IImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ShowCenterShowInfo__ProtoDecoder.meta_sub_title;
        if (dataNode.contains(interfaceC21252217zR6)) {
            showCenterShowInfo.subTitle = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ShowCenterShowInfo__ProtoDecoder.meta_horizontal_cover;
        if (dataNode.contains(interfaceC21252217zR7)) {
            showCenterShowInfo.horizonTalCover = (IImageModel) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ShowCenterShowInfo__ProtoDecoder.meta_last_seen;
        if (dataNode.contains(interfaceC21252217zR8)) {
            showCenterShowInfo.lastSeen = ((Boolean) dataNode.get(interfaceC21252217zR8)).booleanValue();
        }
        return showCenterShowInfo;
    }
}
