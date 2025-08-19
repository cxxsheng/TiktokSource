package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C601402Gb {

    @SerializedName("module_config")
    public final Map<String, C2282561EFv> LIZ;

    @SerializedName("allowed_domain")
    public final Map<String, ArrayList<String>> LIZIZ;

    public final Map<String, ArrayList<String>> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C2282561EFv> LIZIZ() {
        return this.LIZ;
    }

    public C601402Gb() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C601402Gb(Map<String, C2282561EFv> moduleConfig, Map<String, ? extends ArrayList<String>> allowedDomain) {
        Intrinsics.checkNotNullParameter(moduleConfig, "moduleConfig");
        Intrinsics.checkNotNullParameter(allowedDomain, "allowedDomain");
        this.LIZ = moduleConfig;
        this.LIZIZ = allowedDomain;
    }
}
