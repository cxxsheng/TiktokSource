package com.bytedance.android.ec.core.monitor;

import android.net.Uri;
import com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECDetailParamsCheckHelper {
    public static final ECDetailParamsCheckHelper INSTANCE = new ECDetailParamsCheckHelper();

    public final void checkDetailParams(Uri uri, String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(scene, "scene");
        String queryParameter = uri.getQueryParameter("source_page");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("promotion_id");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("ecom_entrance_form");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        String queryParameter4 = uri.getQueryParameter("ecom_group_type");
        if (queryParameter4 != null) {
            str = queryParameter4;
        }
        List<ECSchemaCheckHelper.CheckParam> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new ECSchemaCheckHelper.CheckParam("promotion_id", "presence"), new ECSchemaCheckHelper.CheckParam("source_page", "presence"));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("promotion_id", queryParameter2);
        jSONObject.put("source_page", queryParameter);
        jSONObject.put("ecom_entrance_form", queryParameter3);
        jSONObject.put("ecom_group_type", str);
        ECSchemaCheckHelper eCSchemaCheckHelper = ECSchemaCheckHelper.INSTANCE;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        eCSchemaCheckHelper.checkSchemaParamsDetail(string, scene, jSONObject, listMutableListOf);
    }

    public final void checkStoreParams(String str, String scene, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("entrance_location");
            JSONObject jSONObject = new JSONObject();
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("enter_method", str2);
            jSONObject.put("entrance_location", queryParameter);
            if (Intrinsics.areEqual(scene, "enter_shop")) {
                String queryParameter2 = uri.getQueryParameter("uid");
                if (queryParameter2 == null || queryParameter2.length() == 0) {
                    ECBusinessMonitor.INSTANCE.monitorSchemaErrorDetail("uid", "presence", null, scene, jSONObject);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(scene, "enter_store")) {
                return;
            }
            String queryParameter3 = uri.getQueryParameter("sec_shop_id");
            if (queryParameter3 != null && queryParameter3.length() != 0) {
                return;
            }
            ECBusinessMonitor.INSTANCE.monitorSchemaErrorDetail("sec_shop_id", "presence", null, scene, jSONObject);
        }
    }

    public final void checkRankParams(String str, String scene, String packLogId, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(packLogId, "packLogId");
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            return;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("rank_id");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.length() == 0) {
            ECBusinessMonitor eCBusinessMonitor = ECBusinessMonitor.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rank_schema", str);
            jSONObject.put("pack_log_id", packLogId);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("feed_log_id", str2);
            eCBusinessMonitor.monitorSchemaErrorDetail("rank_id", "presence", null, scene, jSONObject);
        }
    }

    public final void checkLiveParams(String str, String promotionId, String scene, String packLogId, String feedLogId) throws JSONException {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(packLogId, "packLogId");
        Intrinsics.checkNotNullParameter(feedLogId, "feedLogId");
        if (str == null || str.length() == 0) {
            ECBusinessMonitor eCBusinessMonitor = ECBusinessMonitor.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("promotion_id", promotionId);
            jSONObject.put("pack_log_id", packLogId);
            jSONObject.put("feed_log_id", feedLogId);
            eCBusinessMonitor.monitorSchemaErrorDetail("live_scheme", "presence", null, scene, jSONObject);
        }
    }
}
