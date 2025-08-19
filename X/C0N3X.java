package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0N3X, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3X extends C0NAC {

    @SerializedName("use_idle")
    public final int LJIIJ;

    @SerializedName("load_delay_time")
    public final Long LJIIJJI;

    @SerializedName("invalid_by_schema")
    public final boolean LJIIL;

    @SerializedName("invalid_schema_contains_str")
    public final List<String> LJIILIIL;

    @SerializedName("preload_in_work_thread")
    public final boolean LJIILJJIL;

    @SerializedName("thread_strategy")
    public final Map<String, Integer> LJIILL;

    public final boolean LJII() {
        return this.LJIIL;
    }

    public final List<String> LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final Long LJIIIZ() {
        return this.LJIIJJI;
    }

    public final boolean LJIIJ() {
        return this.LJIILJJIL;
    }

    public final Map<String, Integer> LJIIJJI() {
        return this.LJIILL;
    }

    public final int LJIIL() {
        return this.LJIIJ;
    }

    public C0N3X() {
        this(null, 0, null, null, null, null, null, null, 0, null, true, null, false, null);
    }

    public C0N3X(List<String> list, int i, List<Integer> list2, List<Integer> list3, List<String> list4, List<Integer> list5, Map<String, Integer> map, Integer num, int i2, Long l, boolean z, List<String> list6, boolean z2, Map<String, Integer> map2) {
        super(list, i, list2, list3, list4, list5, map, num, false, null);
        this.LJIIJ = i2;
        this.LJIIJJI = l;
        this.LJIIL = z;
        this.LJIILIIL = list6;
        this.LJIILJJIL = z2;
        this.LJIILL = map2;
    }
}
