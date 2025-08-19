package com.alibaba.gaiax.api;

import com.alibaba.gaiax.render.view.GXIViewBindData;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public interface GXICustomViewBindData extends GXIViewBindData {

    public static final class DefaultImpls {
        public static void onBindData(GXICustomViewBindData gXICustomViewBindData, JSONObject jSONObject) {
        }
    }

    @Override // com.alibaba.gaiax.render.view.GXIViewBindData
    void onBindData(JSONObject jSONObject);
}
