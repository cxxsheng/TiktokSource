package com.bytedance.android.ec.window.base.common.floatelement;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowCartEntryConfig implements Serializable {

    @SerializedName("jump_url")
    public String jumpUrl;

    public final WindowCartEntryConfig copy(String str) {
        return new WindowCartEntryConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WindowCartEntryConfig) && Intrinsics.areEqual(this.jumpUrl, ((WindowCartEntryConfig) obj).jumpUrl);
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
        sb.append("WindowCartEntryConfig(jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public WindowCartEntryConfig() {
        this(null);
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public WindowCartEntryConfig(String str) {
        this.jumpUrl = str;
    }
}
