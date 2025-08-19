package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21058086r {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("character")
    public final C21057086q LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21058086r)) {
            return false;
        }
        C21058086r c21058086r = (C21058086r) obj;
        return Intrinsics.areEqual(this.LIZ, c21058086r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21058086r.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C21057086q c21057086q = this.LIZIZ;
        return iHashCode + (c21057086q != null ? c21057086q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CharacterResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", character=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21057086q LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C21058086r() {
        this(null, null);
    }

    public C21058086r(Integer num, C21057086q c21057086q) {
        this.LIZ = num;
        this.LIZIZ = c21057086q;
    }
}
