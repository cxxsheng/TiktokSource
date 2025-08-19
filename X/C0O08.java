package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0O08, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O08 extends C0O0J {

    @SerializedName("layout")
    public final String LIZJ;

    @SerializedName("layout_type")
    public final String LIZLLL;

    @SerializedName("dynamic_render_data_group")
    public final Map<String, String> LJ;

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Map<String, String> LJ() {
        return this.LJ;
    }

    public C0O08(String str, String str2, Map<String, String> map) {
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = map;
    }
}
