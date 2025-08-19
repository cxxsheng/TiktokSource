package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02LM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LM {
    public final String LIZ;
    public final Map<String, C617302Me> LIZIZ;
    public final JSONObject LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02LM) {
            return CheckNpe.checkEqual(((C02LM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PagePrefetchConfig:%s,%s,%s,%s", LIZ());
    }

    public C02LM(String version, Map<String, C617302Me> requestConfigs, JSONObject jsbPaths, int i) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(requestConfigs, "requestConfigs");
        Intrinsics.checkNotNullParameter(jsbPaths, "jsbPaths");
        this.LIZ = version;
        this.LIZIZ = requestConfigs;
        this.LIZJ = jsbPaths;
        this.LIZLLL = i;
    }
}
