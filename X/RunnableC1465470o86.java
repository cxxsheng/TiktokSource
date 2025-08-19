package X;

import com.bytedance.android.live.broadcastgame.opengame.runtime.AudiencePluginRuntime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0o86, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class RunnableC1465470o86 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AudiencePluginRuntime a;
    public final /* synthetic */ Map<String, String> b;

    public RunnableC1465470o86(AudiencePluginRuntime audiencePluginRuntime, Map<String, String> map) {
        this.a = audiencePluginRuntime;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1465310o7q.LJFF("AudiencePluginRuntime", "show plugin checked");
        super/*com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime*/.LJIIIZ(this.b);
    }
}
