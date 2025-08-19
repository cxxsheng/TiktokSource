package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4Q, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N4Q {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    @SerializedName("expired_time")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0N4Q)) {
            return false;
        }
        C0N4Q c0n4q = (C0N4Q) obj;
        return Intrinsics.areEqual(this.LIZ, c0n4q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0n4q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0n4q.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StorageValue(type=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", expiredTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0N4Q(String type, String value, Long l) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = type;
        this.LIZIZ = value;
        this.LIZJ = l;
    }
}
