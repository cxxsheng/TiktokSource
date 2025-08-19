package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403590FlK {

    @SerializedName("contents")
    public final List<C414000G5b> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C403590FlK) && Intrinsics.areEqual(this.LIZ, ((C403590FlK) obj).LIZ);
    }

    public final int hashCode() {
        List<C414000G5b> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TodayExcellentPlate(contents=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C414000G5b> LIZ() {
        return this.LIZ;
    }

    public C403590FlK() {
        this(null);
    }

    public C403590FlK(List<C414000G5b> list) {
        this.LIZ = list;
    }
}
