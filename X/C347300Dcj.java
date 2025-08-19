package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347300Dcj {

    @SerializedName("total_count")
    public final int LIZ;

    @SerializedName("positive_percent")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C347300Dcj)) {
            return false;
        }
        C347300Dcj c347300Dcj = (C347300Dcj) obj;
        return this.LIZ == c347300Dcj.LIZ && Intrinsics.areEqual(this.LIZIZ, c347300Dcj.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateHeaderData(totalCount=");
        sb.append(this.LIZ);
        sb.append(", percent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C347300Dcj() {
        this(0, null);
    }

    public C347300Dcj(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
