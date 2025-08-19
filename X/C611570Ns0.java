package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Ns0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611570Ns0 {

    @SerializedName("item_type")
    public final Integer LIZ;

    @SerializedName("layout_name")
    public final String LIZIZ;

    @SerializedName("layout")
    public final String LIZJ;

    @SerializedName("dynamic_render_data_group")
    public final Map<String, String> LIZLLL;

    @SerializedName("dynamic_event_data_group")
    public final Map<String, List<C0O02>> LJ;

    public final Map<String, List<C0O02>> LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C611570Ns0(Integer num, String str, String str2, Map<String, String> map, Map<String, ? extends List<C0O02>> map2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = map;
        this.LJ = map2;
    }
}
