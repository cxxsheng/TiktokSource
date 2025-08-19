package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919970zxA {

    @SerializedName("data_type")
    public final int LIZ;

    @SerializedName("normal_ui_data")
    public final C1919950zx8 LIZIZ;

    @SerializedName("extra_ui_data")
    public final C1919930zx6 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919970zxA)) {
            return false;
        }
        C1919970zxA c1919970zxA = (C1919970zxA) obj;
        return this.LIZ == c1919970zxA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1919970zxA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919970zxA.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1919950zx8 c1919950zx8 = this.LIZIZ;
        int iHashCode = (i + (c1919950zx8 == null ? 0 : c1919950zx8.hashCode())) * 31;
        C1919930zx6 c1919930zx6 = this.LIZJ;
        return iHashCode + (c1919930zx6 != null ? c1919930zx6.hashCode() : 0);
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

    public final C1919930zx6 LIZIZ() {
        return this.LIZJ;
    }

    public final C1919950zx8 LIZJ() {
        return this.LIZIZ;
    }

    public C1919970zxA() {
        this(0, null, null);
    }

    public C1919970zxA(int i, C1919950zx8 c1919950zx8, C1919930zx6 c1919930zx6) {
        this.LIZ = i;
        this.LIZIZ = c1919950zx8;
        this.LIZJ = c1919930zx6;
    }
}
