package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.msg.MessageState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DHQ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DHQ implements ILogger, InterfaceC2257431DHe, C1DHW, IMonitor {
    public final String a;
    public C1DHW b;
    public String c;
    public boolean d;
    public boolean e;
    public final ILogger f;
    public final IMonitor g;
    public final InterfaceC2257431DHe h;
    public final C1DKW i;
    public final InterfaceC2257451DHg j;

    @Override // X.InterfaceC2257431DHe
    public final boolean isRunning() {
        return this.h.isRunning();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
    public final void log(String str, String str2) {
        this.f.log(str, str2);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitor(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.g.monitor(str, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitorException(String str, Throwable th) {
        this.g.monitorException(str, th);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
    public final void monitorLatency(String str, long j, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.g.monitorLatency(str, j, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
    public final boolean supportDebugInfo() {
        return this.f.supportDebugInfo();
    }

    @Override // X.C1DHW
    public final void LIZ(List<? extends IMessage> list) {
        C1DHW c1dhw = this.b;
        if (c1dhw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageConsumer");
        }
        c1dhw.LIZ(list);
    }

    public C1DHQ(ILogger logger, IMonitor monitor, MessageState messageState, C1DKW taskScheduler, InterfaceC2257451DHg historyMessageConfig) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(messageState, "messageState");
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        Intrinsics.checkNotNullParameter(historyMessageConfig, "historyMessageConfig");
        this.f = logger;
        this.g = monitor;
        this.h = messageState;
        this.i = taskScheduler;
        this.j = historyMessageConfig;
        this.a = "0";
        this.c = "0";
        this.e = true;
    }
}
