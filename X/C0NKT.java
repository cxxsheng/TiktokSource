package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import org.json.JSONObject;

/* renamed from: X.0NKT, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NKT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        String appId = ECAppInfoService.INSTANCE.getAppId();
        if (appId == null) {
            appId = "";
        }
        PitayaCoreFactory.getCore(appId).runTask("ecom_store_rerank", new PTYTaskData(null), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.bytedance.android.shopping.store.utils.ECShopProductListPitayaManager$runTask$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JSONObject params;
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("product_list_pitaya");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runTask success? = ");
                sb.append(z);
                sb.append(" error = ");
                sb.append(pTYError);
                sb.append(", output = ");
                if (pTYTaskData != null) {
                    params = pTYTaskData.getParams();
                } else {
                    params = null;
                }
                sb.append(params);
                eCLoggerTag.i(StringBuilderCache.release(sb));
            }
        });
    }
}
