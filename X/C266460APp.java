package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.AccountTypeInfo;
import com.bytedance.android.live.base.model.user.AuthenticationInfo;
import com.bytedance.android.live.base.model.user.AuthenticationInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266460APp {
    public static InterfaceC21248117ym LIZIZ() {
        return AuthenticationInfo__ProtoDecoder.META;
    }

    public static AuthenticationInfo LIZ(FlexDataNode dataNode) {
        List<Integer> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AuthenticationInfo authenticationInfo = new AuthenticationInfo();
        ((ReflectiveFlexDataNode) authenticationInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        AuthenticationInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AuthenticationInfo__ProtoDecoder.meta_custom_verify;
        if (dataNode.contains(interfaceC21252217zR)) {
            authenticationInfo.customVerify = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AuthenticationInfo__ProtoDecoder.meta_authentication_badge;
        if (dataNode.contains(interfaceC21252217zR2)) {
            authenticationInfo.authenticationBadge = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AuthenticationInfo__ProtoDecoder.meta_enterprise_verify_reason;
        if (dataNode.contains(interfaceC21252217zR3)) {
            authenticationInfo.enterpriseVerifyReason = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AuthenticationInfo__ProtoDecoder.meta_account_type_info;
        if (dataNode.contains(interfaceC21252217zR4)) {
            authenticationInfo.accountTypeInfo = (AccountTypeInfo) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AuthenticationInfo__ProtoDecoder.meta_level_list;
        if (dataNode.contains(interfaceC21252217zR5)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR5);
        } else {
            if (authenticationInfo.levelList == null) {
                arrayList = new ArrayList<>();
            }
            return authenticationInfo;
        }
        authenticationInfo.levelList = arrayList;
        return authenticationInfo;
    }
}
