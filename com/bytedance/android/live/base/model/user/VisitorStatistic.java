package com.bytedance.android.live.base.model.user;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class VisitorStatistic {

    @SerializedName("last_visitor_count")
    @IgnoreProtoDecode
    public long lastVisitorCount;

    @SerializedName("visitor_count")
    @IgnoreProtoDecode
    public long visitorCount;
}
