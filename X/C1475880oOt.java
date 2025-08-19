package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475880oOt extends BaseOpenMethod<JSONObject> {
    public final CloudExecutor h;
    public final Context i;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "login";
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(JSONObject jSONObject, CallContext context) throws JSONException {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zOptBoolean = params.optBoolean("force", true);
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            ALogger.i("UserLoginMethod_callLogin", "login start");
            C1476000oP5.LIZ(new ALambdaS914S0100000_30(this, 601), this.h, new ALambdaS967S0100000_30(this, 40));
        } else {
            if (zOptBoolean) {
                InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                Context context2 = this.i;
                MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
                builder.setSource("live_open_platform");
                builder.setFromType(-1);
                Disposable disposableSubscribe = interfaceC1485280oe3User.login(context2, builder.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 599), 261), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 600), 261));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                LJIIIIZZ(disposableSubscribe);
                return;
            }
            LJIILIIL(OpenApiErrorInfo.NOT_LOGIN, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1475880oOt(PluginContext pluginContext, CloudExecutor cloudExecutor, Context _context, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(cloudExecutor, "cloudExecutor");
        Intrinsics.checkNotNullParameter(_context, "_context");
        this.h = cloudExecutor;
        this.i = _context;
    }
}
