package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0zxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920050zxI {

    @SerializedName("enable")
    public final Integer LIZ;

    @SerializedName("scene_config")
    public final Map<String, C1920060zxJ> LIZIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Map<String, C1920060zxJ> LIZIZ() {
        return this.LIZIZ;
    }

    public C1920050zxI() {
        this(0, MapsKt__MapsKt.emptyMap());
    }

    public C1920050zxI(Integer num, Map<String, C1920060zxJ> map) {
        this.LIZ = num;
        this.LIZIZ = map;
    }
}
