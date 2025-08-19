package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533320Kp5 {

    @SerializedName("sec_exercise_id")
    public final String LIZ;

    @SerializedName("sec_exercise_user_id")
    public final String LIZIZ;

    @SerializedName("exercise_get_source_type")
    public final Integer LIZJ;

    @SerializedName("conversation_id")
    public final String LIZLLL;

    @SerializedName("conversation_short_id")
    public final Long LJ;

    @SerializedName("conversation_type")
    public final Integer LJFF;

    @SerializedName("server_message_id")
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C533320Kp5)) {
            return false;
        }
        C533320Kp5 c533320Kp5 = (C533320Kp5) obj;
        return Intrinsics.areEqual(this.LIZ, c533320Kp5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c533320Kp5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c533320Kp5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c533320Kp5.LIZLLL) && Intrinsics.areEqual(this.LJ, c533320Kp5.LJ) && Intrinsics.areEqual(this.LJFF, c533320Kp5.LJFF) && Intrinsics.areEqual(this.LJI, c533320Kp5.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.LJI;
        return iHashCode6 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseExerciseGetRequest(secExerciseId=");
        sb.append(this.LIZ);
        sb.append(", secExerciseUserId=");
        sb.append(this.LIZIZ);
        sb.append(", exerciseGetSourceType=");
        sb.append(this.LIZJ);
        sb.append(", conversationId=");
        sb.append(this.LIZLLL);
        sb.append(", conversationShortId=");
        sb.append(this.LJ);
        sb.append(", conversationType=");
        sb.append(this.LJFF);
        sb.append(", serverMessageId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final Long LJI() {
        return this.LJI;
    }

    public C533320Kp5() {
        this(null, null, null, null, null, null, null);
    }

    public C533320Kp5(String str, String str2, Integer num, String str3, Long l, Integer num2, Long l2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = l;
        this.LJFF = num2;
        this.LJI = l2;
    }
}
