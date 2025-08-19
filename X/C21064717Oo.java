package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.17Oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21064717Oo {

    @SerializedName("enabled")
    public boolean LIZ;

    @SerializedName("debug_mode")
    public int LIZIZ;

    @SerializedName("pet_config")
    public Map<String, C21065817Oz> LIZJ = MapsKt__MapsKt.emptyMap();

    @SerializedName("gift_config")
    public Map<String, C17P0> LIZLLL = MapsKt__MapsKt.emptyMap();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Map<String, C17P0> LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, C21065817Oz> LIZJ() {
        return this.LIZJ;
    }
}
