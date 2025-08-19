package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752920TYp {

    @SerializedName("remux")
    public final C752880TYl LIZ;

    @SerializedName("reencode")
    public final C752880TYl LIZIZ;

    @SerializedName("duration")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C752920TYp)) {
            return false;
        }
        C752920TYp c752920TYp = (C752920TYp) obj;
        return Intrinsics.areEqual(this.LIZ, c752920TYp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c752920TYp.LIZIZ) && this.LIZJ == c752920TYp.LIZJ;
    }

    public final int hashCode() {
        C752880TYl c752880TYl = this.LIZ;
        int iHashCode = (c752880TYl == null ? 0 : c752880TYl.hashCode()) * 31;
        C752880TYl c752880TYl2 = this.LIZIZ;
        return ((iHashCode + (c752880TYl2 != null ? c752880TYl2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParallelCompileUploadConfig(remuxConfig=");
        sb.append(this.LIZ);
        sb.append(", reencodeConfig=");
        sb.append(this.LIZIZ);
        sb.append(", durationThreshold=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final C752880TYl LIZIZ() {
        return this.LIZIZ;
    }

    public final C752880TYl LIZJ() {
        return this.LIZ;
    }

    public C752920TYp() {
        this(null, null, 180000);
    }

    public C752920TYp(C752880TYl c752880TYl, C752880TYl c752880TYl2, int i) {
        this.LIZ = c752880TYl;
        this.LIZIZ = c752880TYl2;
        this.LIZJ = i;
    }
}
