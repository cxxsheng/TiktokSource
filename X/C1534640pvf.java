package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebChromeDelegate;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1534640pvf extends BaseWebGlobalConfigService {
    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IJavascriptInterfaceDelegate createJavascriptInterfaceDelegate(ContextProviderFactory providerFactory) {
        final C1549300qJJ c1549300qJJ;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
        if (!(objProvideInstance instanceof C1549300qJJ) || (c1549300qJJ = (C1549300qJJ) objProvideInstance) == null) {
            return null;
        }
        return new IJavascriptInterfaceDelegate() { // from class: X.0pve
            @Override // com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate
            public final Map<String, Object> createJavascriptInterface() {
                Map<String, Object> mapLJJIJL;
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
                if (interfaceC1549190qJ8LIZ != null && (mapLJJIJL = interfaceC1549190qJ8LIZ.LJJIJL(c1549300qJJ)) != null) {
                    return mapLJJIJL;
                }
                return MapsKt__MapsKt.emptyMap();
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory providerFactory) {
        AbstractC1549270qJG abstractC1549270qJG;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
        if (!(objProvideInstance instanceof C1549300qJJ) || (abstractC1549270qJG = (AbstractC1549270qJG) objProvideInstance) == null) {
            return null;
        }
        return new CommonBizWebChromeDelegate(providerFactory, abstractC1549270qJG.b);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
        AbstractC1549270qJG abstractC1549270qJG;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
        if (!(objProvideInstance instanceof C1549300qJJ) || (abstractC1549270qJG = (AbstractC1549270qJG) objProvideInstance) == null) {
            return null;
        }
        return new C1533400ptf(providerFactory, abstractC1549270qJG.b);
    }
}
