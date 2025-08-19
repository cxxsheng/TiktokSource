package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.13Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20013413Cf {

    @SerializedName("commerce_video_use_strategy_center")
    public final boolean LIZ;

    @SerializedName("slow_time")
    public final int LIZIZ;

    @SerializedName("fast_time")
    public final int LIZJ;

    @SerializedName("preload")
    public final Map<String, Map<String, String>> LIZLLL;

    @SerializedName("play")
    public final Map<String, Map<String, String>> LJ;

    @SerializedName("cache_count")
    public final int LJFF;

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public C20013413Cf() {
        this(false, 2, 1, null, null, 30);
    }

    public final String LIZJ() {
        Map<String, String> map;
        Map<String, Map<String, String>> map2 = this.LJ;
        if (map2 != null && (map = map2.get("fast")) != null) {
            return map.get("predictLabel");
        }
        return null;
    }

    public final String LIZLLL() {
        Map<String, String> map;
        Map<String, Map<String, String>> map2 = this.LJ;
        if (map2 != null && (map = map2.get("slow")) != null) {
            return map.get("predictLabel");
        }
        return null;
    }

    public final String LJ() {
        Map<String, String> map;
        Map<String, Map<String, String>> map2 = this.LIZLLL;
        if (map2 != null && (map = map2.get("fast")) != null) {
            return map.get("predictLabel");
        }
        return null;
    }

    public final String LJFF() {
        Map<String, String> map;
        Map<String, Map<String, String>> map2 = this.LIZLLL;
        if (map2 != null && (map = map2.get("slow")) != null) {
            return map.get("predictLabel");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20013413Cf(boolean z, int i, int i2, Map<String, ? extends Map<String, String>> map, Map<String, ? extends Map<String, String>> map2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LJFF = i3;
    }
}
