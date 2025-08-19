package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.FetchSessionInfoResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PG5, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PG5 extends C0Q0N<C0PG6, FetchSessionInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0PG4] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        JsonObject asJsonObject;
        C0PG6 params = (C0PG6) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getContext() instanceof FragmentActivity) {
            String strLIZ = params.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                JSONObject jSONObjectFetchSessionInfo = ((IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class)).fetchSessionInfo(strLIZ);
                if (jSONObjectFetchSessionInfo != null) {
                    FetchSessionInfoResultModel fetchSessionInfoResultModel = new FetchSessionInfoResultModel();
                    fetchSessionInfoResultModel.LIZ(FetchSessionInfoResultModel.Code.Success);
                    ?? r5 = new Object() { // from class: X.0PG4

                        @SerializedName("info")
                        public JsonObject LIZ;

                        public final void LIZ(JsonObject jsonObject) {
                            this.LIZ = jsonObject;
                        }
                    };
                    try {
                        JsonElement jsonElement = C0E5W.LIZLLL.parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectFetchSessionInfo));
                        if (jsonElement != null) {
                            asJsonObject = jsonElement.getAsJsonObject();
                        } else {
                            asJsonObject = null;
                        }
                        r5.LIZ(asJsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.fet27", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        finishWithFailure(new Throwable("no session info"));
                    }
                    fetchSessionInfoResultModel.LIZIZ(r5);
                    finishWithResult(fetchSessionInfoResultModel);
                    return;
                }
                new ALambdaS846S0100000_15(this, 266);
                return;
            }
            finishWithFailure(new Throwable("no input key"));
        }
    }
}
