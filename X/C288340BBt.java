package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288340BBt {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("url")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C288340BBt)) {
            return false;
        }
        C288340BBt c288340BBt = (C288340BBt) obj;
        return Intrinsics.areEqual(this.LIZ, c288340BBt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c288340BBt.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxConfigItem(schema=");
        sb.append(this.LIZ);
        sb.append(", url=");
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

    public C288340BBt() {
        this(null, null);
    }

    public C288340BBt(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
