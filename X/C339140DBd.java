package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339140DBd {

    @SerializedName("enter_time")
    public final String LIZ;

    @SerializedName("log_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C339140DBd)) {
            return false;
        }
        C339140DBd c339140DBd = (C339140DBd) obj;
        return Intrinsics.areEqual(this.LIZ, c339140DBd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c339140DBd.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(enterTime=");
        sb.append(this.LIZ);
        sb.append(", requestId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C339140DBd() {
        this(null, null);
    }

    public C339140DBd(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
