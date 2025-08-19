package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0i7W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234470i7W {

    @SerializedName("target_ts_each_count")
    public final int LIZ;

    @SerializedName("actions")
    public final List<String> LIZIZ;

    @SerializedName("timer_rules")
    public final Map<String, List<String>> LIZJ;

    @SerializedName("timer_scenes")
    public final List<String> LIZLLL;

    @SerializedName("timer_scene_rules")
    public final Map<String, List<String>> LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1234470i7W) {
            return CheckNpe.checkEqual(((C1234470i7W) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CountTimerConfig:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZLLL() {
        return this.LIZJ;
    }

    public final Map<String, List<String>> LJ() {
        return this.LJ;
    }

    public final List<String> LJFF() {
        return this.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1234470i7W(int i, List<String> list, Map<String, ? extends List<String>> map, List<String> list2, Map<String, ? extends List<String>> map2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = list2;
        this.LJ = map2;
    }
}
