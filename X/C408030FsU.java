package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408030FsU {

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public final Integer LIZ;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408030FsU)) {
            return false;
        }
        C408030FsU c408030FsU = (C408030FsU) obj;
        return Intrinsics.areEqual(this.LIZ, c408030FsU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408030FsU.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentShootAndMutePriority(photoPriority=");
        sb.append(this.LIZ);
        sb.append(", videoPriority=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408030FsU() {
        this(0, 1);
    }

    public C408030FsU(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
