package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186130grY {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("dark_icon")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1186130grY)) {
            return false;
        }
        C1186130grY c1186130grY = (C1186130grY) obj;
        return Intrinsics.areEqual(this.LIZ, c1186130grY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1186130grY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1186130grY.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(text=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", darkIcon=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1186130grY() {
        this(null, null, null);
    }

    public C1186130grY(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
