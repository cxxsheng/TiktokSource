package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0GE1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GE1 {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("scene_name")
    public String LIZIZ;

    @SerializedName("main_label_size")
    public int LIZJ;
    public transient Map<String, Integer> LIZLLL;

    @SerializedName("identify_cost")
    public long LJ;

    @SerializedName("is_main_thread")
    public int LJFF;

    @SerializedName("use_cache")
    public int LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GE1) {
            return CheckNpe.checkEqual(((C0GE1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneIdentifyPerfEvent:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final void LIZIZ(int i) {
        this.LIZJ = i;
    }

    public C0GE1(String str, String str2, int i, Map<String, Integer> map, long j, int i2, int i3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = map;
        this.LJ = j;
        this.LJFF = i2;
        this.LJI = i3;
    }
}
