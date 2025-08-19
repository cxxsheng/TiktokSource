package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968280bCB {

    @SerializedName("apply_status")
    public final Integer LIZ;

    @SerializedName("push_text")
    public final String LIZIZ;

    @SerializedName("append_text")
    public final String LIZJ;

    @SerializedName("icon")
    public final String LIZLLL;

    @SerializedName("toast")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968280bCB)) {
            return false;
        }
        C968280bCB c968280bCB = (C968280bCB) obj;
        return Intrinsics.areEqual(this.LIZ, c968280bCB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968280bCB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968280bCB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968280bCB.LIZLLL) && Intrinsics.areEqual(this.LJ, c968280bCB.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushInfo(applyStatus=");
        sb.append(this.LIZ);
        sb.append(", pushText=");
        sb.append(this.LIZIZ);
        sb.append(", appendText=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(", toast=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C968280bCB() {
        this(0, "", "", "0", "0");
    }

    public C968280bCB(Integer num, String str, String str2, String str3, String str4) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
