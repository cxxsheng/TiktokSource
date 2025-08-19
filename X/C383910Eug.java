package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383910Eug {

    @SerializedName("enter_from")
    public final String LIZ;

    @SerializedName("aweme_id")
    public final String LIZIZ;

    @SerializedName("log_id")
    public final String LIZJ;

    @SerializedName("to_uid")
    public final String LIZLLL;

    @SerializedName("is_24_story")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383910Eug)) {
            return false;
        }
        C383910Eug c383910Eug = (C383910Eug) obj;
        return Intrinsics.areEqual(this.LIZ, c383910Eug.LIZ) && Intrinsics.areEqual(this.LIZIZ, c383910Eug.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c383910Eug.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c383910Eug.LIZLLL) && this.LJ == c383910Eug.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckDataParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", logId=");
        sb.append(this.LIZJ);
        sb.append(", toUid=");
        sb.append(this.LIZLLL);
        sb.append(", is24Story=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C383910Eug() {
        this(null, null, null, null, 0);
    }

    public C383910Eug(String str, String str2, String str3, String str4, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
    }
}
