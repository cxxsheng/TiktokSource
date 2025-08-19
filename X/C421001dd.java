package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421001dd {

    @SerializedName("now")
    public final long LIZ;

    @SerializedName("logid")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421001dd)) {
            return false;
        }
        C421001dd c421001dd = (C421001dd) obj;
        return this.LIZ == c421001dd.LIZ && Intrinsics.areEqual(this.LIZIZ, c421001dd.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(now=");
        sb.append(this.LIZ);
        sb.append(", logId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C421001dd() {
        this(0L, null);
    }

    public C421001dd(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
