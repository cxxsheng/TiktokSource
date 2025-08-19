package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757530Tgq {

    @SerializedName("matrix")
    public final String[] LIZ;

    @SerializedName("duration")
    public final double[] LIZIZ;

    @SerializedName("seg_user_cher")
    public final boolean[] LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftCherEffectParam(matrix=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", duration=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", segUseCher=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final double[] LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZ;
    }

    public final boolean[] LIZJ() {
        return this.LIZJ;
    }

    public C757530Tgq() {
        this(new String[0], new double[0], new boolean[0]);
    }

    public final int hashCode() {
        return (((Arrays.hashCode(this.LIZ) * 31) + Arrays.hashCode(this.LIZIZ)) * 31) + Arrays.hashCode(this.LIZJ);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C757530Tgq.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.draft.model.DraftCherEffectParam");
        C757530Tgq c757530Tgq = (C757530Tgq) obj;
        if (Arrays.equals(this.LIZ, c757530Tgq.LIZ) && Arrays.equals(this.LIZIZ, c757530Tgq.LIZIZ) && Arrays.equals(this.LIZJ, c757530Tgq.LIZJ)) {
            return true;
        }
        return false;
    }

    public C757530Tgq(String[] matrix, double[] duration, boolean[] segUseCher) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(segUseCher, "segUseCher");
        this.LIZ = matrix;
        this.LIZIZ = duration;
        this.LIZJ = segUseCher;
    }
}
