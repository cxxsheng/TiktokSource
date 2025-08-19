package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ActivityBadges;
import com.bytedance.android.live.base.model.user.ActivityBadges_NewProfileBadge__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aoZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953640aoZ {
    public static ActivityBadges.NewProfileBadge LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ActivityBadges.NewProfileBadge newProfileBadge = new ActivityBadges.NewProfileBadge();
        ActivityBadges_NewProfileBadge__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ActivityBadges_NewProfileBadge__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            newProfileBadge.image = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ActivityBadges_NewProfileBadge__ProtoDecoder.meta_reward_date;
        if (dataNode.contains(interfaceC21252217zR2)) {
            newProfileBadge.reward_date = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ActivityBadges_NewProfileBadge__ProtoDecoder.meta_expire_date;
        if (dataNode.contains(interfaceC21252217zR3)) {
            newProfileBadge.expireDate = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ActivityBadges_NewProfileBadge__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            newProfileBadge.name = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ActivityBadges_NewProfileBadge__ProtoDecoder.meta_bg_icon;
        if (dataNode.contains(interfaceC21252217zR5)) {
            newProfileBadge.rightIcon = (IImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ActivityBadges_NewProfileBadge__ProtoDecoder.meta_bg_color;
        if (dataNode.contains(interfaceC21252217zR6)) {
            newProfileBadge.bgColor = (ActivityBadges.GradientColor) dataNode.get(interfaceC21252217zR6);
        }
        return newProfileBadge;
    }
}
