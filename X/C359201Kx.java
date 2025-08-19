package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C359201Kx {

    @SerializedName("retry_content")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C359201Kx) && Intrinsics.areEqual(this.LIZ, ((C359201Kx) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIReplyRetryResponse(retryContent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C359201Kx() {
        this(null);
    }

    public C359201Kx(String str) {
        this.LIZ = str;
    }
}
