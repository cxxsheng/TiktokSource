package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.129A, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C129A {

    @SerializedName("frame_type")
    public final int LIZ;

    @SerializedName("insert_time_point")
    public final int LIZIZ;

    @SerializedName("duration_config")
    public final C961140b0f LIZJ;

    @SerializedName("timeout_threshold")
    public final int LIZLLL;

    @SerializedName("extract_frame_index")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C129A)) {
            return false;
        }
        C129A c129a = (C129A) obj;
        return this.LIZ == c129a.LIZ && this.LIZIZ == c129a.LIZIZ && Intrinsics.areEqual(this.LIZJ, c129a.LIZJ) && this.LIZLLL == c129a.LIZLLL && this.LJ == c129a.LJ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C961140b0f c961140b0f = this.LIZJ;
        return ((((i + (c961140b0f == null ? 0 : c961140b0f.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCpVideoProcessingConfig(frameType=");
        sb.append(this.LIZ);
        sb.append(", insertTimePoint=");
        sb.append(this.LIZIZ);
        sb.append(", durationConfig=");
        sb.append(this.LIZJ);
        sb.append(", timeOutThreshold=");
        sb.append(this.LIZLLL);
        sb.append(", extractFrameIndex=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C961140b0f LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public C129A() {
        this(0, 0, new C961140b0f(0, 1), 20, 150);
    }

    public C129A(int i, int i2, C961140b0f c961140b0f, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c961140b0f;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
