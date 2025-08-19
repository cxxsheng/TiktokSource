package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408050FsW {

    @SerializedName("bubble_id")
    public String LIZ;

    @SerializedName("bubble_set_type")
    public Integer LIZIZ;

    @SerializedName("conversation_short_id")
    public String LIZJ;

    @SerializedName("conversation_id")
    public String LIZLLL;

    @SerializedName("conversation_type")
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408050FsW)) {
            return false;
        }
        C408050FsW c408050FsW = (C408050FsW) obj;
        return Intrinsics.areEqual(this.LIZ, c408050FsW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408050FsW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408050FsW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408050FsW.LIZLLL) && Intrinsics.areEqual(this.LJ, c408050FsW.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBubbleSetRequestParams(bubbleId=");
        sb.append(this.LIZ);
        sb.append(", bubbleSetType=");
        sb.append(this.LIZIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZJ);
        sb.append(", conversationId=");
        sb.append(this.LIZLLL);
        sb.append(", convType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408050FsW() {
        this("", null, null, null, null);
    }

    public C408050FsW(String str, Integer num, String str2, String str3, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num2;
    }
}
