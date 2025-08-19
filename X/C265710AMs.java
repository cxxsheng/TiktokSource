package X;

import com.bytedance.android.livesdkapi.message.LandscapeAreaCommonApi;
import com.bytedance.android.livesdkapi.message.LandscapeAreaCommonApi__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265710AMs {
    public static InterfaceC21248117ym LIZIZ() {
        return LandscapeAreaCommonApi__ProtoDecoder.META;
    }

    public static LandscapeAreaCommonApi LIZ(FlexDataNode dataNode) {
        List<Integer> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LandscapeAreaCommonApi landscapeAreaCommonApi = new LandscapeAreaCommonApi();
        ((ReflectiveFlexDataNode) landscapeAreaCommonApi.getDataNode()).setupFieldValueMapFrom(dataNode);
        LandscapeAreaCommonApi__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LandscapeAreaCommonApi__ProtoDecoder.meta_show_head;
        if (dataNode.contains(interfaceC21252217zR)) {
            landscapeAreaCommonApi.showHead = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LandscapeAreaCommonApi__ProtoDecoder.meta_show_nickname;
        if (dataNode.contains(interfaceC21252217zR2)) {
            landscapeAreaCommonApi.showNickName = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LandscapeAreaCommonApi__ProtoDecoder.meta_show_font_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            landscapeAreaCommonApi.showFontColor = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LandscapeAreaCommonApi__ProtoDecoder.meta_comment_type_tags;
        if (dataNode.contains(interfaceC21252217zR4)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR4);
        } else {
            if (landscapeAreaCommonApi.commentTypeTag == null) {
                arrayList = new ArrayList<>();
            }
            return landscapeAreaCommonApi;
        }
        landscapeAreaCommonApi.commentTypeTag = arrayList;
        return landscapeAreaCommonApi;
    }
}
