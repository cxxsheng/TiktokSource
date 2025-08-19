package com.bytedance.android.btm.api.tool;

/* loaded from: classes21.dex */
public final class ToolNetRequestModel {
    public final Object body;
    public final String method;
    public final String path;

    public final Object getBody() {
        return this.body;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPath() {
        return this.path;
    }

    public ToolNetRequestModel(String str, Object obj, String str2) {
        this.path = str;
        this.body = obj;
        this.method = str2;
    }
}
