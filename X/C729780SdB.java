package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729780SdB {

    @SerializedName("duration_max")
    public final int LIZ;

    @SerializedName("duration_min")
    public final int LIZIZ;

    @SerializedName("fps")
    public final Integer LIZJ;

    @SerializedName("max_frame")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C729780SdB)) {
            return false;
        }
        C729780SdB c729780SdB = (C729780SdB) obj;
        return this.LIZ == c729780SdB.LIZ && this.LIZIZ == c729780SdB.LIZIZ && Intrinsics.areEqual(this.LIZJ, c729780SdB.LIZJ) && this.LIZLLL == c729780SdB.LIZLLL;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        return ((i + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoConfig(durationMax=");
        sb.append(this.LIZ);
        sb.append(", durationMin=");
        sb.append(this.LIZIZ);
        sb.append(", fps=");
        sb.append(this.LIZJ);
        sb.append(", maxFrame=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C729780SdB() {
        this(0, 0, 0, 0);
    }

    public C729780SdB(int i, int i2, Integer num, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = i3;
    }
}
