package X;

import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474560oMl extends BaseOpenMethod<JSONObject> {
    public final String h;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "getCounterRank";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1474560oMl(PluginContext pluginContext, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.h = "GetCounterRankMethod";
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("counter_id", "0");
        InterfaceC1474600oMp interfaceC1474600oMp = (InterfaceC1474600oMp) C1486650ogG.LIZJ(InterfaceC1474600oMp.class);
        String str = this.b.getPluginInfo().LIZIZ;
        Intrinsics.checkNotNull(strOptString);
        interfaceC1474600oMp.LJJLI(str, strOptString, new C1474700oMz(this));
    }
}
