package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListStyleDTO;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Nkc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606990Nkc {

    @SerializedName("sort_types")
    public final List<C0NRB> LIZ;

    @SerializedName("layout_type")
    public final Integer LIZIZ;

    @SerializedName("layout_styles")
    public final Map<String, Map<Integer, ECHybridListStyleDTO>> LIZJ;

    @SerializedName("sub_category_list")
    public final List<C610750Nqg> LIZLLL;

    @SerializedName("child_category_list")
    public final List<C607270Nl4> LJ;

    @SerializedName("filter_type")
    public final List<C606860NkP> LJFF;

    public final List<C607270Nl4> LIZ() {
        return this.LJ;
    }

    public final List<C606860NkP> LIZIZ() {
        return this.LJFF;
    }

    public final Map<String, Map<Integer, ECHybridListStyleDTO>> LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final List<C0NRB> LJ() {
        return this.LIZ;
    }

    public final List<C610750Nqg> LJFF() {
        return this.LIZLLL;
    }

    public C606990Nkc() {
        this(null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C606990Nkc(List<C0NRB> list, Integer num, Map<String, ? extends Map<Integer, ECHybridListStyleDTO>> map, List<C610750Nqg> list2, List<C607270Nl4> list3, List<C606860NkP> list4) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = map;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = list4;
    }
}
