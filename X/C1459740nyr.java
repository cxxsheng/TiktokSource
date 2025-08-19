package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.context.InteractToolsBaseContext;
import com.bytedance.android.live.broadcast.network.InteractToolsNetWorkUtils;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459740nyr implements InterfaceC1460000nzH {
    public final InteractToolsBaseContext LIZ;

    public C1459740nyr(InteractToolsBaseContext interactToolsContext) {
        Intrinsics.checkNotNullParameter(interactToolsContext, "interactToolsContext");
        this.LIZ = interactToolsContext;
    }

    @Override // X.InterfaceC1460000nzH
    public final C1459990nzG executeSync(JSONObject jSONObject) {
        return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
    }

    public static void LIZIZ(String str, C1HIP c1hip) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 9001);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request parameter(");
        sb.append(str);
        sb.append(") error");
        jSONObject2.put("message", StringBuilderCache.release(sb));
        jSONObject.put("error", jSONObject2);
        c1hip.LIZ(C1459980nzF.LIZIZ(jSONObject));
    }

    public static boolean LIZLLL(String str, C1HIP c1hip) throws JSONException {
        List<String> runningPluginIds;
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null && (runningPluginIds = iInteractPluginService.getRunningPluginIds()) != null && runningPluginIds.contains(str)) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 9002);
        jSONObject2.put("message", "mini program is not started");
        jSONObject.put("error", jSONObject2);
        c1hip.LIZ(C1459980nzF.LIZIZ(jSONObject));
        return true;
    }

    @Override // X.InterfaceC1460000nzH
    public final void LIZ(JSONObject jSONObject, C1HIP c1hip) throws JSONException {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("method");
            if (strOptString == null) {
                LIZIZ("method", c1hip);
                return;
            }
            String strOptString2 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            if (strOptString2 == null) {
                LIZIZ(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c1hip);
                return;
            }
            String strOptString3 = jSONObject.optString(Constants.APP_ID);
            if (strOptString3 == null) {
                LIZIZ(Constants.APP_ID, c1hip);
                return;
            }
            String strOptString4 = jSONObject.optString("params");
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            if (Intrinsics.areEqual(strOptString, FetchV3Method.METHOD_GET)) {
                if (LIZLLL(strOptString3, c1hip)) {
                    return;
                }
                String roomId = String.valueOf(this.LIZ.e);
                InteractToolsBaseContext interactToolsBaseContext = this.LIZ;
                Lazy lazy = InteractToolsNetWorkUtils.LIZ;
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Disposable disposableSubscribe = InteractToolsNetWorkUtils.LIZ().getLiveData(strOptString2, strOptString3, roomId, strOptString4, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(c1hip, 7), 86), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, c1hip, 9), 86));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                interactToolsBaseContext.LIZ(disposableSubscribe);
                return;
            }
            if (!Intrinsics.areEqual(strOptString, "post") || LIZLLL(strOptString3, c1hip)) {
                return;
            }
            String roomId2 = String.valueOf(this.LIZ.e);
            InteractToolsBaseContext interactToolsBaseContext2 = this.LIZ;
            Lazy lazy2 = InteractToolsNetWorkUtils.LIZ;
            Intrinsics.checkNotNullParameter(roomId2, "roomId");
            Disposable disposableSubscribe2 = InteractToolsNetWorkUtils.LIZ().postLiveData(strOptString2, strOptString3, roomId2, strOptString4, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(c1hip, 8), 86), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, c1hip, 10), 86));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            interactToolsBaseContext2.LIZ(disposableSubscribe2);
        }
    }

    public final void LIZJ(Throwable th, String str, InterfaceC1459660nyj interfaceC1459660nyj) {
        CustomApiServerException customApiServerException;
        String xTtLogId;
        JSONObject jSONObject = new JSONObject();
        if ((th instanceof CustomApiServerException) && (customApiServerException = (CustomApiServerException) th) != null && (xTtLogId = customApiServerException.getXTtLogId()) != null) {
            jSONObject.put("logID", xTtLogId);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", C1428350nAE.LIZ(th));
        jSONObject2.put("message", th.getMessage());
        jSONObject.put("error", jSONObject2);
        if (interfaceC1459660nyj != null) {
            interfaceC1459660nyj.LIZ(C1459980nzF.LIZIZ(jSONObject));
        }
    }
}
