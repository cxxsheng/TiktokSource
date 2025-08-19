package com.bytedance.android.ec.common.api.gotolive;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IECLiveSchemaBuilder {
    IECLiveSchemaBuilder addBaseSchema(Uri uri);

    IECLiveSchemaBuilder addBaseSchema(String str);

    IECLiveSchemaBuilder addECOMLiveParams(Map<String, String> map);

    IECLiveSchemaBuilder addECOMLiveParams(JSONObject jSONObject);

    IECLiveSchemaBuilder addQuery(Map<String, String> map);

    IECLiveSchemaBuilder addQuery(JSONObject jSONObject);

    String build();

    Map<String, String> buildECOMLiveParams(Map<String, String> map);

    JSONObject buildECOMLiveParams(JSONObject jSONObject);

    void hookECOMLiveParams(String str, Bundle bundle);

    String open(Context context);
}
