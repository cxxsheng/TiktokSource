package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331010CrY {

    @SerializedName("scaling")
    public final Float LIZ;

    @SerializedName("show_now")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C331010CrY)) {
            return false;
        }
        C331010CrY c331010CrY = (C331010CrY) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c331010CrY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c331010CrY.LIZIZ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderContentStyle(scaling=");
        sb.append(this.LIZ);
        sb.append(", showNow=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZ;
    }

    public C331010CrY() {
        this(null, null);
    }

    public C331010CrY(Float f, Boolean bool) {
        this.LIZ = f;
        this.LIZIZ = bool;
    }
}
