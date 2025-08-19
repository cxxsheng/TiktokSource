package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0NkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606880NkR {

    @SerializedName("sort_types")
    public final List<C0NRB> LIZ;

    @SerializedName("layout_type")
    public final Integer LIZIZ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final List<C0NRB> LIZIZ() {
        return this.LIZ;
    }

    public C606880NkR() {
        this(null, null);
    }

    public C606880NkR(List<C0NRB> list, Integer num) {
        this.LIZ = list;
        this.LIZIZ = num;
    }
}
