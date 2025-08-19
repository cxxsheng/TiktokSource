package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533360Kp9 {

    @SerializedName("sec_exercise_id")
    public final String LIZ;

    @SerializedName("sec_exercise_user_id")
    public final String LIZIZ;

    @SerializedName("sec_answer_user_id")
    public final String LIZJ;

    @SerializedName("sec_exercise_answer_id")
    public String LIZLLL;

    @SerializedName("answer_get_source_type")
    public final Integer LJ;

    @SerializedName("conversation_id")
    public final String LJFF;

    @SerializedName("conversation_short_id")
    public final Long LJI;

    @SerializedName("conversation_type")
    public final Integer LJII;

    @SerializedName("server_message_id")
    public final Long LJIIIIZZ;

    @SerializedName("need_user_info")
    public final Boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C533360Kp9)) {
            return false;
        }
        C533360Kp9 c533360Kp9 = (C533360Kp9) obj;
        return Intrinsics.areEqual(this.LIZ, c533360Kp9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c533360Kp9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c533360Kp9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c533360Kp9.LIZLLL) && Intrinsics.areEqual(this.LJ, c533360Kp9.LJ) && Intrinsics.areEqual(this.LJFF, c533360Kp9.LJFF) && Intrinsics.areEqual(this.LJI, c533360Kp9.LJI) && Intrinsics.areEqual(this.LJII, c533360Kp9.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c533360Kp9.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c533360Kp9.LJIIIZ);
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
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseAnswerGetRequest(secExerciseId=");
        sb.append(this.LIZ);
        sb.append(", secExerciseUserId=");
        sb.append(this.LIZIZ);
        sb.append(", secAnswerUserId=");
        sb.append(this.LIZJ);
        sb.append(", secExerciseAnswerId=");
        sb.append(this.LIZLLL);
        sb.append(", answerGetSourceType=");
        sb.append(this.LJ);
        sb.append(", conversationId=");
        sb.append(this.LJFF);
        sb.append(", conversationShortId=");
        sb.append(this.LJI);
        sb.append(", conversationType=");
        sb.append(this.LJII);
        sb.append(", serverMessageId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", needUserInfo=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final Long LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LJII;
    }

    public final Boolean LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final Long LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public C533360Kp9() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C533360Kp9(String str, String str2, String str3, String str4, Integer num, String str5, Long l, Integer num2, Long l2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = str5;
        this.LJI = l;
        this.LJII = num2;
        this.LJIIIIZZ = l2;
        this.LJIIIZ = bool;
    }
}
