package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125760fIB {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("click_url")
    public final String LIZIZ;

    @SerializedName("icon_width")
    public final int LIZJ;

    @SerializedName("icon_height")
    public final int LIZLLL;

    @SerializedName("icon_top")
    public final int LJ;

    @SerializedName("icon_left")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125760fIB)) {
            return false;
        }
        C1125760fIB c1125760fIB = (C1125760fIB) obj;
        return Intrinsics.areEqual(this.LIZ, c1125760fIB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1125760fIB.LIZIZ) && this.LIZJ == c1125760fIB.LIZJ && this.LIZLLL == c1125760fIB.LIZLLL && this.LJ == c1125760fIB.LJ && this.LJFF == c1125760fIB.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardTaskCloseIcon(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", clickUrl=");
        sb.append(this.LIZIZ);
        sb.append(", iconWidth=");
        sb.append(this.LIZJ);
        sb.append(", iconHeight=");
        sb.append(this.LIZLLL);
        sb.append(", iconTop=");
        sb.append(this.LJ);
        sb.append(", iconLeft=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C1125760fIB() {
        this(null, null, 0, 0, 0, 0);
    }

    public C1125760fIB(String str, String str2, int i, int i2, int i3, int i4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
