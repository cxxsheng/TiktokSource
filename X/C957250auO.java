package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_BgUIWebp__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957250auO {
    public static ProfileCustomSkin.BgUIWebp LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.BgUIWebp bgUIWebp = new ProfileCustomSkin.BgUIWebp();
        ProfileCustomSkin_BgUIWebp__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_BgUIWebp__ProtoDecoder.meta_overall_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            bgUIWebp.overallImage = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        return bgUIWebp;
    }
}
