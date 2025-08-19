package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2004307mQ {

    @SerializedName("log_info_list")
    public final List<C0CZ6> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2004307mQ) && Intrinsics.areEqual(this.LIZ, ((C2004307mQ) obj).LIZ);
    }

    public final int hashCode() {
        List<C0CZ6> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogTypeExtra(logInfoList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0CZ6> LIZ() {
        return this.LIZ;
    }

    public C2004307mQ() {
        this(null);
    }

    public C2004307mQ(List<C0CZ6> list) {
        this.LIZ = list;
    }
}
