package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21476118uS {

    @SerializedName("enable_volume_balance_v2")
    public final boolean LIZ;

    @SerializedName("forbid_compressor")
    public final boolean LIZIZ;

    @SerializedName("target_loudness")
    public final Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21476118uS)) {
            return false;
        }
        C21476118uS c21476118uS = (C21476118uS) obj;
        return this.LIZ == c21476118uS.LIZ && this.LIZIZ == c21476118uS.LIZIZ && Intrinsics.areEqual((Object) this.LIZJ, (Object) c21476118uS.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = ((r0 * 31) + (this.LIZIZ ? 1 : 0)) * 31;
        Float f = this.LIZJ;
        return i + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdVideoVolumeBalanceConfig(enableVolumeBalanceV2=");
        sb.append(this.LIZ);
        sb.append(", forbidCompressor=");
        sb.append(this.LIZIZ);
        sb.append(", targetLoudness=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Float LIZJ() {
        return this.LIZJ;
    }

    public C21476118uS() {
        this(false, false, null);
    }

    public C21476118uS(boolean z, boolean z2, Float f) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
    }
}
