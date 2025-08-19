package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750630vY2 {

    @SerializedName("tips")
    public final String LIZ;

    @SerializedName("highlight")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1750630vY2)) {
            return false;
        }
        C1750630vY2 c1750630vY2 = (C1750630vY2) obj;
        return Intrinsics.areEqual(this.LIZ, c1750630vY2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1750630vY2.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(tip=");
        sb.append(this.LIZ);
        sb.append(", template=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1750630vY2() {
        this(null, null);
    }

    public C1750630vY2(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
