package com.alibaba.gaiax.model;

import android.view.View;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class GXGesture {
    public JSONObject eventParams;
    public String gestureType = "tap";
    public Integer index;
    public String nodeId;
    public GXTemplateItem templateItem;
    public View view;

    public final JSONObject getEventParams() {
        return this.eventParams;
    }

    public final String getGestureType() {
        return this.gestureType;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final GXTemplateItem getTemplateItem() {
        return this.templateItem;
    }

    public final View getView() {
        return this.view;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXGesture(gestureType='");
        sb.append(this.gestureType);
        sb.append("', view=");
        sb.append(this.view);
        sb.append(", nodeId=");
        sb.append(this.nodeId);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", eventParams=");
        sb.append(this.eventParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setEventParams(JSONObject jSONObject) {
        this.eventParams = jSONObject;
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

    public final void setView(View view) {
        this.view = view;
    }

    public final void setGestureType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gestureType = str;
    }
}
