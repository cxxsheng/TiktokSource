package X;

import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.runtime.LaunchMode;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475110oNe extends BaseOpenMethod<C1475130oNg> {
    public final InterfaceC1474990oNS h;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "request";
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x012a, code lost:
    
        if (r2 < 256) goto L54;
     */
    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C1475130oNg r16, com.bytedance.ies.web.jsbridge2.CallContext r17) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1475110oNe.LJIIIZ(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1475110oNe(PluginContext pluginContext, InterfaceC1474990oNS openNetworkExecutor, LaunchMode launchMode, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(openNetworkExecutor, "openNetworkExecutor");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        this.h = openNetworkExecutor;
    }
}
