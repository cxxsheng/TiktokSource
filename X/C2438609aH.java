package X;

import com.bytedance.android.livesdk.message.model.ag.AGMatchInfo;
import com.bytedance.android.livesdk.message.model.ag.AGMatchInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2438609aH {
    public static InterfaceC21248117ym LIZIZ() {
        return AGMatchInfo__ProtoDecoder.META;
    }

    public static AGMatchInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AGMatchInfo aGMatchInfo = new AGMatchInfo();
        AGMatchInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AGMatchInfo__ProtoDecoder.meta_l_country;
        if (dataNode.contains(interfaceC21252217zR)) {
            aGMatchInfo.l_country = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AGMatchInfo__ProtoDecoder.meta_r_country;
        if (dataNode.contains(interfaceC21252217zR2)) {
            aGMatchInfo.r_country = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AGMatchInfo__ProtoDecoder.meta_l_score;
        if (dataNode.contains(interfaceC21252217zR3)) {
            aGMatchInfo.l_score = ((Long) dataNode.get(interfaceC21252217zR3)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AGMatchInfo__ProtoDecoder.meta_r_score;
        if (dataNode.contains(interfaceC21252217zR4)) {
            aGMatchInfo.r_score = ((Long) dataNode.get(interfaceC21252217zR4)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AGMatchInfo__ProtoDecoder.meta_l_country_img_url;
        if (dataNode.contains(interfaceC21252217zR5)) {
            aGMatchInfo.l_country_img_url = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AGMatchInfo__ProtoDecoder.meta_r_country_img_url;
        if (dataNode.contains(interfaceC21252217zR6)) {
            aGMatchInfo.r_country_img_url = (String) dataNode.get(interfaceC21252217zR6);
        }
        return aGMatchInfo;
    }
}
