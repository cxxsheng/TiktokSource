package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class MultiLinkScriptInfo {

    @SerializedName("duration")
    public long duration;

    @SerializedName("name")
    public String name;

    @SerializedName("script")
    public String script;

    public final long getDuration() {
        return this.duration;
    }

    public final String getName() {
        return this.name;
    }

    public final String getScript() {
        return this.script;
    }

    public MultiLinkScriptInfo() {
        this(null, 0L, null);
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setScript(String str) {
        this.script = str;
    }

    public MultiLinkScriptInfo(String str, long j, String str2) {
        this.name = str;
        this.duration = j;
        this.script = str2;
    }
}
