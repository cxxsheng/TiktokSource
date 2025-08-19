package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919210zvw {

    @SerializedName("title_refactor_high_fans")
    public Boolean LIZ;

    @SerializedName("plus_refactor_high_fans")
    public Boolean LIZIZ;

    @SerializedName("title_refactor_low_fans")
    public Boolean LIZJ;

    @SerializedName("plus_refactor_low_fans")
    public Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919210zvw)) {
            return false;
        }
        C1919210zvw c1919210zvw = (C1919210zvw) obj;
        return Intrinsics.areEqual(this.LIZ, c1919210zvw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919210zvw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919210zvw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1919210zvw.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LIZLLL;
        return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefactorOption(titleRefactorHigh=");
        sb.append(this.LIZ);
        sb.append(", plusRefactorHigh=");
        sb.append(this.LIZIZ);
        sb.append(", titleRefactorLow=");
        sb.append(this.LIZJ);
        sb.append(", plusRefactorLow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public C1919210zvw() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    public C1919210zvw(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
    }
}
