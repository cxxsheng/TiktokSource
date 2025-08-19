package X;

import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.live.base.model.user.UserProfileDataResp_UserProfileExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0avK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957830avK {
    public static UserProfileDataResp.UserProfileExtra LIZ(FlexDataNode dataNode) {
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UserProfileDataResp.UserProfileExtra userProfileExtra = new UserProfileDataResp.UserProfileExtra();
        UserProfileDataResp_UserProfileExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserProfileDataResp_UserProfileExtra__ProtoDecoder.meta_anonymous_is_silence;
        if (dataNode.contains(interfaceC21252217zR)) {
            userProfileExtra.anonymousIsSilence = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserProfileDataResp_UserProfileExtra__ProtoDecoder.meta_mystery_detail_jump_schema;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userProfileExtra.mysteryDetailJumpSchema = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UserProfileDataResp_UserProfileExtra__ProtoDecoder.meta_biz_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR3);
        } else {
            if (userProfileExtra.bizExtra == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return userProfileExtra;
        }
        userProfileExtra.bizExtra = linkedHashMap;
        return userProfileExtra;
    }
}
