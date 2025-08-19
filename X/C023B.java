package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.023B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C023B {

    @SerializedName("red_version")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C023B)) {
            return false;
        }
        C023B c023b = (C023B) obj;
        return Intrinsics.areEqual(this.LIZ, c023b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c023b.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CellDynamicData(redDotVersion=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C023B() {
        this("", "");
    }

    public C023B(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
