package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358840DvL {

    @SerializedName("badge_type")
    public final int LIZ;

    @SerializedName("badge_text")
    public final String LIZIZ;

    @SerializedName("badge_pic")
    public final C084D LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C358840DvL)) {
            return false;
        }
        C358840DvL c358840DvL = (C358840DvL) obj;
        return this.LIZ == c358840DvL.LIZ && Intrinsics.areEqual(this.LIZIZ, c358840DvL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c358840DvL.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C084D c084d = this.LIZJ;
        return iHashCode + (c084d != null ? c084d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BadgeInfo(badgeType=");
        sb.append(this.LIZ);
        sb.append(", badgeText=");
        sb.append(this.LIZIZ);
        sb.append(", badgePic=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C084D LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C358840DvL() {
        this(0, null, null);
    }

    public C358840DvL(int i, String str, C084D c084d) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c084d;
    }
}
