package X;

import com.bytedance.keva.Keva;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19512011Fj {
    public transient String LIZ;

    @SerializedName("url")
    public String LIZIZ;

    @SerializedName("text")
    public String LIZJ;

    @SerializedName("big_divider")
    public Boolean LIZLLL;

    @SerializedName("need_show_dot")
    public Boolean LJ;

    @SerializedName("item_type")
    public String LJFF;

    @SerializedName("schemas")
    public Map<String, String> LJI;

    @SerializedName("schema_query")
    public Set<String> LJII;

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LIZ() {
        String str = this.LJFF;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C19512011Fj() {
        Boolean bool = Boolean.FALSE;
        this.LIZLLL = bool;
        this.LJ = bool;
    }

    public final boolean LJ() {
        Set<String> set = this.LJII;
        if (set == null || !set.contains("enter_from")) {
            return false;
        }
        return true;
    }

    public final boolean LJFF() {
        return Intrinsics.areEqual(this.LIZLLL, Boolean.TRUE);
    }

    public String LIZIZ() {
        String str = this.LIZ;
        if (str == null) {
            Map<String, String> map = this.LJI;
            if (map != null) {
                return map.get("Android");
            }
            return null;
        }
        return str;
    }

    public final boolean LJI() {
        if (!Intrinsics.areEqual(this.LJ, Boolean.TRUE)) {
            return false;
        }
        Keva keva = C0UX3.LIZ;
        String itemType = LIZ();
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        if (C0UX3.LIZ.getBoolean(C0UX3.LIZ(itemType), false)) {
            return false;
        }
        return true;
    }
}
