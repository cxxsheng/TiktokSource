package X;

import com.bytedance.android.live.base.model.user.NewAuthenticationInfo;
import com.bytedance.android.live.base.model.user.NewAuthenticationInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957110auA {
    public static NewAuthenticationInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        NewAuthenticationInfo newAuthenticationInfo = new NewAuthenticationInfo();
        NewAuthenticationInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = NewAuthenticationInfo__ProtoDecoder.meta_verify_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            newAuthenticationInfo.verifyContent = (String) dataNode.get(interfaceC21252217zR);
        }
        return newAuthenticationInfo;
    }
}
