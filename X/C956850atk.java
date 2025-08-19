package X;

import com.bytedance.android.live.base.model.user.MyLiveTabs;
import com.bytedance.android.live.base.model.user.ProfileBusinessArea;
import com.bytedance.android.live.base.model.user.ProfileOpenArea;
import com.bytedance.android.live.base.model.user.ProfileOpenArea__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956850atk {
    public static ProfileOpenArea LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileOpenArea profileOpenArea = new ProfileOpenArea();
        ProfileOpenArea__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileOpenArea__ProtoDecoder.meta_business_area_version;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileOpenArea.businessAreaVersion = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileOpenArea__ProtoDecoder.meta_business_area_v3;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileOpenArea.businessAreaV3 = (ProfileBusinessArea) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileOpenArea__ProtoDecoder.meta_my_live_tabs;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profileOpenArea.myLiveTabs = (MyLiveTabs) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileOpenArea__ProtoDecoder.meta_ecom_card;
        if (dataNode.contains(interfaceC21252217zR4)) {
            profileOpenArea.ecomCardModel = (LiveDSLModel) dataNode.get(interfaceC21252217zR4);
        }
        return profileOpenArea;
    }
}
