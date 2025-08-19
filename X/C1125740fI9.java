package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fI9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125740fI9 {

    @SerializedName("top")
    public final int LIZ;

    @SerializedName("click_url")
    public final String LIZIZ;

    @SerializedName("pendant_icon")
    public final C1125750fIA LIZJ;

    @SerializedName("pendent_button")
    public final C1125750fIA LIZLLL;

    @SerializedName("pendant_capsule")
    public final C1125780fID LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125740fI9)) {
            return false;
        }
        C1125740fI9 c1125740fI9 = (C1125740fI9) obj;
        return this.LIZ == c1125740fI9.LIZ && Intrinsics.areEqual(this.LIZIZ, c1125740fI9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1125740fI9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1125740fI9.LIZLLL) && Intrinsics.areEqual(this.LJ, c1125740fI9.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1125750fIA c1125750fIA = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1125750fIA == null ? 0 : c1125750fIA.hashCode())) * 31;
        C1125750fIA c1125750fIA2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1125750fIA2 == null ? 0 : c1125750fIA2.hashCode())) * 31;
        C1125780fID c1125780fID = this.LJ;
        return iHashCode3 + (c1125780fID != null ? c1125780fID.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardDefaultPendant(top=");
        sb.append(this.LIZ);
        sb.append(", clickUrl=");
        sb.append(this.LIZIZ);
        sb.append(", pendantIcon=");
        sb.append(this.LIZJ);
        sb.append(", pendentButton=");
        sb.append(this.LIZLLL);
        sb.append(", pendantCapsule=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C1125780fID LIZIZ() {
        return this.LJ;
    }

    public final C1125750fIA LIZJ() {
        return this.LIZJ;
    }

    public final C1125750fIA LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C1125740fI9() {
        this(0, null, null, null, null);
    }

    public C1125740fI9(int i, String str, C1125750fIA c1125750fIA, C1125750fIA c1125750fIA2, C1125780fID c1125780fID) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1125750fIA;
        this.LIZLLL = c1125750fIA2;
        this.LJ = c1125780fID;
    }
}
