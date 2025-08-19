package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C536401wF {

    @SerializedName("daily_video")
    public final C522301ty LIZ;

    @SerializedName("challenge")
    public final C536501wG LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C536401wF)) {
            return false;
        }
        C536401wF c536401wF = (C536401wF) obj;
        return Intrinsics.areEqual(this.LIZ, c536401wF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c536401wF.LIZIZ);
    }

    public final int hashCode() {
        C522301ty c522301ty = this.LIZ;
        int iHashCode = (c522301ty == null ? 0 : c522301ty.hashCode()) * 31;
        C536501wG c536501wG = this.LIZIZ;
        return iHashCode + (c536501wG != null ? c536501wG.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideType(dailyVideo=");
        sb.append(this.LIZ);
        sb.append(", challenge=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C536401wF() {
        this(null, null);
    }

    public C536401wF(C522301ty c522301ty, C536501wG c536501wG) {
        this.LIZ = c522301ty;
        this.LIZIZ = c536501wG;
    }
}
