package X;

import android.os.Build;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.1244, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1244 {

    @SerializedName("single_icon_sc_schema")
    public final String LIZ;

    @SerializedName("retry_add_interval")
    public final long LIZIZ;

    @SerializedName("check_permission_fail_duration")
    public final long LIZJ;

    @SerializedName("check_shortcut_result_delay")
    public final long LIZLLL;

    @SerializedName("shortcut_result_strategy")
    public final Map<String, Integer> LJ;

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        String str = Build.MANUFACTURER;
        Map<String, Integer> map = this.LJ;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public AnonymousClass1244() {
        this(null, 30000L, 750L, 100L, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("HUAWEI", 1)));
    }

    public AnonymousClass1244(String str, long j, long j2, long j3, Map<String, Integer> map) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = map;
    }
}
