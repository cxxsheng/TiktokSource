package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504630Jju {

    @SerializedName("sec_exercise_id")
    public final String LIZ;

    @SerializedName("sec_exercise_user_id")
    public final String LIZIZ;

    @SerializedName("main_pic")
    public final C0KVA LIZJ;

    @SerializedName("sense_pic")
    public final C0KVA LIZLLL;

    @SerializedName("sense_map")
    public final Map<String, List<Integer>> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504630Jju)) {
            return false;
        }
        C504630Jju c504630Jju = (C504630Jju) obj;
        return Intrinsics.areEqual(this.LIZ, c504630Jju.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504630Jju.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c504630Jju.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c504630Jju.LIZLLL) && Intrinsics.areEqual(this.LJ, c504630Jju.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0KVA c0kva = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0kva == null ? 0 : c0kva.hashCode())) * 31;
        C0KVA c0kva2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0kva2 == null ? 0 : c0kva2.hashCode())) * 31;
        Map<String, List<Integer>> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseExerciseInfo(secExerciseId=");
        sb.append(this.LIZ);
        sb.append(", secExerciseUserId=");
        sb.append(this.LIZIZ);
        sb.append(", mainPic=");
        sb.append(this.LIZJ);
        sb.append(", sensePic=");
        sb.append(this.LIZLLL);
        sb.append(", senseMap=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0KVA LIZ() {
        return this.LIZJ;
    }

    public final Map<String, List<Integer>> LIZIZ() {
        return this.LJ;
    }

    public final C0KVA LIZJ() {
        return this.LIZLLL;
    }

    public C504630Jju() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C504630Jju(String str, String str2, C0KVA c0kva, C0KVA c0kva2, Map<String, ? extends List<Integer>> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c0kva;
        this.LIZLLL = c0kva2;
        this.LJ = map;
    }
}
