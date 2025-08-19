package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01KK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KK {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("duration")
    public Map<Integer, Float> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(6, Float.valueOf(10.0f)), TuplesKt.to(7, Float.valueOf(2.0f)), TuplesKt.to(8, Float.valueOf(0.5f)));

    public final Map<Integer, Float> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }
}
