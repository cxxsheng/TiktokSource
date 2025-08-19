package X;

import android.app.Application;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936490aMu {
    public static final void LIZ() {
        PluginType pluginType = PluginType.LiveBMFSo;
        if (pluginType.isInstalled()) {
            return;
        }
        ALogger.d("bmf_plugin", "start install bmf so !");
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null) {
            ALogger.d("bmf_plugin", "null IHostPlugin");
            return;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        if (applicationLIZ == null) {
            ALogger.d("bmf_plugin", "null context");
        } else {
            iHostPlugin.check(applicationLIZ, pluginType, "", new InterfaceC2270621DnN() { // from class: X.0aMv
                @Override // X.InterfaceC2270621DnN
                public final void onCancel(String packageName) {
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    ALogger.d("bmf_plugin", "bmf so plugin install failed!");
                }

                @Override // X.InterfaceC2270621DnN
                public final void onSuccess(String packageName) {
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    ALogger.d("bmf_plugin", "bmf so plugin install success!");
                }
            }, false);
        }
    }
}
