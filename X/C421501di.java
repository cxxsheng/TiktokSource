package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421501di {

    @SerializedName("logid")
    public final String LIZ;

    @SerializedName("now")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421501di)) {
            return false;
        }
        C421501di c421501di = (C421501di) obj;
        return Intrinsics.areEqual(this.LIZ, c421501di.LIZ) && Intrinsics.areEqual(this.LIZIZ, c421501di.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraInfo(logid=");
        sb.append(this.LIZ);
        sb.append(", now=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C421501di() {
        this(null, null);
    }

    public C421501di(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
