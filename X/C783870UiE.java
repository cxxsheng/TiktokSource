package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0UiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783870UiE {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("not_float_msg_type_group")
    public ArrayList<Integer> LIZIZ = new ArrayList<>();

    @SerializedName("not_hint_msg_type_group")
    public ArrayList<Integer> LIZJ = new ArrayList<>();

    @SerializedName("not_float_config")
    public Map<String, ? extends List<Integer>> LIZLLL = MapsKt__MapsKt.emptyMap();

    @SerializedName("not_hint_config")
    public Map<String, ? extends List<Integer>> LJ = MapsKt__MapsKt.emptyMap();

    public final Map<String, List<Integer>> LIZ() {
        return this.LIZLLL;
    }

    public final ArrayList<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<Integer>> LIZJ() {
        return this.LJ;
    }

    public final ArrayList<Integer> LIZLLL() {
        return this.LIZJ;
    }
}
