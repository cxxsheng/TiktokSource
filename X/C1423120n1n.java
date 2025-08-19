package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423120n1n {

    @SerializedName("status")
    public final int LIZ;

    @SerializedName("effect_id")
    public final String LIZIZ;

    @SerializedName("action_type")
    public final int LIZJ;

    @SerializedName("action_schema")
    public final String LIZLLL;

    @SerializedName("biz_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1423120n1n)) {
            return false;
        }
        C1423120n1n c1423120n1n = (C1423120n1n) obj;
        return this.LIZ == c1423120n1n.LIZ && Intrinsics.areEqual(this.LIZIZ, c1423120n1n.LIZIZ) && this.LIZJ == c1423120n1n.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1423120n1n.LIZLLL) && Intrinsics.areEqual(this.LJ, c1423120n1n.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(status=");
        sb.append(this.LIZ);
        sb.append(", effectId=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(", actionSchema=");
        sb.append(this.LIZLLL);
        sb.append(", bizId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C1423120n1n() {
        this(0, "", 0, null, "");
    }

    public C1423120n1n(int i, String effectId, int i2, String str, String bizId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.LIZ = i;
        this.LIZIZ = effectId;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = bizId;
    }
}
