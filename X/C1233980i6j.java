package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0i6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233980i6j {

    @SerializedName("enable")
    public final Integer LIZ;

    @SerializedName("pre_connect_domain")
    public final List<String> LIZIZ;

    @SerializedName("support_scene")
    public final List<String> LIZJ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C1233980i6j() {
        this(0, null, null);
    }

    public C1233980i6j(Integer num, List<String> list, List<String> list2) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
