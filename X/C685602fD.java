package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02fD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C685602fD {

    @SerializedName("open")
    public final boolean LIZ;

    @SerializedName("affect_scene")
    public final String LIZIZ;

    @SerializedName("delay_time")
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C685602fD)) {
            return false;
        }
        C685602fD c685602fD = (C685602fD) obj;
        return this.LIZ == c685602fD.LIZ && Intrinsics.areEqual(this.LIZIZ, c685602fD.LIZIZ) && this.LIZJ == c685602fD.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommitConfig(open=");
        sb.append(this.LIZ);
        sb.append(", affectScene=");
        sb.append(this.LIZIZ);
        sb.append(", delayTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C685602fD() {
        this(false, "", 5000L);
    }

    public C685602fD(boolean z, String str, long j) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
