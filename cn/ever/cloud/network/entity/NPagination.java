package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NPagination {

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("next")
    public final String next;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNext() {
        return this.next;
    }

    public NPagination(String next, boolean z) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.next = next;
        this.hasMore = z;
    }
}
