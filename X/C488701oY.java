package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01oY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C488701oY {

    @SerializedName("basic_config")
    public final C488901oa LIZ;

    @SerializedName("animation_config")
    public final C488801oZ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C488701oY)) {
            return false;
        }
        C488701oY c488701oY = (C488701oY) obj;
        return Intrinsics.areEqual(this.LIZ, c488701oY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c488701oY.LIZIZ);
    }

    public final int hashCode() {
        C488901oa c488901oa = this.LIZ;
        int iHashCode = (c488901oa == null ? 0 : c488901oa.hashCode()) * 31;
        C488801oZ c488801oZ = this.LIZIZ;
        return iHashCode + (c488801oZ != null ? c488801oZ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FireFrequencyConfig(basicConfig=");
        sb.append(this.LIZ);
        sb.append(", animationConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C488801oZ LIZ() {
        return this.LIZIZ;
    }

    public C488701oY() {
        this(null, null);
    }

    public C488701oY(C488901oa c488901oa, C488801oZ c488801oZ) {
        this.LIZ = c488901oa;
        this.LIZIZ = c488801oZ;
    }
}
