package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.InfrastructureApi;
import com.bytedance.iac.iacGen.impl.InfrastructureImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qjb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565600qjb {
    public static final InfrastructureApi LIZ(IaC iaC) {
        InfrastructureApi infrastructureApiLIZJ;
        Intrinsics.checkNotNullParameter(iaC, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(InfrastructureApi.class, false);
        if (serviceFromMap != null) {
            infrastructureApiLIZJ = (InfrastructureApi) serviceFromMap;
        } else {
            infrastructureApiLIZJ = InfrastructureImpl.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(infrastructureApiLIZJ, "getService(...)");
        return infrastructureApiLIZJ;
    }
}
