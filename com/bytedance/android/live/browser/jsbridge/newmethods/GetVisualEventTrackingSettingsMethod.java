package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.AbstractC1414900moX;
import X.C2238931CdM;
import com.bytedance.android.live.browser.jsbridge.base.GetVisualEventTrackingSettingsResultModel;
import com.bytedance.android.live.browser.jsbridge.newmethods.GetVisualEventTrackingSettingsMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class GetVisualEventTrackingSettingsMethod extends AbstractC1414900moX<JsonObject, GetVisualEventTrackingSettingsResultModel> {
    public static JsonArray a;

    public interface VirtualEventSettingsApi {
        public static final C2238931CdM LIZ = C2238931CdM.LIZ;

        @GET("/api/config/get_online_configs/")
        Call<JsonObject> getSettingsApi(@Query("appId") String str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1CYN] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1CdL] */
    public final void LJIIIIZZ(JsonArray jsonArray) {
        try {
            if (jsonArray == null) {
                finishWithFailure();
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            GetVisualEventTrackingSettingsResultModel getVisualEventTrackingSettingsResultModel = new GetVisualEventTrackingSettingsResultModel();
            getVisualEventTrackingSettingsResultModel.LIZ(GetVisualEventTrackingSettingsResultModel.Code.Success);
            ?? r1 = new Object() { // from class: X.1CdL

                @SerializedName("settings")
                public C1CYN LIZ;

                public final void LIZ(C1CYN c1cyn) {
                    this.LIZ = c1cyn;
                }
            };
            ?? r0 = new Object() { // from class: X.1CYN

                @SerializedName("data")
                public List<String> LIZ;

                public final void LIZ(List<String> list) {
                    this.LIZ = list;
                }
            };
            r0.LIZ(arrayList);
            r1.LIZ(r0);
            getVisualEventTrackingSettingsResultModel.LIZIZ(r1);
            finishWithResult(getVisualEventTrackingSettingsResultModel);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.get127", "fin1wsures", "java/lang/Exception", ProfileManager.VERSION);
            finishWithFailure(e);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonArray jsonArray = a;
        if (jsonArray != null) {
            LJIIIIZZ(jsonArray);
        } else {
            VirtualEventSettingsApi.LIZ.getClass();
            C2238931CdM.LIZIZ.getSettingsApi("1128").enqueue(new Callback<JsonObject>() { // from class: X.0aWh
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<JsonObject> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    this.a.finishWithFailure(t2);
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<JsonObject> call, SsResponse<JsonObject> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    JsonArray asJsonArray = response.body().getAsJsonArray("data");
                    this.a.LJIIIIZZ(asJsonArray);
                    GetVisualEventTrackingSettingsMethod.a = asJsonArray;
                }
            });
        }
    }
}
