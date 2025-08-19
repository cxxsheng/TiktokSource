package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C426101eS {

    @SerializedName("questions")
    public final List<String> LIZ;

    @SerializedName("log_extra")
    public final String LIZIZ;

    @SerializedName("base_resp")
    public final C368801Op LIZJ;

    @SerializedName("status_code")
    public final Integer LIZLLL;

    @SerializedName("status_msg")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C426101eS)) {
            return false;
        }
        C426101eS c426101eS = (C426101eS) obj;
        return Intrinsics.areEqual(this.LIZ, c426101eS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c426101eS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c426101eS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c426101eS.LIZLLL) && Intrinsics.areEqual(this.LJ, c426101eS.LJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C368801Op c368801Op = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c368801Op == null ? 0 : c368801Op.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("B2CSuggestQuestionResponse(list=");
        sb.append(this.LIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZIZ);
        sb.append(", baseResp=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", statusMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public C426101eS() {
        this(new ArrayList(), "", null, -1, "");
    }

    public C426101eS(List<String> list, String str, C368801Op c368801Op, Integer num, String str2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = c368801Op;
        this.LIZLLL = num;
        this.LJ = str2;
    }
}
