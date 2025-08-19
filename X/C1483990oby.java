package X;

import com.bytedance.android.anniex.ability.service.IAnnieXPiaMethodProvider;
import com.bytedance.android.live.browser.IH5AssistService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483990oby extends BaseBulletService implements IAnnieXPiaMethodProvider {
    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPiaMethodProvider
    public final Map<String, IDLXBridgeMethod> providerMethod(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        IH5AssistService iH5AssistService = (IH5AssistService) ServiceManager.getService(IH5AssistService.class);
        if (iH5AssistService != null) {
            return iH5AssistService.providerMethod(bid);
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPiaMethodProvider
    public final Map<String, IDLXBridgeMethod> providerPreHandleMethod(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        IH5AssistService iH5AssistService = (IH5AssistService) ServiceManager.getService(IH5AssistService.class);
        if (iH5AssistService != null) {
            return iH5AssistService.providerPreHandleMethod(bid);
        }
        return null;
    }
}
