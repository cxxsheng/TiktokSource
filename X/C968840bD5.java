package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0bD5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968840bD5 {

    @SerializedName("im_streak_relation_reflection")
    public Map<String, Integer> LIZ;

    @SerializedName("im_streak_level_reflection")
    public Map<String, Integer> LIZIZ;

    @SerializedName("im_streak_state_reflection")
    public Map<Integer, Integer> LIZJ;

    public final Map<String, Integer> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LIZ;
    }

    public final Map<Integer, Integer> LIZJ() {
        return this.LIZJ;
    }

    public final void LIZLLL(Map<String, Integer> map) {
        this.LIZIZ = map;
    }

    public final void LJ(Map<String, Integer> map) {
        this.LIZ = map;
    }

    public final void LJFF(Map<Integer, Integer> map) {
        this.LIZJ = map;
    }
}
