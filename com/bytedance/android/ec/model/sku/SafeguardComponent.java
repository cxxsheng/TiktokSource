package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SafeguardComponent implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ContentInfo> contents;

    @SerializedName("headers")
    public final List<ContentInfo> headers;

    public final SafeguardComponent copy(List<ContentInfo> list, List<ContentInfo> list2) {
        return new SafeguardComponent(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeguardComponent)) {
            return false;
        }
        SafeguardComponent safeguardComponent = (SafeguardComponent) obj;
        return Intrinsics.areEqual(this.headers, safeguardComponent.headers) && Intrinsics.areEqual(this.contents, safeguardComponent.contents);
    }

    public int hashCode() {
        List<ContentInfo> list = this.headers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ContentInfo> list2 = this.contents;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeguardComponent(headers=");
        sb.append(this.headers);
        sb.append(", contents=");
        sb.append(this.contents);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ContentInfo> getContents() {
        return this.contents;
    }

    public final List<ContentInfo> getHeaders() {
        return this.headers;
    }

    public SafeguardComponent() {
        this(null, null);
    }

    public SafeguardComponent(List<ContentInfo> list, List<ContentInfo> list2) {
        this.headers = list;
        this.contents = list2;
    }
}
