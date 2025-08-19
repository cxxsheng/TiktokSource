package X;

import com.bytedance.android.live.base.model.user.AccountTypeInfo;
import com.bytedance.android.live.base.model.user.AccountTypeInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A9F, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A9F {
    public static InterfaceC21248117ym LIZIZ() {
        return AccountTypeInfo__ProtoDecoder.META;
    }

    public static AccountTypeInfo LIZ(FlexDataNode dataNode) {
        Map<Long, Boolean> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AccountTypeInfo accountTypeInfo = new AccountTypeInfo();
        ((ReflectiveFlexDataNode) accountTypeInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        AccountTypeInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AccountTypeInfo__ProtoDecoder.meta_account_type_map;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (accountTypeInfo.typeMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return accountTypeInfo;
        }
        accountTypeInfo.typeMap = linkedHashMap;
        return accountTypeInfo;
    }
}
