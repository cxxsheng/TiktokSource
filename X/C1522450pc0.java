package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0pc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522450pc0 {

    @SerializedName("enable_web_force_private")
    public boolean LIZ;

    @SerializedName("web_public_method")
    public String[] LIZIZ = new String[0];

    @SerializedName("enable_lynx_force_private")
    public boolean LIZJ = true;

    @SerializedName("lynx_public_method")
    public String[] LIZLLL = new String[0];

    @SerializedName("common_secure_method")
    public Map<String, Integer> LJ = MapsKt__MapsKt.emptyMap();

    public final Map<String, Integer> LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final String[] LIZLLL() {
        return this.LIZLLL;
    }

    public final String[] LJ() {
        return this.LIZIZ;
    }
}
