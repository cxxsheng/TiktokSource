package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gTH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171080gTH {

    @SerializedName("slide_config")
    public C1171090gTI LIZ;

    @SerializedName("bg_config")
    public C779470Ub8 LIZIZ;

    @SerializedName("percent_page_title")
    public String LIZJ;

    @SerializedName("searchbar_hide")
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1171080gTH)) {
            return false;
        }
        C1171080gTH c1171080gTH = (C1171080gTH) obj;
        return Intrinsics.areEqual(this.LIZ, c1171080gTH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1171080gTH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1171080gTH.LIZJ) && this.LIZLLL == c1171080gTH.LIZLLL;
    }

    public final int hashCode() {
        C1171090gTI c1171090gTI = this.LIZ;
        int iHashCode = (c1171090gTI == null ? 0 : c1171090gTI.hashCode()) * 31;
        C779470Ub8 c779470Ub8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c779470Ub8 == null ? 0 : c779470Ub8.hashCode())) * 31;
        String str = this.LIZJ;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECNonFullConfig(slideConfig=");
        sb.append(this.LIZ);
        sb.append(", bgConfig=");
        sb.append(this.LIZIZ);
        sb.append(", percentPageTitle=");
        sb.append(this.LIZJ);
        sb.append(", searchbarHide=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C779470Ub8 LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final C1171090gTI LIZLLL() {
        return this.LIZ;
    }

    public C1171080gTH() {
        this(null, null, null, false);
    }

    public C1171080gTH(C1171090gTI c1171090gTI, C779470Ub8 c779470Ub8, String str, boolean z) {
        this.LIZ = c1171090gTI;
        this.LIZIZ = c779470Ub8;
        this.LIZJ = str;
        this.LIZLLL = z;
    }
}
