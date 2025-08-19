package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C781302ue {

    @SerializedName("sec_uids")
    public List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C781302ue) && Intrinsics.areEqual(this.LIZ, ((C781302ue) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActiveLevelRequestBody(secUids=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781302ue() {
        this(null);
    }

    public C781302ue(List<String> list) {
        this.LIZ = list;
    }
}
