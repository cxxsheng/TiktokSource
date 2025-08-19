package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966440b9D {

    @SerializedName("remove_log")
    public final boolean LIZ;

    @SerializedName("reuse_obj")
    public final boolean LIZIZ;

    @SerializedName("reuse_obj_callers")
    public final Set<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966440b9D)) {
            return false;
        }
        C966440b9D c966440b9D = (C966440b9D) obj;
        return this.LIZ == c966440b9D.LIZ && this.LIZIZ == c966440b9D.LIZIZ && Intrinsics.areEqual(this.LIZJ, c966440b9D.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Set<String> set = this.LIZJ;
        return i + (set == null ? 0 : set.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Opt(isRemoveLog=");
        sb.append(this.LIZ);
        sb.append(", isReuseObj=");
        sb.append(this.LIZIZ);
        sb.append(", reuseObjCallers=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C966440b9D() {
        this(false, false, null);
    }

    public C966440b9D(boolean z, boolean z2, Set<String> set) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = set;
    }
}
