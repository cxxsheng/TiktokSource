package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ProfileBasicArea;
import com.bytedance.android.live.base.model.user.ProfileBasicArea__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956870atm {
    public static ProfileBasicArea LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileBasicArea profileBasicArea = new ProfileBasicArea();
        ProfileBasicArea__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileBasicArea__ProtoDecoder.meta_grade_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileBasicArea.gradeIcon = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileBasicArea__ProtoDecoder.meta_has_owned_public_groups;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileBasicArea.hasOwnedPublicGroups = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return profileBasicArea;
    }
}
