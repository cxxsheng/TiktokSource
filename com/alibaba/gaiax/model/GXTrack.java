package com.alibaba.gaiax.model;

import android.view.View;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXTrack {
    public Integer index;
    public String nodeId;
    public GXTemplateItem templateItem;
    public JSONObject trackParams;
    public View view;

    public final Integer getIndex() {
        return this.index;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final GXTemplateItem getTemplateItem() {
        return this.templateItem;
    }

    public final JSONObject getTrackParams() {
        return this.trackParams;
    }

    public final View getView() {
        return this.view;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXTrack(view=");
        sb.append(this.view);
        sb.append(", nodeId=");
        sb.append(this.nodeId);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setNodeId(String str) {
        this.nodeId = str;
    }

    public final void setTemplateItem(GXTemplateItem gXTemplateItem) {
        this.templateItem = gXTemplateItem;
    }

    public final void setTrackParams(JSONObject jSONObject) {
        this.trackParams = jSONObject;
    }

    public final void setView(View view) {
        this.view = view;
    }
}
