package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;

/* renamed from: X.0yJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856850yJM implements InterfaceC821620W4v {
    @Override // X.InterfaceC821620W4v
    public final boolean LIZIZ() {
        return EnterpriseModeManager.LIZJ();
    }

    @Override // X.InterfaceC821620W4v
    public final boolean isSupportImEnterpriseMode() {
        return EnterpriseModeManager.LIZLLL();
    }

    @Override // X.InterfaceC821620W4v
    public final int LIZ() {
        return C1754050vdY.LJ().LIZ.getInt("enable_enterprise_active_by_privacy", 0);
    }

    @Override // X.InterfaceC821620W4v
    public final boolean LIZJ() {
        if (!EnterpriseModeManager.LIZJ() || EnterpriseModeManager.LIZIZ() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC821620W4v
    public final int LIZLLL() {
        return C1754050vdY.LJ().LIZ.getInt("consult_ants_number_show", 0);
    }

    @Override // X.InterfaceC821620W4v
    public final boolean LJ() {
        if (EnterpriseModeManager.LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC821620W4v
    public final String LJII() {
        if (EnterpriseModeManager.LIZJ()) {
            return "企业版";
        }
        return "个人版";
    }

    @Override // X.InterfaceC821620W4v
    public final void LJFF(int i) {
        C1754050vdY.LJ().LIZ.storeInt("consult_ants_number_show", i);
    }

    @Override // X.InterfaceC821620W4v
    public final void LJI(int i) {
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveStatusManager updateEnterpriseActiveStatusPrivacy: ");
        sb.append(i);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        C1754050vdY.LJ().LIZ.storeInt("enable_enterprise_active_by_privacy", i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        if (UserActiveStatusManager.LJIILIIL().LIZIZ != z) {
            UserActiveStatusManager.LJIILIIL().LIZIZ = z;
        }
        UserActiveStatusManager.LJJIJ("updateEnterpriseActiveStatusPrivacy", false, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager$updateEnterpriseActiveStatusPrivacy$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        });
    }
}
