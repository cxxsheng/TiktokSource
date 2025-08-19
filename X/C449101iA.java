package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01iA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C449101iA {

    @SerializedName("log_id")
    public final String LIZ;

    @SerializedName("aweme_ids")
    public final List<JsonObject> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C449101iA)) {
            return false;
        }
        C449101iA c449101iA = (C449101iA) obj;
        return Intrinsics.areEqual(this.LIZ, c449101iA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c449101iA.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<JsonObject> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRewardVideoGrantRequestData(logId=");
        sb.append(this.LIZ);
        sb.append(", awemeIds=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C449101iA() {
        this(null, null);
    }

    public C449101iA(String str, List<JsonObject> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
