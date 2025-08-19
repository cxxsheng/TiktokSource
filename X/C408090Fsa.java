package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408090Fsa {

    @SerializedName("from_uid")
    public final String LIZ;

    @SerializedName("message_id")
    public final String LIZIZ;

    @SerializedName("conversation_id")
    public final String LIZJ;

    @SerializedName("conversation_short_id")
    public final String LIZLLL;

    @SerializedName("feedback_like")
    public final Integer LJ;

    @SerializedName("request_msg_id")
    public final Long LJFF;

    @SerializedName("robot_reply_scene")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408090Fsa)) {
            return false;
        }
        C408090Fsa c408090Fsa = (C408090Fsa) obj;
        return Intrinsics.areEqual(this.LIZ, c408090Fsa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408090Fsa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408090Fsa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408090Fsa.LIZLLL) && Intrinsics.areEqual(this.LJ, c408090Fsa.LJ) && Intrinsics.areEqual(this.LJFF, c408090Fsa.LJFF) && Intrinsics.areEqual(this.LJI, c408090Fsa.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyAIResponseFeedBackRequest(botUid=");
        sb.append(this.LIZ);
        sb.append(", messageId=");
        sb.append(this.LIZIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZJ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZLLL);
        sb.append(", feedLike=");
        sb.append(this.LJ);
        sb.append(", requestMsgId=");
        sb.append(this.LJFF);
        sb.append(", robotReplyScene=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408090Fsa() {
        this(null, null, null, null, 0, 0L, "0");
    }

    public C408090Fsa(String str, String str2, String str3, String str4, Integer num, Long l, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = l;
        this.LJI = str5;
    }
}
