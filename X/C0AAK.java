package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAK {

    @SerializedName("data_hash")
    public final String LIZ;

    @SerializedName("frequency_config")
    public final C548960LYd LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAK)) {
            return false;
        }
        C0AAK c0aak = (C0AAK) obj;
        return Intrinsics.areEqual(this.LIZ, c0aak.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aak.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C548960LYd c548960LYd = this.LIZIZ;
        return iHashCode + (c548960LYd != null ? c548960LYd.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeCombineConfigData(dataHash=");
        sb.append(this.LIZ);
        sb.append(", frequencyConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C548960LYd LIZIZ() {
        return this.LIZIZ;
    }

    public C0AAK() {
        this(null, null);
    }

    public C0AAK(String str, C548960LYd c548960LYd) {
        this.LIZ = str;
        this.LIZIZ = c548960LYd;
    }
}
