package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oMX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474420oMX extends BaseOpenMethod<JSONObject> {
    public final C1474650oMu h;
    public volatile boolean i;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "checkIndividualPlayer";
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(JSONObject params, CallContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.i) {
            LJIILIIL(OpenApiErrorInfo.EXCEED_FREQ_LIMIT, null);
            return;
        }
        this.i = true;
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        OpenGameApi openGameApi = (OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class);
        C1474650oMu c1474650oMu = this.h;
        Disposable disposableSubscribe = openGameApi.checkIndividualPlayer(c1474650oMu.LIZ, c1474650oMu.LIZIZ, true).compose(new C1431050nEa(this.b, "/webcast/openapi/business/individual/player/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 555), 263), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 556), 263));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1474420oMX(PluginContext pluginContext, C1474650oMu openApi, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(openApi, "openApi");
        this.h = openApi;
    }
}
