package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919980zxB {

    @SerializedName("data_type")
    public final int LIZ;

    @SerializedName("normal_ui_data")
    public final C1919960zx9 LIZIZ;

    @SerializedName("extra_ui_data")
    public final C1919940zx7 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919980zxB)) {
            return false;
        }
        C1919980zxB c1919980zxB = (C1919980zxB) obj;
        return this.LIZ == c1919980zxB.LIZ && Intrinsics.areEqual(this.LIZIZ, c1919980zxB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919980zxB.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1919960zx9 c1919960zx9 = this.LIZIZ;
        int iHashCode = (i + (c1919960zx9 == null ? 0 : c1919960zx9.hashCode())) * 31;
        C1919940zx7 c1919940zx7 = this.LIZJ;
        return iHashCode + (c1919940zx7 != null ? c1919940zx7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtmosphereUiData(dataType=");
        sb.append(this.LIZ);
        sb.append(", normalUiData=");
        sb.append(this.LIZIZ);
        sb.append(", extraUiData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final C1919940zx7 LIZIZ() {
        return this.LIZJ;
    }

    public final C1919960zx9 LIZJ() {
        return this.LIZIZ;
    }

    public C1919980zxB() {
        this(0, null, null);
    }

    public C1919980zxB(int i, C1919960zx9 c1919960zx9, C1919940zx7 c1919940zx7) {
        this.LIZ = i;
        this.LIZIZ = c1919960zx9;
        this.LIZJ = c1919940zx7;
    }
}
