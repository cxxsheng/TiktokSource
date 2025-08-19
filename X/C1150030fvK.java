package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150030fvK {

    @SerializedName("capsule_text_update")
    public final String LIZ;

    @SerializedName("pendant_bubble_update")
    public final String LIZIZ;

    @SerializedName("stop_timing_task")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1150030fvK)) {
            return false;
        }
        C1150030fvK c1150030fvK = (C1150030fvK) obj;
        return Intrinsics.areEqual(this.LIZ, c1150030fvK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1150030fvK.LIZIZ) && this.LIZJ == c1150030fvK.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncExtra(capsuleText=");
        sb.append(this.LIZ);
        sb.append(", bubbleText=");
        sb.append(this.LIZIZ);
        sb.append(", stopTimingTask=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C1150030fvK() {
        this(null, null, false);
    }

    public C1150030fvK(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
