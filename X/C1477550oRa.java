package X;

import com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477550oRa implements InterfaceC1467410oBE, C07VH {
    public final XplayMonitorSession a;
    public final C1477730oRs b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        C1477730oRs c1477730oRs = this.b;
        c1477730oRs.b.clear();
        c1477730oRs.a = null;
        this.c.dispose();
    }

    public C1477550oRa(C1464610o6i newEnv, XplayMonitorSession monitorSession) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        this.a = monitorSession;
        this.b = new C1477730oRs();
        this.c = new CompositeDisposable();
    }
}
