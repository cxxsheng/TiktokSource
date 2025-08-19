package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018970cVw {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName("icon_light")
    public final String LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("action_type")
    public final String LIZLLL;

    @SerializedName("action_params")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018970cVw)) {
            return false;
        }
        C1018970cVw c1018970cVw = (C1018970cVw) obj;
        return Intrinsics.areEqual(this.LIZ, c1018970cVw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1018970cVw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1018970cVw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1018970cVw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1018970cVw.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopoverItem(icon=");
        sb.append(this.LIZ);
        sb.append(", iconLight=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", actionType=");
        sb.append(this.LIZLLL);
        sb.append(", actionParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C1018970cVw() {
        this(null, null, null, null, null);
    }

    public C1018970cVw(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
