package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.bullet.bridge.jsdownload.JSDownloadMethodsRegistry;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiXBridgeMethodServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ILokiXBridgeMethodService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1558310qXq extends AbstractC1506330pC0 {
    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1558310qXq(ContextProviderFactory contextProviderFactory) {
        ILokiXBridgeMethodService iLokiXBridgeMethodServiceLIZLLL;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        C1567870qnG c1567870qnG = (C1567870qnG) contextProviderFactory.provideInstance(C1567870qnG.class);
        if (contextProviderFactory.provideInstance(IJsAppDownloadManager.class) == null) {
            if (c1567870qnG != null && c1567870qnG.LIZ()) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILokiXBridgeMethodService.class, false);
                if (serviceFromMap != null) {
                    iLokiXBridgeMethodServiceLIZLLL = (ILokiXBridgeMethodService) serviceFromMap;
                } else {
                    iLokiXBridgeMethodServiceLIZLLL = LokiXBridgeMethodServiceImpl.LIZLLL();
                }
                iLokiXBridgeMethodServiceLIZLLL.LIZJ(contextProviderFactory);
                return;
            }
            JSDownloadMethodsRegistry.LIZIZ(contextProviderFactory);
        }
    }
}
