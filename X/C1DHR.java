package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.msg.MessageState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DHR, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DHR implements InterfaceC2257431DHe, IMonitor {
    public C1DHC a;
    public final ILogger b;
    public final IMonitor c;
    public final InterfaceC2257431DHe d;
    public final C1DKW e;
    public final C20352314da f;
    public final Function0<C1DIQ> g;

    @Override // X.InterfaceC2257431DHe
    public final boolean isRunning() {
        return this.d.isRunning();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitor(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.c.monitor(str, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitorException(String str, Throwable th) {
        this.c.monitorException(str, th);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitorLatency(String str, long j, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.c.monitorLatency(str, j, jSONObject, jSONObject2, jSONObject3);
    }

    public final void LIZ(String str) {
        if (str != null) {
            ILogger iLogger = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ByteLink]");
            sb.append(str);
            C1618190s6Q.LIZ(iLogger, StringBuilderCache.release(sb));
        }
    }

    public final void LIZIZ(String str) {
        if (str != null) {
            ILogger iLogger = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ByteLink]");
            sb.append(str);
            C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
        }
    }

    public C1DHR(ILogger logger, IMonitor monitor, MessageState messageState, C1DKW taskScheduler, C20352314da publishCenter, Function0 configSupplier) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(messageState, "messageState");
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        Intrinsics.checkNotNullParameter(publishCenter, "publishCenter");
        Intrinsics.checkNotNullParameter(configSupplier, "configSupplier");
        this.b = logger;
        this.c = monitor;
        this.d = messageState;
        this.e = taskScheduler;
        this.f = publishCenter;
        this.g = configSupplier;
    }
}
