package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0muw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418870muw {
    public static final Map<String, Integer> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("is_cover", 16), TuplesKt.to("is_hot_song", 128), TuplesKt.to("is_similar_group", 512));

    @SerializedName("log_params")
    public Map<String, Integer> LIZ = LIZJ;

    @SerializedName("v2")
    public Map<String, Long> LIZIZ = MapsKt__MapsKt.emptyMap();

    public final Map<String, Integer> LIZ() {
        return this.LIZ;
    }

    public final Map<String, Long> LIZIZ() {
        return this.LIZIZ;
    }
}
