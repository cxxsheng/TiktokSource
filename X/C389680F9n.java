package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389680F9n implements ICommonSubscribePanelService {
    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService
    public final void LJJLIIIJLJLI(C389610F9g panelConfig) {
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        CommonSubscribePanelTaskManager.LIZLLL(panelConfig);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService
    public final void LJIJ(String popId, InterfaceC389730F9s interfaceC389730F9s) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        CommonSubscribePanelTaskManager.LIZ(popId, new C389590F9e(-2006, "业务调用 cancel", null, false, interfaceC389730F9s, 12));
    }
}
