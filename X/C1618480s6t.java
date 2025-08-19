package X;

import com.ss.ugc.live.sdk.message.interfaces.IDispatchController;
import com.ss.ugc.live.sdk.msg.dispatch.Dispatcher;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618480s6t extends C1DHJ implements IDispatchController {
    @Override // com.ss.ugc.live.sdk.message.interfaces.IDispatchController
    public final void setMaxBufferSizeWhenStop(int i) {
        this.f4690m.w = i;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IDispatchController
    public final void startDispatch(boolean z) {
        if (z) {
            if (isRunning()) {
                Dispatcher dispatcher = this.f4690m;
                C1618190s6Q.LIZJ(dispatcher.z, "start dispatch");
                dispatcher.f14181t.obtainMessage(204).sendToTarget();
                return;
            }
            this.f4690m.v = true;
            return;
        }
        Dispatcher dispatcher2 = this.f4690m;
        C1618190s6Q.LIZJ(dispatcher2.z, "start dispatch");
        dispatcher2.f14181t.obtainMessage(204).sendToTarget();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IDispatchController
    public final void stopDispatch(boolean z) {
        if (z) {
            if (isRunning()) {
                Dispatcher dispatcher = this.f4690m;
                C1618190s6Q.LIZJ(dispatcher.z, "stop dispatch");
                dispatcher.f14181t.obtainMessage(205).sendToTarget();
                return;
            }
            this.f4690m.v = false;
            return;
        }
        Dispatcher dispatcher2 = this.f4690m;
        C1618190s6Q.LIZJ(dispatcher2.z, "stop dispatch");
        dispatcher2.f14181t.obtainMessage(205).sendToTarget();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1618480s6t(C1DLE config, List plugins) {
        super(config, plugins);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        this.f4690m.v = false;
    }
}
