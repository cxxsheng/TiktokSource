package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.livehostapi.business.IHostWMiniGameInitializer;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.minigame_api.host.HostDependInterface;
import com.ss.android.minigame_api.host.InstallGameInsidePkgCallback;
import com.ss.android.minigame_api.plugin.MinigameLitePlugin;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ID9, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ID9 implements IHostWMiniGameInitializer {
    public boolean a;

    @Override // com.bytedance.android.livehostapi.business.IHostWMiniGameInitializer
    public final void init() {
        if (this.a) {
            return;
        }
        MinigameLitePlugin minigameLitePlugin = MinigameLitePlugin.INSTANCE;
        minigameLitePlugin.initHostService(new HostDependInterface() { // from class: X.1IDA
            @Override // com.ss.android.minigame_api.host.HostDependInterface
            public final boolean canAsyncUpdatePkg(String appId) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                return true;
            }

            @Override // com.ss.android.minigame_api.host.HostDependInterface
            public final String getLogTag() {
                return "liveWWiniGame";
            }

            @Override // com.ss.android.minigame_api.host.HostDependInterface
            public final void installInsidePkg(String appId, InstallGameInsidePkgCallback callback) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.ss.android.minigame_api.host.HostDependInterface
            public final boolean isUseInsidePkg(String appId) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                return false;
            }
        });
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        minigameLitePlugin.initMinigame((Application) applicationContext);
        this.a = true;
    }
}
