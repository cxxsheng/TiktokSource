package X;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Set;

/* renamed from: X.0AQK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQK implements InterfaceC20043213Nr {

    @SerializedName("default_gear_name")
    public String LIZ;

    @SerializedName("gear_group")
    public Set<String> LIZIZ;

    @SerializedName("default_bitrate")
    public double LIZJ;

    @SerializedName("bitrate_range")
    public List<Double> LIZLLL;

    @Override // X.InterfaceC20043213Nr
    public final Set<String> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20043213Nr
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20043213Nr
    public final double getDefaultBitrate() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC20043213Nr
    public final Pair<Double, Double> LIZJ() {
        List<Double> list = this.LIZLLL;
        if (list != null && list.size() == 2) {
            return new Pair<>(this.LIZLLL.get(0), this.LIZLLL.get(1));
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GearConfig{defaultGearName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", gearGroup=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
