package com.bytedance.android.livesdk.end;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SafeCardInfo extends CommonLiveEndData {

    @SerializedName("data")
    public String data;

    @SerializedName("template")
    public String template;

    public final SafeCardInfo copy(String str, String str2) {
        return new SafeCardInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeCardInfo)) {
            return false;
        }
        SafeCardInfo safeCardInfo = (SafeCardInfo) obj;
        return Intrinsics.areEqual(this.template, safeCardInfo.template) && Intrinsics.areEqual(this.data, safeCardInfo.data);
    }

    public int hashCode() {
        String str = this.template;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.data;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeCardInfo(template=");
        sb.append(this.template);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final String getTemplate() {
        return this.template;
    }

    public SafeCardInfo() {
        this(null, null);
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setTemplate(String str) {
        this.template = str;
    }

    public SafeCardInfo(String str, String str2) {
        this.template = str;
        this.data = str2;
    }
}
