package com.alibaba.gaiax.model;

import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXTextData extends GXData {
    public JSONObject extendData;
    public JSONObject nodeData;
    public CharSequence text;

    public final JSONObject getExtendData() {
        return this.extendData;
    }

    public final JSONObject getNodeData() {
        return this.nodeData;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final void setExtendData(JSONObject jSONObject) {
        this.extendData = jSONObject;
    }

    public final void setNodeData(JSONObject jSONObject) {
        this.nodeData = jSONObject;
    }

    public final void setText(CharSequence charSequence) {
        this.text = charSequence;
    }
}
