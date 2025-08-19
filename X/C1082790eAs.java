package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082790eAs {

    @SerializedName("convType")
    public final int LIZ;

    @SerializedName("secUid")
    public final String LIZIZ;

    @SerializedName("uid")
    public final String LIZJ;

    @SerializedName("convId")
    public final String LIZLLL;

    @SerializedName("biz_type")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1082790eAs)) {
            return false;
        }
        C1082790eAs c1082790eAs = (C1082790eAs) obj;
        return this.LIZ == c1082790eAs.LIZ && Intrinsics.areEqual(this.LIZIZ, c1082790eAs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1082790eAs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1082790eAs.LIZLLL) && this.LJ == c1082790eAs.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareTargetInfo(convType=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", uid=");
        sb.append(this.LIZJ);
        sb.append(", convId=");
        sb.append(this.LIZLLL);
        sb.append(", bizType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1082790eAs() {
        this(0, "", "", "", 0);
    }

    public C1082790eAs(int i, String str, String str2, String str3, int i2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i2;
    }
}
