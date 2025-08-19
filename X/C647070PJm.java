package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.UploadGameCPImageResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647070PJm extends AbstractC667160PzT<C647100PJp, UploadGameCPImageResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0PJn] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        C647100PJp params = (C647100PJp) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("uploadGameCPImage", json);
        try {
            ArrayList arrayList = new ArrayList();
            final C647110PJq c647110PJq = new C647110PJq();
            List<C647120PJr> listLIZ = params.LIZ();
            if (listLIZ != null) {
                for (C647120PJr c647120PJr : listLIZ) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", c647120PJr.LIZ());
                    jSONObject.put("raw_data_url", c647120PJr.LIZIZ());
                    arrayList.add(jSONObject);
                }
            }
            if (arrayList.isEmpty()) {
                UploadGameCPImageResultModel uploadGameCPImageResultModel = new UploadGameCPImageResultModel();
                uploadGameCPImageResultModel.LIZ(UploadGameCPImageResultModel.Code.Success);
                uploadGameCPImageResultModel.LIZIZ(null);
                finishWithResult(uploadGameCPImageResultModel);
            }
            final ArrayList arrayList2 = new ArrayList();
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != 0) {
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iGameCPService.S(context2, arrayList, new InterfaceC647190PJy() { // from class: X.0PJn
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v6, types: [X.0PJo, java.lang.Object] */
                    @Override // X.InterfaceC647190PJy
                    public final void onSuccess(JSONArray jsonArray) {
                        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
                        ArrayList<C647090PJo> arrayList3 = arrayList2;
                        int length = jsonArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jsonArray, i);
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                            String strOptString = jSONObject2.optString("key");
                            String strOptString2 = jSONObject2.optString("uri");
                            ?? r0 = new Object() { // from class: X.0PJo

                                @SerializedName("uri")
                                public String LIZ;

                                @SerializedName("width")
                                public Number LIZIZ;

                                @SerializedName("height")
                                public Number LIZJ;

                                @SerializedName("key")
                                public String LIZLLL;

                                public final void LIZ(String str) {
                                    this.LIZLLL = str;
                                }

                                public final void LIZIZ(String str) {
                                    this.LIZ = str;
                                }
                            };
                            r0.LIZ(strOptString);
                            r0.LIZIZ(strOptString2);
                            arrayList3.add(r0);
                        }
                        c647110PJq.LIZ(arrayList2);
                        C647070PJm c647070PJm = this;
                        UploadGameCPImageResultModel uploadGameCPImageResultModel2 = new UploadGameCPImageResultModel();
                        C647110PJq c647110PJq2 = c647110PJq;
                        uploadGameCPImageResultModel2.LIZ(UploadGameCPImageResultModel.Code.Success);
                        uploadGameCPImageResultModel2.LIZIZ(c647110PJq2);
                        c647070PJm.finishWithResult(uploadGameCPImageResultModel2);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.gam93", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            UploadGameCPImageResultModel uploadGameCPImageResultModel2 = new UploadGameCPImageResultModel();
            uploadGameCPImageResultModel2.LIZ(UploadGameCPImageResultModel.Code.Failed);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("error_reason", "client crash");
            uploadGameCPImageResultModel2.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            finishWithResult(uploadGameCPImageResultModel2);
        }
    }
}
