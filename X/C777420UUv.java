package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777420UUv {

    @SerializedName("config")
    public Map<Integer, Integer> LIZ;

    public final Map<Integer, Integer> LIZ() {
        return this.LIZ;
    }

    public C777420UUv() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public C777420UUv(Map<Integer, Integer> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }
}
