package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAI {

    @SerializedName("data_hash")
    public final String LIZ;

    @SerializedName("version")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAI)) {
            return false;
        }
        C0AAI c0aai = (C0AAI) obj;
        return Intrinsics.areEqual(this.LIZ, c0aai.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aai.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(dataHash=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C0AAI() {
        this(null, null);
    }

    public C0AAI(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
