package X;

import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.preview.v2.scene.abi.LiveModeJudgement;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0na6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444390na6 implements InterfaceC1444510naI {
    public final StartLiveScene a;
    public final PreviewSourceParam b;
    public LiveMode c;
    public final ArrayList<InterfaceC1444400na7> d;
    public final LiveModeJudgement e;

    @Override // X.InterfaceC1444510naI
    public final LiveMode Kx() {
        return this.c;
    }

    @Override // X.InterfaceC1445020nb7
    public final void qh1() {
        this.d.clear();
        if (StartPageAbConfig.LIZLLL()) {
            this.e.LIZJ.clear();
        }
    }

    @Override // X.InterfaceC1444510naI
    public final void NW(InterfaceC1444400na7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
    }

    @Override // X.InterfaceC1444510naI
    @Deprecated(message = "is private")
    public final void GP(LiveMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        LiveMode liveMode = this.c;
        if (liveMode == mode) {
            return;
        }
        this.c = mode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeLiveMode: from ");
        sb.append(liveMode);
        sb.append(" to ");
        sb.append(mode);
        ALogger.i("LiveModeManager", StringBuilderCache.release(sb));
        Iterator<InterfaceC1444400na7> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().G2(liveMode, mode);
        }
    }

    public C1444390na6(StartLiveScene startLiveScene, PreviewSourceParam previewSourceParam) {
        Intrinsics.checkNotNullParameter(startLiveScene, "startLiveScene");
        this.a = startLiveScene;
        this.b = previewSourceParam;
        this.d = new ArrayList<>();
        this.e = new LiveModeJudgement(this);
    }
}
