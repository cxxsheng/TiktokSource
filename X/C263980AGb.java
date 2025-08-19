package X;

import com.bytedance.android.livesdkapi.depend.model.live.FilterWordToutiao;
import com.bytedance.android.livesdkapi.depend.model.live.FilterWordToutiao__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263980AGb {
    public static InterfaceC21248117ym LIZIZ() {
        return FilterWordToutiao__ProtoDecoder.META;
    }

    public static FilterWordToutiao LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FilterWordToutiao filterWordToutiao = new FilterWordToutiao();
        FilterWordToutiao__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FilterWordToutiao__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            filterWordToutiao.id = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FilterWordToutiao__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            filterWordToutiao.name = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FilterWordToutiao__ProtoDecoder.meta_is_selected;
        if (dataNode.contains(interfaceC21252217zR3)) {
            filterWordToutiao.isSelected = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return filterWordToutiao;
    }
}
