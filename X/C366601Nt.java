package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C366601Nt {

    @SerializedName("video_stage")
    public final Integer LIZ;

    @SerializedName("video_countdown")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C366601Nt)) {
            return false;
        }
        C366601Nt c366601Nt = (C366601Nt) obj;
        return Intrinsics.areEqual(this.LIZ, c366601Nt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c366601Nt.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KProjectResponseData(videoStage=");
        sb.append(this.LIZ);
        sb.append(", videoCountDown=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C366601Nt(Integer num, Long l) {
        this.LIZ = num;
        this.LIZIZ = l;
    }
}
