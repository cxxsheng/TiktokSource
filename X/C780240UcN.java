package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780240UcN {

    @SerializedName("index")
    public final int LIZ;

    @SerializedName("flame_info")
    public final C780250UcO LIZIZ;

    @SerializedName("achieve")
    public final boolean LIZJ;

    @SerializedName("continue_chat_index")
    public final Integer LIZLLL;

    @SerializedName("continue_chat_action")
    public final Integer LJ;

    @SerializedName("next_index")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780240UcN)) {
            return false;
        }
        C780240UcN c780240UcN = (C780240UcN) obj;
        return this.LIZ == c780240UcN.LIZ && Intrinsics.areEqual(this.LIZIZ, c780240UcN.LIZIZ) && this.LIZJ == c780240UcN.LIZJ && Intrinsics.areEqual(this.LIZLLL, c780240UcN.LIZLLL) && Intrinsics.areEqual(this.LJ, c780240UcN.LJ) && Intrinsics.areEqual(this.LJFF, c780240UcN.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConsecutiveChatState(index=");
        sb.append(this.LIZ);
        sb.append(", flameInfo=");
        sb.append(this.LIZIZ);
        sb.append(", achieve=");
        sb.append(this.LIZJ);
        sb.append(", continueChatIndex=");
        sb.append(this.LIZLLL);
        sb.append(", continueChatAction=");
        sb.append(this.LJ);
        sb.append(", nextIndex=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final C780250UcO LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final Integer LJFF() {
        return this.LJFF;
    }

    public C780240UcN() {
        this(-1, new C780250UcO("", "", 0, 0, 0), false, -1, null, -1);
    }

    public C780240UcN(int i, C780250UcO flameInfo, boolean z, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(flameInfo, "flameInfo");
        this.LIZ = i;
        this.LIZIZ = flameInfo;
        this.LIZJ = z;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
    }
}
