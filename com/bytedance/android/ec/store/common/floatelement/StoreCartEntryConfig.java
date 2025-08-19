package com.bytedance.android.ec.store.common.floatelement;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class StoreCartEntryConfig implements Serializable {

    @SerializedName("jump_url")
    public String jumpUrl;

    public final StoreCartEntryConfig copy(String str) {
        return new StoreCartEntryConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StoreCartEntryConfig) && Intrinsics.areEqual(this.jumpUrl, ((StoreCartEntryConfig) obj).jumpUrl);
    }

    public int hashCode() {
        String str = this.jumpUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreCartEntryConfig(jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public StoreCartEntryConfig() {
        this(null);
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public StoreCartEntryConfig(String str) {
        this.jumpUrl = str;
    }
}
