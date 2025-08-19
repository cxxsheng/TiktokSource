package com.bytedance.android.format.revenue;

import X.InterfaceC1634710sX4;
import android.content.Context;
import com.bytedance.android.format.revenue.scope.FormatRevenueGlobalScope;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.format.service.FormatSendGiftService;
import com.bytedance.android.scope.ScopeManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FormatRevenueServiceImpl implements IFormatRevenueService {
    @Override // com.bytedance.android.format.revenue.IFormatRevenueService
    public InterfaceC1634710sX4 createRevenueInstance(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormatRevenueInitializer.INSTANCE.ensureInitialized();
        return new InterfaceC1634710sX4(context) { // from class: X.0swi
            public final Context LIZ;
            public final FormatRevenueInstanceScope LIZIZ;
            public final C1634670sX0 LIZJ;

            @Override // X.InterfaceC1634720sX5
            public final C1634670sX0 LIZJ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1634720sX5
            public final Context getContext() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1634720sX5
            public final FormatRevenueInstanceScope getScope() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1634720sX5
            public final void start() {
                C21234017wV.LIZ(this.LIZIZ);
                C1640940sh7.LIZ = this;
            }

            @Override // X.InterfaceC1634710sX4
            public final void LIZIZ() {
                ((FormatSendGiftService) C1486800ogV.LIZ(FormatSendGiftService.class)).b = null;
            }

            @Override // X.InterfaceC1634720sX5
            public final void stop() {
                C1640940sh7.LIZ = null;
                C21234017wV.LIZJ(this.LIZIZ);
                ((LinkedHashMap) this.LIZJ.LIZ).clear();
            }

            @Override // X.InterfaceC1634710sX4
            public final <T> T getService(Class<T> serviceCls) {
                Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
                ScopeManager scopeManager = ScopeManager.LIZ;
                FormatRevenueInstanceScope formatRevenueInstanceScope = this.LIZIZ;
                scopeManager.getClass();
                return (T) ScopeManager.LJFF(formatRevenueInstanceScope, serviceCls);
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ = context;
                FormatRevenueGlobalScope.Companion.getClass();
                FormatRevenueInstanceScope.__ScopeImpl __scopeimpl = new FormatRevenueInstanceScope.__ScopeImpl(C21075817Sv.LIZIZ);
                __scopeimpl.setInstance(this);
                __scopeimpl.__buildScope();
                this.LIZIZ = __scopeimpl;
                this.LIZJ = new C1634670sX0();
            }

            @Override // X.InterfaceC1634710sX4
            public final void LIZ(Map<String, String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                FormatSendGiftService formatSendGiftService = (FormatSendGiftService) C1486800ogV.LIZ(FormatSendGiftService.class);
                ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("format gift start");
                formatSendGiftService.b = params;
            }
        };
    }
}
