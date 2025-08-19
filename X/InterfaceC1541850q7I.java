package X;

import com.bytedance.android.sif.initializer.SifBuilder;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;

/* renamed from: X.0q7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1541850q7I {
    ILynxGlobalConfigService getLynxGlobalConfigService(InterfaceC1545880qDn interfaceC1545880qDn);

    InterfaceC1543830qAU getLynxRootContainerDelegate(InterfaceC1541530q6m interfaceC1541530q6m);

    IPlatformDataProcessor getPlatformDataProcessor();

    void initLynx(ILynxConfig iLynxConfig, SifBuilder sifBuilder);

    void registerLynxDataProvider(ContextProviderFactory contextProviderFactory, SifLoaderBuilder sifLoaderBuilder);
}
