package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0bN6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975050bN6 {

    @SerializedName("enable")
    public final Integer LIZ;

    @SerializedName("scene_config")
    public final Map<String, C987620bhN> LIZIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Map<String, C987620bhN> LIZIZ() {
        return this.LIZIZ;
    }

    public C975050bN6() {
        this(0, MapsKt__MapsKt.emptyMap());
    }

    public C975050bN6(Integer num, Map<String, C987620bhN> map) {
        this.LIZ = num;
        this.LIZIZ = map;
    }
}
