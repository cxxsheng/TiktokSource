package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377110lpa {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final Map<String, List<String>> LIZJ;
    public final Map<String, List<String>> LIZLLL;
    public final Map<String, JsonObject> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1377110lpa) {
            return CheckNpe.checkEqual(((C1377110lpa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BTCInfoModel:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1377110lpa(String mainSpaceId, List<String> spaceIdList, Map<String, ? extends List<String>> staticStrategies, Map<String, ? extends List<String>> dynamicStrategies, Map<String, JsonObject> staticStruct) {
        Intrinsics.checkNotNullParameter(mainSpaceId, "mainSpaceId");
        Intrinsics.checkNotNullParameter(spaceIdList, "spaceIdList");
        Intrinsics.checkNotNullParameter(staticStrategies, "staticStrategies");
        Intrinsics.checkNotNullParameter(dynamicStrategies, "dynamicStrategies");
        Intrinsics.checkNotNullParameter(staticStruct, "staticStruct");
        this.LIZ = mainSpaceId;
        this.LIZIZ = spaceIdList;
        this.LIZJ = staticStrategies;
        this.LIZLLL = dynamicStrategies;
        this.LJ = staticStruct;
    }
}
