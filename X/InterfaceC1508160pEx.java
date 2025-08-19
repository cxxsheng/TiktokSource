package X;

import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;

/* renamed from: X.0pEx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1508160pEx<INPUT, OUTPUT> {
    Map<String, Object> LIZ(INPUT input);

    Map LIZIZ(Class cls, Object obj, String str);

    OUTPUT LIZJ(Map<String, ? extends Object> map, Class<? extends IDLXBridgeMethod> cls, BaseBridgeCall<INPUT> baseBridgeCall);

    Map<String, Object> transformPlatformDataToMap(INPUT input, Class<? extends IDLXBridgeMethod> cls);
}
