package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0i6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234010i6m {

    @SerializedName("enable")
    public final Integer LIZ;

    @SerializedName("support_scene")
    public final List<String> LIZIZ;

    @SerializedName("allow_caller_id")
    public final List<String> LIZJ;

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C1234010i6m() {
        this(0, null, null);
    }

    public C1234010i6m(Integer num, List<String> list, List<String> list2) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
