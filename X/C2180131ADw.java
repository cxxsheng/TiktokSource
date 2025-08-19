package X;

import com.bytedance.ies.fluent2.net.RequestType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180131ADw<Response, RequestParam> {
    public final Map<RequestType, RequestParam> LIZ;
    public final Map<RequestType, C1AFJ<Response>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2180131ADw) {
            return CheckNpe.checkEqual(((C2180131ADw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataSourceSaveStateInfo:%s,%s", LIZ());
    }

    public C2180131ADw(Map<RequestType, RequestParam> requestParamMap, Map<RequestType, C1AFJ<Response>> responseMap) {
        Intrinsics.checkNotNullParameter(requestParamMap, "requestParamMap");
        Intrinsics.checkNotNullParameter(responseMap, "responseMap");
        this.LIZ = requestParamMap;
        this.LIZIZ = responseMap;
    }
}
