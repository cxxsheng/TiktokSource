package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.IntegrationApi;
import com.bytedance.iac.iacGen.impl.IntegrationImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214051BeK {
    public static final IntegrationApi LIZ(IaC iaC) {
        IntegrationApi integrationApiLIZLLL;
        Intrinsics.checkNotNullParameter(iaC, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IntegrationApi.class, false);
        if (serviceFromMap != null) {
            integrationApiLIZLLL = (IntegrationApi) serviceFromMap;
        } else {
            integrationApiLIZLLL = IntegrationImpl.LIZLLL();
        }
        Intrinsics.checkNotNullExpressionValue(integrationApiLIZLLL, "getService(...)");
        return integrationApiLIZLLL;
    }
}
