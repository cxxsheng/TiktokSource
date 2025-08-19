package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy;
import com.ss.android.ugc.aweme.plugin.common.service.IPluginEntrance;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319051FjI implements PluginLoadTask {
    public final String LIZ;
    public InterfaceC1301460jrZ LIZIZ;
    public int LIZJ;
    public final List<PluginLoadSuccessCallback> LIZLLL;
    public final List<PluginLoadFailCallback> LJ;
    public Executor LJFF;
    public Executor LJI;
    public List<String> LJII;
    public boolean LJIIIIZZ;

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LIZ() {
        ExecutorC780570Ucu executor = new Executor() { // from class: X.0Ucu
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                ThreadUtils.runOnUiThread(runnable);
            }
        };
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LJI = executor;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("_undefine_prepare_track");
        justPrepare(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LIZIZ(boolean z) {
        this.LJIIIIZZ = z;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LJFF(InterfaceC1301460jrZ interfaceC1301460jrZ) {
        this.LIZIZ = interfaceC1301460jrZ;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LIZLLL(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LJFF = executor;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask addOnFail(PluginLoadFailCallback fail) {
        Intrinsics.checkNotNullParameter(fail, "fail");
        ((ArrayList) this.LJ).add(fail);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask addOnSuccess(PluginLoadSuccessCallback success) {
        Intrinsics.checkNotNullParameter(success, "success");
        ((ArrayList) this.LIZLLL).add(success);
        return this;
    }

    public C2319051FjI(String targetPluginPackageName) {
        Intrinsics.checkNotNullParameter(targetPluginPackageName, "targetPluginPackageName");
        this.LIZ = targetPluginPackageName;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final PluginLoadTask LJ(String pluginPackageName) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        if (this.LJII == null) {
            this.LJII = new ArrayList();
        }
        List<String> list = this.LJII;
        if (list != null) {
            list.add(pluginPackageName);
        }
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final void justPrepare(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        IPluginEntrance.LIZ.getClass();
        C2319091FjM.LIZ().LIZ(new LoadStrategy(this.LIZ, this.LJII, this, false, track));
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    public final void requireByUser(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        IPluginEntrance.LIZ.getClass();
        C2319091FjM.LIZ().LIZ(new LoadStrategy(this.LIZ, this.LJII, this, true, track));
    }
}
