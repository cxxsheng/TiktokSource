package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import org.json.JSONObject;

/* renamed from: X.0x4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809340x4j implements DownloadCallback {
    public final /* synthetic */ ApiInvokeInfo LIZ;
    public final /* synthetic */ DownloadModel LIZIZ;
    public final /* synthetic */ C1809350x4k LIZJ;

    @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
    public final void onSuccess(JSONObject jSONObject) {
        C1809350x4k c1809350x4k = this.LIZJ;
        C1809410x4q c1809410x4q = new C1809410x4q();
        c1809410x4q.LIZ.put("data", jSONObject);
        c1809350x4k.callbackOk(c1809410x4q.LIZ);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
    public final void onDownloadTaskStateChanged(String str, JSONObject jSONObject) {
        this.LIZJ.onDxppTaskStateChanged(this.LIZ, this.LIZIZ.guid, str, jSONObject);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
    public final void onFailure(int i, String str) {
        if (i != 0) {
            if (i != 1) {
                this.LIZJ.callbackUnknownError("createDxppTask");
                return;
            } else {
                C1809350x4k c1809350x4k = this.LIZJ;
                c1809350x4k.callbackData(ApiCallbackData.Builder.createFail(c1809350x4k.getApiName(), "create task failure", 21300, 1, "F").build());
                return;
            }
        }
        this.LIZJ.callbackFeatureNotSupport();
    }

    public C1809340x4j(C1809350x4k c1809350x4k, ApiInvokeInfo apiInvokeInfo, DownloadModel downloadModel) {
        this.LIZJ = c1809350x4k;
        this.LIZ = apiInvokeInfo;
        this.LIZIZ = downloadModel;
    }
}
