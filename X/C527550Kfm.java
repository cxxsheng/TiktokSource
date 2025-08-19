package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527550Kfm implements InterfaceC527890KgK {

    @SerializedName("material_id")
    public final long LIZ;

    @SerializedName("probability")
    public final int LIZIZ;

    @SerializedName("ratio")
    public final float LIZJ;

    @SerializedName("material_type_for_android")
    public final int LIZLLL;

    @SerializedName("material_for_android")
    public final String LJ;

    @SerializedName("material_md5_for_android")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527550Kfm)) {
            return false;
        }
        C527550Kfm c527550Kfm = (C527550Kfm) obj;
        return this.LIZ == c527550Kfm.LIZ && this.LIZIZ == c527550Kfm.LIZIZ && Float.compare(this.LIZJ, c527550Kfm.LIZJ) == 0 && this.LIZLLL == c527550Kfm.LIZLLL && Intrinsics.areEqual(this.LJ, c527550Kfm.LJ) && Intrinsics.areEqual(this.LJFF, c527550Kfm.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iFloatToIntBits = ((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode = (iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuEggMaterial(id=");
        sb.append(this.LIZ);
        sb.append(", weight=");
        sb.append(this.LIZIZ);
        sb.append(", canvasContainerRatio=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", filePath=");
        sb.append(this.LJ);
        sb.append(", fileMd5=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC527890KgK
    public final int getWeight() {
        return this.LIZIZ;
    }

    public C527550Kfm() {
        this(0L, 1, 0.8f, 1, null, null);
    }

    public C527550Kfm(long j, int i, float f, int i2, String str, String str2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = str2;
    }
}
