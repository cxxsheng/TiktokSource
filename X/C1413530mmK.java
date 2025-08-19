package X;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413530mmK extends AbstractC1412540mkj<C1413540mmL, C1413330mm0> {
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0mm0, java.lang.Object] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean z;
        C1413540mmL params = (C1413540mmL) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r9 = new IResultModel() { // from class: X.0mm0

            @SerializedName("code")
            public Number LIZ;

            @SerializedName("data")
            public JsonObject LIZIZ;

            @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
            public final String empty() {
                return IResultModel.DefaultImpls.empty(this);
            }

            public final void LIZ(Number number) {
                this.LIZ = number;
            }

            public final void LIZIZ(JsonObject jsonObject) {
                this.LIZIZ = jsonObject;
            }
        };
        JsonObject jsonObject = new JsonObject();
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            r9.LIZ(1);
            jsonObject.addProperty("error_msg", "creative_id is invalid");
            r9.LIZIZ(jsonObject);
            finishWithResult(r9);
            return;
        }
        HashMap map = new HashMap();
        map.put("value", params.LIZIZ());
        map.put("log_extra", params.LJFF());
        if (params.LIZJ() != null) {
            try {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonHelper.get(), params.LIZJ());
                Iterator<String> itKeys = jSONObjectAnyToJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectAnyToJSONObject.get(next).toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.sen40", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.d("Live-SendAdLogMethod", String.valueOf(e.getMessage()));
            }
        }
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
        String strLJII = params.LJII();
        String strLJ = params.LJ();
        Mob.Extra extraObtain = Mob.Extra.obtain();
        if (!TextUtils.isEmpty(params.LJI())) {
            extraObtain.put("refer", params.LJI());
        }
        if (!TextUtils.isEmpty(params.LIZ())) {
            extraObtain.put("category", params.LIZ());
        }
        if (!TextUtils.isEmpty(params.LIZLLL())) {
            extraObtain.put("ext_value", params.LIZLLL());
        }
        extraObtain.putAll(map);
        iLiveDouPlusService.logEvent(true, strLJII, strLJ, extraObtain.map());
        r9.LIZ(1);
        jsonObject.addProperty("error_msg", "success");
        r9.LIZIZ(jsonObject);
        finishWithResult(r9);
    }
}
