package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.03O7, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03O7 {

    @SerializedName("constraints")
    public final List<C0O1S> LIZ;

    @SerializedName("constraint_options")
    public final Map<String, Object> LIZIZ;

    public final List<C0O1S> LIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZIZ;
    }

    public C03O7(List<C0O1S> list, Map<String, ? extends Object> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
