package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.03HH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03HH {

    @SerializedName("trans_params")
    public final List<String> LIZ;

    @SerializedName("events")
    public final List<String> LIZIZ;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C03HH() {
        this(null, null);
    }

    public C03HH(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
