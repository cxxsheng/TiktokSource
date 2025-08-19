package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniapp_api.listener.LoadSoCallback;
import com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1Flm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320591Flm extends C2320611Flo {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService
    public final boolean loadSoInHost(String str) {
        return m.LIZ.LIZIZ(str);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService
    public final void loadSoInHost(String lib, final BdpLoaderService.LoadCallback loadCallback) {
        Throwable thLoadByLibName;
        m mVar = m.LIZ;
        LoadSoCallback loadSoCallback = new LoadSoCallback() { // from class: X.1Fln
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.LoadSoCallback
            public final void complete(boolean z, String str) {
                BdpLoaderService.LoadCallback loadCallback2 = loadCallback;
                if (loadCallback2 != null) {
                    loadCallback2.complete(z, str);
                }
            }
        };
        Intrinsics.checkNotNullParameter(lib, "lib");
        String strLIZJ = m.LIZJ(lib);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Load so ");
        sb.append(strLIZJ);
        sb.append(" in PluginSoUtil#loadSoInHost(Str, Callback)");
        BdpLogger.i("PluginSoUtils", StringBuilderCache.release(sb), mVar);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ISoLoadService iSoLoadService = (ISoLoadService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISoLoadService.class));
        if (iSoLoadService == null) {
            thLoadByLibName = new RuntimeException("ISoLoadService is null");
            BdpLogger.e("PluginSoUtils", "ISoLoadService is null");
        } else {
            thLoadByLibName = iSoLoadService.loadByLibName(strLIZJ);
        }
        if (thLoadByLibName == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadSoInHost ");
            sb2.append(strLIZJ);
            sb2.append(" success");
            BdpLogger.i("PluginSoUtils", StringBuilderCache.release(sb2));
            loadSoCallback.complete(true, null);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadSoInHost ");
        sb3.append(strLIZJ);
        sb3.append(" error:");
        BdpLogger.e("PluginSoUtils", StringBuilderCache.release(sb3), mVar);
        loadSoCallback.complete(false, thLoadByLibName.getMessage());
    }
}
