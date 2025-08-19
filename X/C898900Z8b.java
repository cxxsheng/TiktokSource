package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0Z8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898900Z8b {

    @SerializedName("all_white_list")
    public List<String> LIZ;

    @SerializedName("part_white_list")
    public List<String> LIZIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C898900Z8b() {
        this(null, null);
    }

    public C898900Z8b(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
