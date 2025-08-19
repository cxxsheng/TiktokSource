package X;

import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956950atu {
    public static ProfileSkin LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileSkin profileSkin = new ProfileSkin();
        ProfileSkin__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileSkin__ProtoDecoder.meta_skin;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileSkin.skin = (ProfileCustomSkin) dataNode.get(interfaceC21252217zR);
        }
        return profileSkin;
    }
}
