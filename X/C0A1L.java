package X;

import com.bytedance.android.livesdkapi.depend.model.live.WelfareProjectInfo;
import com.bytedance.android.livesdkapi.depend.model.live.WelfareProjectInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1L, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1L {
    public static InterfaceC21248117ym LIZIZ() {
        return WelfareProjectInfo__ProtoDecoder.META;
    }

    public static WelfareProjectInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        WelfareProjectInfo welfareProjectInfo = new WelfareProjectInfo();
        WelfareProjectInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WelfareProjectInfo__ProtoDecoder.meta_show_frequency;
        if (dataNode.contains(interfaceC21252217zR)) {
            welfareProjectInfo.showFrequency = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WelfareProjectInfo__ProtoDecoder.meta_welfare_detail_page_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            welfareProjectInfo.welfareDetailPageUrl = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WelfareProjectInfo__ProtoDecoder.meta_project_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            welfareProjectInfo.projectId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = WelfareProjectInfo__ProtoDecoder.meta_container_card_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            welfareProjectInfo.containerCardUrl = (String) dataNode.get(interfaceC21252217zR4);
        }
        return welfareProjectInfo;
    }
}
