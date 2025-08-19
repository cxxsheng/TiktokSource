package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125860fIL {

    @SerializedName("show_seconds")
    public final int LIZ;

    @SerializedName("bubble_title")
    public final C1125840fIJ LIZIZ;

    @SerializedName("bubble_subtitle")
    public final C1125840fIJ LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125860fIL)) {
            return false;
        }
        C1125860fIL c1125860fIL = (C1125860fIL) obj;
        return this.LIZ == c1125860fIL.LIZ && Intrinsics.areEqual(this.LIZIZ, c1125860fIL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1125860fIL.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1125840fIJ c1125840fIJ = this.LIZIZ;
        int iHashCode = (i + (c1125840fIJ == null ? 0 : c1125840fIJ.hashCode())) * 31;
        C1125840fIJ c1125840fIJ2 = this.LIZJ;
        return iHashCode + (c1125840fIJ2 != null ? c1125840fIJ2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardTaskBubble(showSeconds=");
        sb.append(this.LIZ);
        sb.append(", bubbleTitle=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleSubtitle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1125840fIJ LIZ() {
        return this.LIZJ;
    }

    public final C1125840fIJ LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1125860fIL() {
        this(0, null, null);
    }

    public C1125860fIL(int i, C1125840fIJ c1125840fIJ, C1125840fIJ c1125840fIJ2) {
        this.LIZ = i;
        this.LIZIZ = c1125840fIJ;
        this.LIZJ = c1125840fIJ2;
    }
}
