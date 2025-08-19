package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K53, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K53 {

    @SerializedName("sec_exercise_id")
    public final String LIZ;

    @SerializedName("sec_exercise_user_id")
    public final String LIZIZ;

    @SerializedName("use_time")
    public final long LIZJ;

    @SerializedName("choose_sense_map")
    public final Map<String, Integer> LIZLLL;

    @SerializedName("res_pic_upload")
    public final C0KVC LJ;

    @SerializedName("conversation_short_id")
    public final long LJFF;

    @SerializedName("conversation_id")
    public final String LJI;

    @SerializedName("conversation_type")
    public final long LJII;

    @SerializedName("server_msg_id")
    public final long LJIIIIZZ;

    @SerializedName("is_outside")
    public final boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0K53)) {
            return false;
        }
        C0K53 c0k53 = (C0K53) obj;
        return Intrinsics.areEqual(this.LIZ, c0k53.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0k53.LIZIZ) && this.LIZJ == c0k53.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0k53.LIZLLL) && Intrinsics.areEqual(this.LJ, c0k53.LJ) && this.LJFF == c0k53.LJFF && Intrinsics.areEqual(this.LJI, c0k53.LJI) && this.LJII == c0k53.LJII && this.LJIIIIZZ == c0k53.LJIIIIZZ && this.LJIIIZ == c0k53.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, Integer> map = this.LIZLLL;
        int iHashCode3 = (i + (map == null ? 0 : map.hashCode())) * 31;
        C0KVC c0kvc = this.LJ;
        int iHashCode4 = c0kvc == null ? 0 : c0kvc.hashCode();
        long j2 = this.LJFF;
        int i2 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.LJI;
        int iHashCode5 = str3 != null ? str3.hashCode() : 0;
        long j3 = this.LJII;
        int i3 = (((i2 + iHashCode5) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIIIZZ;
        return ((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseAnswerUploadRequest(secExerciseId=");
        sb.append(this.LIZ);
        sb.append(", secExerciseUserId=");
        sb.append(this.LIZIZ);
        sb.append(", useTime=");
        sb.append(this.LIZJ);
        sb.append(", chooseSenseMap=");
        sb.append(this.LIZLLL);
        sb.append(", resPicUpload=");
        sb.append(this.LJ);
        sb.append(", conversationShortId=");
        sb.append(this.LJFF);
        sb.append(", conversationId=");
        sb.append(this.LJI);
        sb.append(", conversationType=");
        sb.append(this.LJII);
        sb.append(", serverMsgId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isOutside=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0K53() {
        this(null, null, 0L, null, null, 0L, "", 0L, 0L, false);
    }

    public C0K53(String str, String str2, long j, Map<String, Integer> map, C0KVC c0kvc, long j2, String str3, long j3, long j4, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = map;
        this.LJ = c0kvc;
        this.LJFF = j2;
        this.LJI = str3;
        this.LJII = j3;
        this.LJIIIIZZ = j4;
        this.LJIIIZ = z;
    }
}
