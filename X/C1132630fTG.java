package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132630fTG {

    @SerializedName("user_edu_pendant_extend")
    public final C1132990fTq LIZ;

    @SerializedName("has_next_enhance_user_edu_pendant")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132630fTG)) {
            return false;
        }
        C1132630fTG c1132630fTG = (C1132630fTG) obj;
        return Intrinsics.areEqual(this.LIZ, c1132630fTG.LIZ) && this.LIZIZ == c1132630fTG.LIZIZ;
    }

    public final int hashCode() {
        C1132990fTq c1132990fTq = this.LIZ;
        return ((c1132990fTq == null ? 0 : c1132990fTq.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserEduInfoExtandResponse(userEduPendantExtend=");
        sb.append(this.LIZ);
        sb.append(", hasNextUserEduPendantExtend=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final C1132990fTq LIZIZ() {
        return this.LIZ;
    }

    public C1132630fTG() {
        this(null, false);
    }

    public C1132630fTG(C1132990fTq c1132990fTq, boolean z) {
        this.LIZ = c1132990fTq;
        this.LIZIZ = z;
    }
}
