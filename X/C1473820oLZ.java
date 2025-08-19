package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.auth.OpenBaseAuthService;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.bdp.live.livecontainer.sonicgame.AuthResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473820oLZ extends BaseOpenMethod<JSONObject> {
    public final String h;
    public final long i;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "getUserInfoV2";
    }

    public static JSONObject LJIJ(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AuthResult authResult = (AuthResult) it.next();
                jSONObject.put(authResult.getAuthScope(), authResult.getAuthResult());
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.ope9.get97", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(JSONObject params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on call, params: ");
        sb.append(params);
        C1465310o7q.LJFF("GetUserInfoV2Method", StringBuilderCache.release(sb));
        OpenBaseAuthService openBaseAuthService = (OpenBaseAuthService) this.b.getService(OpenBaseAuthService.class);
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        Disposable disposableSubscribe = ((OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class)).getUserInfoV2(this.h, this.i).compose(new C1431060nEb(this.b, "/webcast/openapi/user/unencrypted_info/mine", null)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(openBaseAuthService, this, 67), 277), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 567), 277));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1473820oLZ(PluginContext pluginContext, String appId, long j, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.h = appId;
        this.i = j;
    }
}
