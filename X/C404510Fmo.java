package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404510Fmo {

    @SerializedName("day_dialog_time_manager_style")
    public final C404520Fmp LIZ;

    @SerializedName("fast_time_manager_strategy_list")
    public final Map<String, C01LE> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404510Fmo)) {
            return false;
        }
        C404510Fmo c404510Fmo = (C404510Fmo) obj;
        return Intrinsics.areEqual(this.LIZ, c404510Fmo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404510Fmo.LIZIZ);
    }

    public final int hashCode() {
        C404520Fmp c404520Fmp = this.LIZ;
        int iHashCode = (c404520Fmp == null ? 0 : c404520Fmp.hashCode()) * 31;
        Map<String, C01LE> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiAddictionFastTimeManagerSettings(dayLevelTimeManagerDialogStyle=");
        sb.append(this.LIZ);
        sb.append(", fastTimeManagerStrategyList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C404520Fmp LIZ() {
        return this.LIZ;
    }

    public final Map<String, C01LE> LIZIZ() {
        return this.LIZIZ;
    }

    public C404510Fmo() {
        this(null, MapsKt__MapsKt.emptyMap());
    }

    public C404510Fmo(C404520Fmp c404520Fmp, Map<String, C01LE> map) {
        this.LIZ = c404520Fmp;
        this.LIZIZ = map;
    }
}
