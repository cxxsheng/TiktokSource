package com.bytedance.android.ec.core.clientai.feature.producer;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.pitaya.api.feature.store.PTYFeatureProducer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class BTMInfoFeaturePTYProducer extends PTYFeatureProducer {
    public static final BTMInfoFeaturePTYProducer INSTANCE = new BTMInfoFeaturePTYProducer();

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getGroupName() {
        return "btm_info";
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public float getNumericFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return 0.0f;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getStringFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return "";
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONArray getSeqFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return new JSONArray();
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONObject getDictFeature(String featureName, JSONObject jSONObject) {
        String btmShowId;
        String pageBtm;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if ("current_top_btm_info".equals(featureName)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmPageInfo btmPageInfo = btmSDK.getBtmPageInfo(PageFinder.via(btmSDK.getCurrentResumedPage()));
            JSONObject jSONObject2 = new JSONObject();
            String str = "";
            if (btmPageInfo == null || (btmShowId = btmPageInfo.getBtmShowId()) == null) {
                btmShowId = "";
            }
            KtSafeMethodExtensionKt.safePut(jSONObject2, "btm_show_id", btmShowId);
            if (btmPageInfo != null && (pageBtm = btmPageInfo.getPageBtm()) != null) {
                str = pageBtm;
            }
            KtSafeMethodExtensionKt.safePut(jSONObject2, "btm", str);
            return jSONObject2;
        }
        return new JSONObject();
    }
}
