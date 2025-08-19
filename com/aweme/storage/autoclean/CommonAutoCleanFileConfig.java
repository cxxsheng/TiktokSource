package com.aweme.storage.autoclean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class CommonAutoCleanFileConfig {

    @SerializedName("expire")
    public Long expire = 100L;

    @SerializedName("file_separator")
    public String fileSeparator = "";

    @SerializedName("operate")
    public Integer operate = 0;

    @SerializedName("target")
    public Integer target = 0;

    public final Long getExpire() {
        return this.expire;
    }

    public final String getFileSeparator() {
        return this.fileSeparator;
    }

    public final Integer getOperate() {
        return this.operate;
    }

    public final Integer getTarget() {
        return this.target;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonAutoCleanFileConfig(expire=");
        sb.append(this.expire);
        sb.append(", operate=");
        sb.append(this.operate);
        sb.append(", fileSeparator=");
        sb.append(this.fileSeparator);
        sb.append(", target=");
        sb.append(this.target);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setExpire(Long l) {
        this.expire = l;
    }

    public final void setFileSeparator(String str) {
        this.fileSeparator = str;
    }

    public final void setOperate(Integer num) {
        this.operate = num;
    }

    public final void setTarget(Integer num) {
        this.target = num;
    }
}
