package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1GbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339491GbA {

    @SerializedName("stat_period")
    public int LIZ;

    @SerializedName("max_times")
    public int LIZIZ;

    @SerializedName("item_list")
    public List<C2339501GbB> LIZJ;

    @SerializedName("check_distance")
    public int LIZLLL;

    @SerializedName("disable_check")
    public final boolean LJ;
    public Map<String, C2339501GbB> LJFF;

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C2339491GbA() {
        this(1440, 3, null, LivePhotoEditExperiments.DEFAULT, false);
    }

    public final Map<String, C2339501GbB> LIZ() {
        if (this.LJFF == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<C2339501GbB> list = this.LIZJ;
            if (list != null) {
                for (C2339501GbB c2339501GbB : list) {
                    if (c2339501GbB.LIZ() != null) {
                        linkedHashMap.put(c2339501GbB.LIZ(), c2339501GbB);
                    }
                }
            }
            this.LJFF = linkedHashMap;
        }
        return this.LJFF;
    }

    public C2339491GbA(int i, int i2, List<C2339501GbB> list, int i3, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = i3;
        this.LJ = z;
    }
}
