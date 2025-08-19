package X;

import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pB0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505710pB0 {
    public static final XBridgePlatformType LIZIZ(IBDXBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (bridgeContext.getPlatformType() == PlatformType.LYNX) {
            return XBridgePlatformType.LYNX;
        }
        if (bridgeContext.getPlatformType() == PlatformType.WEB) {
            return XBridgePlatformType.WEB;
        }
        return XBridgePlatformType.ALL;
    }

    public static final IDLXBridgeMethod.Access LIZ(IBridgeMethod.Access privilege) {
        Intrinsics.checkNotNullParameter(privilege, "privilege");
        int i = C1504750p9S.LIZ[privilege.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return IDLXBridgeMethod.Access.SECURE;
                }
                return IDLXBridgeMethod.Access.PROTECT;
            }
            return IDLXBridgeMethod.Access.PRIVATE;
        }
        return IDLXBridgeMethod.Access.PUBLIC;
    }
}
