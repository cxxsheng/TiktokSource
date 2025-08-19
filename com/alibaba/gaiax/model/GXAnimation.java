package com.alibaba.gaiax.model;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXAnimation {
    public static final Companion Companion = new Companion();
    public JSONObject animationParams;
    public String nodeId;
    public String state;
    public View view;

    public static final class Companion {
    }

    public final JSONObject getAnimationParams() {
        return this.animationParams;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final String getState() {
        return this.state;
    }

    public final View getView() {
        return this.view;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXAnimation(type=");
        sb.append(this.state);
        sb.append(", nodeId=");
        sb.append(this.nodeId);
        sb.append(", targetView=");
        sb.append(this.view);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAnimationParams(JSONObject jSONObject) {
        this.animationParams = jSONObject;
    }

    public final void setNodeId(String str) {
        this.nodeId = str;
    }

    public final void setState(String str) {
        this.state = str;
    }

    public final void setView(View view) {
        this.view = view;
    }
}
