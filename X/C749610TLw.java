package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749610TLw {

    @SerializedName("anchor_business_type")
    public int LIZ;

    @SerializedName("source")
    public int LIZIZ;

    @SerializedName("anchor_id")
    public String LIZJ;

    @SerializedName("anchor_content")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C749610TLw)) {
            return false;
        }
        C749610TLw c749610TLw = (C749610TLw) obj;
        return this.LIZ == c749610TLw.LIZ && this.LIZIZ == c749610TLw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c749610TLw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c749610TLw.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TempPublishAnchorModel(anchorBusinessType=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZJ);
        sb.append(", anchorContent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C749610TLw() {
        this(-1, 0, null, null);
    }

    public final boolean LIZJ() {
        if (this.LIZ == 0 && this.LIZJ != null && this.LIZLLL != null) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(int i) {
        this.LIZ = i;
    }

    public final void LJ(String str) {
        this.LIZLLL = str;
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(int i) {
        this.LIZIZ = i;
    }

    public C749610TLw(int i, int i2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
