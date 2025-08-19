package com.alibaba.alibclinkpartner.simple.data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class ALSLSimpleUri implements Serializable {
    public String action;
    public String backUrl;
    public String bcFlSrc;
    public String degradeH5Url;
    public ALSLdegradeType degradeType = ALSLdegradeType.H5;
    public Map<String, Object> extraParam = new HashMap();
    public String module;
    public String packageName;
    public String url;

    public enum ALSLdegradeType {
        NONE,
        H5,
        Download
    }
}
