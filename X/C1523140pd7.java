package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0pd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523140pd7 {

    @SerializedName("enable_jsb_auth_v3")
    public boolean LIZJ;

    @SerializedName("enable_auto_match_url")
    public boolean LIZLLL;

    @SerializedName("enable_safe_web_jsb_auth")
    public boolean LIZ = true;

    @SerializedName("private_domains")
    public Map<String, String[]> LIZIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("custom_method_auth_type_setting")
    public Map<String, C1522450pc0> LJ = MapsKt__MapsKt.emptyMap();

    @SerializedName("jsb_request_check")
    public C1508300pFB LJFF = new C1508300pFB();

    @SerializedName("jsb_auth_only_use_host_namespace")
    public boolean LJI = true;

    public final Map<String, C1522450pc0> LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final C1508300pFB LJFF() {
        return this.LJFF;
    }

    public final Map<String, String[]> LJI() {
        return this.LIZIZ;
    }
}
