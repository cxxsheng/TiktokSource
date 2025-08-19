package com.byted.cast.linkcommon.cybergarage.upnp.xml;

import com.byted.cast.linkcommon.cybergarage.upnp.control.QueryListener;
import com.byted.cast.linkcommon.cybergarage.upnp.control.QueryResponse;

/* loaded from: classes43.dex */
public class StateVariableData extends NodeData {
    public QueryListener queryListener;
    public QueryResponse queryRes;
    public String value = "";

    public QueryListener getQueryListener() {
        return this.queryListener;
    }

    public QueryResponse getQueryResponse() {
        return this.queryRes;
    }

    public String getValue() {
        return this.value;
    }

    public void setQueryListener(QueryListener queryListener) {
        this.queryListener = queryListener;
    }

    public void setQueryResponse(QueryResponse queryResponse) {
        this.queryRes = queryResponse;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
