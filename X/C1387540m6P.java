package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387540m6P {

    @SerializedName("display_name")
    public final String LIZ;

    @SerializedName("icon_url")
    public final String LIZIZ;

    @SerializedName("icon_url_dark")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1387540m6P)) {
            return false;
        }
        C1387540m6P c1387540m6P = (C1387540m6P) obj;
        return Intrinsics.areEqual(this.LIZ, c1387540m6P.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1387540m6P.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1387540m6P.LIZJ);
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
        sb.append("HidePastMemoryConfig(displayName=");
        sb.append(this.LIZ);
        sb.append(", btnIconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", btnIconUrlDark=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1387540m6P() {
        this(null, null, null);
    }

    public C1387540m6P(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
