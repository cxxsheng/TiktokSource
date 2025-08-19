package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0pcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522560pcB extends C1522510pc6 {

    @SerializedName("scene_match_map")
    public final Map<String, List<Long>> LIZ;

    public final Map<String, List<Long>> LIZ() {
        return this.LIZ;
    }

    public C1522560pcB() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1522560pcB(Map<String, ? extends List<Long>> map) {
        this.LIZ = map;
    }
}
