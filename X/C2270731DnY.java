package X;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.revenue.host.RevHostPluginType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270731DnY implements InterfaceC21215117tS, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21215117tS
    public final void linkNSForLive() {
        ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).linkNSForLive();
    }

    @Override // X.InterfaceC21215117tS
    public final String getHostPackageName() {
        String hostPackageName = ((IHostPlugin) ServiceManager.LJIIJ(IHostPlugin.class)).getHostPackageName();
        Intrinsics.checkNotNullExpressionValue(hostPackageName, "getHostPackageName(...)");
        return hostPackageName;
    }

    @Override // X.InterfaceC21215117tS
    public final boolean checkPluginLoaded(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return ((IHostPlugin) ServiceManager.LJIIJ(IHostPlugin.class)).checkPluginLoaded(packageName);
    }

    @Override // X.InterfaceC21215117tS
    public final C1645920sp9 NC0(RevHostPluginType pluginType) {
        PluginType pluginType2;
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        int i = C2270741DnZ.LIZ[pluginType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        pluginType2 = PluginType.LivePcdnDouyin;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    pluginType2 = PluginType.LITE_PLAYER_CONTAINER;
                }
            } else {
                pluginType2 = PluginType.XGPlayer;
            }
        } else {
            pluginType2 = PluginType.Player;
        }
        return new C1645920sp9(pluginType2);
    }

    @Override // X.InterfaceC21215117tS
    public final Pair<Boolean, String> loadLibraryV2(int i, Context context, String str, String str2, ClassLoader classLoader) {
        return ((IHostPlugin) ServiceManager.LJIIJ(IHostPlugin.class)).loadLibraryV2(i, context, str, str2, classLoader);
    }
}
