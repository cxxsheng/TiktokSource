package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0pHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509870pHi {

    @SerializedName("enable_webview_intercept")
    public boolean LIZ = true;

    @SerializedName("pay_intercept_url_array")
    public List<String> LIZIZ;

    @SerializedName("auth_dy_url")
    public String LIZJ;

    @SerializedName("auth_intercept_url_array")
    public List<String> LIZLLL;

    @SerializedName("auth_intercept_url_config")
    public Map<String, C1509890pHk> LJ;

    public final void LJIIIIZZ() {
        this.LIZ = true;
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final Map<String, C1509890pHk> LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }

    public final void LJII() {
        this.LIZJ = "https://aweme.snssdk.com/passport/open/silent_auth/";
    }

    public final void LJFF(List<String> list) {
        this.LIZLLL = list;
    }

    public final void LJI(Map<String, C1509890pHk> map) {
        this.LJ = map;
    }

    public final void LJIIIZ(List<String> list) {
        this.LIZIZ = list;
    }
}
