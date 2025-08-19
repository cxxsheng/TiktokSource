package X;

import com.bytedance.squirtle.security.network.NormalizePolicy;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0261, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0261 {

    @SerializedName("url_pipers")
    public final Map<String, List<String>> LIZ;

    @SerializedName("url_piper_expiry")
    public final Map<String, Integer> LIZIZ;

    @SerializedName("log_filters")
    public final List<C5752025z> LIZJ;

    @SerializedName("url_normalize_policy")
    public final NormalizePolicy LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0261) {
            return CheckNpe.checkEqual(((AnonymousClass0261) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HybridLogbookConfig:%s,%s,%s,%s", LIZ());
    }

    public final NormalizePolicy LIZIZ() {
        return this.LIZLLL;
    }

    public AnonymousClass0261() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), new NormalizePolicy(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0261(Map<String, ? extends List<String>> map, Map<String, Integer> map2, List<C5752025z> list, NormalizePolicy normalizePolicy) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = list;
        this.LIZLLL = normalizePolicy;
    }
}
