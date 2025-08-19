package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0N3Y, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3Y extends C0NAC {

    @SerializedName("common_components_templates")
    public final List<String> LJIIJ;

    @SerializedName("cards_components_templates")
    public final Map<String, List<String>> LJIIJJI;

    public final Map<String, List<String>> LJII() {
        return this.LJIIJJI;
    }

    public final List<String> LJIIIIZZ() {
        return this.LJIIJ;
    }

    public C0N3Y() {
        this(null, 0, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0N3Y(List<String> list, int i, List<Integer> list2, List<Integer> list3, List<String> list4, List<Integer> list5, Map<String, Integer> map, Integer num, List<String> list6, Map<String, ? extends List<String>> map2) {
        super(list, i, list2, list3, list4, list5, map, num, false, null);
        this.LJIIJ = list6;
        this.LJIIJJI = map2;
    }
}
