package X;

import com.bytedance.android.live.base.model.IFlexImageModel;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_MainButtonUI__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATL {
    public static ProfileCustomSkin.MainButtonUI LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.MainButtonUI mainButtonUI = new ProfileCustomSkin.MainButtonUI();
        ProfileCustomSkin_MainButtonUI__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_MainButtonUI__ProtoDecoder.meta_uri;
        if (dataNode.contains(interfaceC21252217zR)) {
            mainButtonUI.uri = (IFlexImageModel) dataNode.get(interfaceC21252217zR);
        }
        return mainButtonUI;
    }
}
