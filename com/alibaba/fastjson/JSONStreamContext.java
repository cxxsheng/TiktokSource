package com.alibaba.fastjson;

/* loaded from: classes49.dex */
public class JSONStreamContext {
    public final JSONStreamContext parent;
    public int state;

    public JSONStreamContext(JSONStreamContext jSONStreamContext, int i) {
        this.parent = jSONStreamContext;
        this.state = i;
    }
}
