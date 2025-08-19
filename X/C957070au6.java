package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.live.base.model.user.UserProfileDataResp__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0au6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957070au6 {
    public static UserProfileDataResp LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UserProfileDataResp userProfileDataResp = new UserProfileDataResp();
        UserProfileDataResp__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserProfileDataResp__ProtoDecoder.meta_user_profile;
        if (dataNode.contains(interfaceC21252217zR)) {
            userProfileDataResp.profileUser = (NewProfileUser) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserProfileDataResp__ProtoDecoder.meta_user_data;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userProfileDataResp.roomUser = (IBaseUser) dataNode.get(interfaceC21252217zR2);
        }
        return userProfileDataResp;
    }
}
