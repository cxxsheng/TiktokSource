package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Q5P, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q5P {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("fix_dynamic_equal")
    public boolean LIZIZ = true;

    @SerializedName("ui_transition_map")
    public Map<String, Integer> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("32", 32), TuplesKt.to("10000", 0));

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }
}
