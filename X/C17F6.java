package X;

import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17F6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17F6 {

    @SerializedName("adjust_map")
    public Map<Integer, C21039617Ex> LIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("regions")
    public Map<Integer, ? extends List<C170L>> LIZIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("mix_stream_regions")
    public Map<Integer, ? extends List<? extends C170M>> LIZJ = MapsKt__MapsKt.emptyMap();

    @SerializedName("sei_regions")
    public Map<Integer, ? extends List<? extends C170M>> LIZLLL = MapsKt__MapsKt.emptyMap();

    @SerializedName("config_id")
    public String LJ = "";

    public final Map<Integer, C21039617Ex> LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Map<Integer, List<C170M>> LIZLLL() {
        return this.LIZJ;
    }

    public final Map<Integer, List<C170L>> LJ() {
        return this.LIZIZ;
    }

    public final Map<Integer, List<C170M>> LJFF() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevLayoutConfig={adjustRules=");
        sb.append(this.LIZ);
        sb.append(",regions=");
        sb.append(this.LIZIZ);
        sb.append(",mixStreamRegions=");
        sb.append(this.LIZJ);
        sb.append(",seiRegions=");
        sb.append(this.LIZLLL);
        sb.append(",configID=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJI(Map<Integer, C21039617Ex> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZ = map;
    }

    public final void LJII(Map<Integer, ? extends List<? extends C170M>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZJ = map;
    }

    public final void LJIIIIZZ(Map<Integer, ? extends List<C170L>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZIZ = map;
    }

    public final void LJIIIZ(Map<Integer, ? extends List<? extends C170M>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZLLL = map;
    }

    public final C21039617Ex LIZ(DeviceType deviceType, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        if (i > 0) {
            i2 = 1 << (i + 6);
        } else {
            i2 = 0;
        }
        C21039617Ex c21039617Ex = this.LIZ.get(Integer.valueOf(deviceType.ordinal() + i2));
        if (c21039617Ex == null) {
            C21039617Ex c21039617Ex2 = this.LIZ.get(Integer.valueOf(deviceType.ordinal()));
            if (c21039617Ex2 == null) {
                Map<Integer, C21039617Ex> map = this.LIZ;
                DeviceType deviceType2 = DeviceType.NORMAL_MOBILE;
                C21039617Ex c21039617Ex3 = map.get(Integer.valueOf(deviceType2.ordinal() + i2));
                if (c21039617Ex3 == null) {
                    return this.LIZ.get(Integer.valueOf(deviceType2.ordinal()));
                }
                return c21039617Ex3;
            }
            return c21039617Ex2;
        }
        return c21039617Ex;
    }
}
