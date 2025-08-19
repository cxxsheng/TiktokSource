package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146680fpv {

    @SerializedName("card_key")
    public final String LIZ;

    @SerializedName("card")
    public final C1146650fps LIZIZ;

    @SerializedName("insert_info")
    public final C1146670fpu LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1146680fpv)) {
            return false;
        }
        C1146680fpv c1146680fpv = (C1146680fpv) obj;
        return Intrinsics.areEqual(this.LIZ, c1146680fpv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1146680fpv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1146680fpv.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1146650fps c1146650fps = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1146650fps == null ? 0 : c1146650fps.hashCode())) * 31;
        C1146670fpu c1146670fpu = this.LIZJ;
        return iHashCode2 + (c1146670fpu != null ? c1146670fpu.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTaskGuideCardInfo(cardKey=");
        sb.append(this.LIZ);
        sb.append(", card=");
        sb.append(this.LIZIZ);
        sb.append(", insertInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1146650fps LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final C1146670fpu LIZJ() {
        return this.LIZJ;
    }

    public C1146680fpv() {
        this(null, null, null);
    }

    public C1146680fpv(String str, C1146650fps c1146650fps, C1146670fpu c1146670fpu) {
        this.LIZ = str;
        this.LIZIZ = c1146650fps;
        this.LIZJ = c1146670fpu;
    }
}
