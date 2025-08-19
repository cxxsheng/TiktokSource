package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921650zzs {

    @SerializedName("enter_animation_duration")
    public final Float LIZ;

    @SerializedName("exit_animation_duration")
    public final Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1921650zzs)) {
            return false;
        }
        C1921650zzs c1921650zzs = (C1921650zzs) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1921650zzs.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1921650zzs.LIZIZ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HorizontalLayoutConfig(enterAnimationDuration=");
        sb.append(this.LIZ);
        sb.append(", exitAnimationDuration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZ;
    }

    public final Float LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1921650zzs() {
        Float fValueOf = Float.valueOf(0.0f);
        this(fValueOf, fValueOf);
    }

    public C1921650zzs(Float f, Float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
