package X;

import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514790pPe {
    public final IBulletLifeCycleV2 LIZ;

    public C1514790pPe(ContextProviderFactory contextProviderFactory, String bid) {
        IBulletLoadLifeCycle iBulletLoadLifeCycleCreateKitViewLifecycleDelegate;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(bid, "bid");
        IBulletGlobalConfigService iBulletGlobalConfigService = (IBulletGlobalConfigService) ServiceCenter.Companion.instance().get(bid, IWebGlobalConfigService.class);
        if (iBulletGlobalConfigService != null) {
            iBulletLoadLifeCycleCreateKitViewLifecycleDelegate = iBulletGlobalConfigService.createKitViewLifecycleDelegate(contextProviderFactory);
        } else {
            iBulletLoadLifeCycleCreateKitViewLifecycleDelegate = null;
        }
        this.LIZ = iBulletLoadLifeCycleCreateKitViewLifecycleDelegate instanceof IBulletLifeCycleV2 ? (IBulletLifeCycleV2) iBulletLoadLifeCycleCreateKitViewLifecycleDelegate : null;
    }
}
