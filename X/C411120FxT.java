package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0FxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411120FxT {

    @SerializedName("scene_type")
    public final Integer LIZ;

    @SerializedName("scene_id")
    public final List<String> LIZIZ;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C411120FxT() {
        this(null, null);
    }

    public C411120FxT(Integer num, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = list;
    }
}
