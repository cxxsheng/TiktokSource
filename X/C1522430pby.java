package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0pby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522430pby extends C1522510pc6 {

    @SerializedName("enable_web_force_private")
    public Boolean LIZ;

    @SerializedName("web_public_method")
    public String[] LIZIZ;

    @SerializedName("enable_lynx_force_private")
    public Boolean LIZJ;

    @SerializedName("lynx_public_method")
    public String[] LIZLLL;

    @SerializedName("common_secure_method")
    public Map<String, Integer> LJ;

    @SerializedName("enable_lynx_jsb_auth")
    public final Boolean LJFF;

    @SerializedName("enable_lynx_jsb_call_limit")
    public final Boolean LJI;

    @SerializedName("web_token_auth_mode")
    public final Integer LJII;

    public final Map<String, Integer> LIZ() {
        return this.LJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LJFF;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    public final Boolean LJ() {
        return this.LIZ;
    }

    public final String[] LJFF() {
        return this.LIZLLL;
    }

    public final String[] LJI() {
        return this.LIZIZ;
    }

    public final Integer LJII() {
        return this.LJII;
    }

    public C1522430pby() {
        this(Boolean.FALSE, new String[0], Boolean.TRUE, new String[0], MapsKt__MapsKt.emptyMap(), null, null, null);
    }

    public C1522430pby(Boolean bool, String[] strArr, Boolean bool2, String[] strArr2, Map<String, Integer> map, Boolean bool3, Boolean bool4, Integer num) {
        this.LIZ = bool;
        this.LIZIZ = strArr;
        this.LIZJ = bool2;
        this.LIZLLL = strArr2;
        this.LJ = map;
        this.LJFF = bool3;
        this.LJI = bool4;
        this.LJII = num;
    }
}
