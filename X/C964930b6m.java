package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0b6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964930b6m {

    @SerializedName("allow_host_list")
    public final List<String> LIZ;

    @SerializedName("allow_regex_list")
    public final List<String> LIZIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C964930b6m() {
        this(null, null);
    }

    public C964930b6m(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
