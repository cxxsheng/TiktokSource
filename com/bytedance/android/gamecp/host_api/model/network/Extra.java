package com.bytedance.android.gamecp.host_api.model.network;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;

@IgnoreProtoFieldCheck
/* loaded from: classes35.dex */
public class Extra {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("now")
    public long now;
}
