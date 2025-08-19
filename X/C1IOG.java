package X;

import com.bytedance.iac.iacGen.api.FinancialApi;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.impl.FinancialImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IOG, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOG extends C2399561Ipr {
    @Override // com.bytedance.android.livehostapi.business.IHostWallet
    public final String getCJAppId() {
        LiveHostOuterService.LJ().enableBoe();
        return "800047842219";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostWallet
    public final String getCJMerchantId() {
        LiveHostOuterService.LJ().enableBoe();
        return "1200004784";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostWallet
    public final boolean isFinancialVisible() {
        FinancialApi financialApiLIZ;
        Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FinancialApi.class, false);
        if (serviceFromMap != null) {
            financialApiLIZ = (FinancialApi) serviceFromMap;
        } else {
            financialApiLIZ = FinancialImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(financialApiLIZ, "getService(...)");
        financialApiLIZ.getIntegration_control().getClass();
        return true;
    }
}
