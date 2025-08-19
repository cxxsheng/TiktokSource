package X;

import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320431FlW<T> implements SPILoadTask<T> {
    public final Class<T> LIZ;
    public final PluginLoadTask LIZIZ;

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask, com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final C2320431FlW LIZ() {
        this.LIZIZ.LIZ();
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final void LIZJ() {
        this.LIZIZ.LIZJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask
    public final C2320431FlW ui() {
        this.LIZIZ.LJFF(null);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LIZ() {
        this.LIZIZ.LIZ();
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final /* bridge */ /* synthetic */ PluginLoadTask addOnFail(PluginLoadFailCallback pluginLoadFailCallback) {
        addOnFail(pluginLoadFailCallback);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final /* bridge */ /* synthetic */ PluginLoadTask addOnSuccess(PluginLoadSuccessCallback pluginLoadSuccessCallback) {
        LJI(pluginLoadSuccessCallback);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LIZIZ(boolean z) {
        this.LIZIZ.LIZIZ(z);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LJFF(InterfaceC1301460jrZ interfaceC1301460jrZ) {
        this.LIZIZ.LJFF(interfaceC1301460jrZ);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask, com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final C2320431FlW LIZIZ(boolean z) {
        this.LIZIZ.LIZIZ(z);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LIZLLL(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZIZ.LIZLLL(executor);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LJ(String pluginPackageName) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        this.LIZIZ.LJ(pluginPackageName);
        return this;
    }

    public final C2320431FlW LJI(PluginLoadSuccessCallback success) {
        Intrinsics.checkNotNullParameter(success, "success");
        this.LIZIZ.addOnSuccess(success);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask, com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final C2320431FlW addOnFail(PluginLoadFailCallback fail) {
        Intrinsics.checkNotNullParameter(fail, "fail");
        this.LIZIZ.addOnFail(fail);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask
    public final SPILoadTask<T> addOnSuccess(final ServiceLoadSuccessCallback<T> successBlock) {
        Intrinsics.checkNotNullParameter(successBlock, "successBlock");
        this.LIZIZ.addOnSuccess(new PluginLoadSuccessCallback(this) { // from class: X.1FlX
            public final /* synthetic */ C2320431FlW<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                PluginMonitorEntrance.LIZIZ(this.LIZ.LIZ, "hive_load_sevice");
                successBlock.onSuccess(ServiceManager.get().getServiceForReal(this.LIZ.LIZ), str);
            }
        });
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final void justPrepare(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZIZ.justPrepare(track);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final void requireByUser(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZIZ.requireByUser(track);
    }

    public C2320431FlW(Class<T> clz, PluginLoadTask realTask) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(realTask, "realTask");
        this.LIZ = clz;
        this.LIZIZ = realTask;
    }
}
