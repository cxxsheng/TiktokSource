package X;

import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.concurrent.Callable;

/* renamed from: X.1BJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final /* synthetic */ class CallableC2207021BJh implements Callable {
    public final /* synthetic */ PermissionStateReporter a;
    public final /* synthetic */ IBDNetworkTagContextProvider b;

    public /* synthetic */ CallableC2207021BJh(PermissionStateReporter permissionStateReporter, BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter) {
        this.a = permissionStateReporter;
        this.b = bDNetworkTagContextProviderAdapter;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int locationMode;
        int iLIZIZ;
        PermissionStateReporter permissionStateReporter = this.a;
        IBDNetworkTagContextProvider iBDNetworkTagContextProvider = this.b;
        permissionStateReporter.getClass();
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(iBDNetworkTagContextProvider).second;
        boolean z = false;
        int i = 1;
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && ABManager.getInstance().getBooleanValue(true, "permission_report_gps_access_experiment", 31744, true)) {
            locationMode = LocationUtil.getLocationMode(AppContextManager.INSTANCE.getApplicationContext());
            iLIZIZ = PermissionManager.checkLocationPermissions(AppContextManager.INSTANCE.getApplicationContext(), true);
        } else {
            locationMode = 0;
            iLIZIZ = C1294110jfi.LIZIZ();
        }
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        int i2 = !c19343610fH.LIZIZ().LIZ() ? 1 : 0;
        if (c19343610fH.LIZIZ().LIZLLL() != 1) {
            z = true;
        }
        PermissionStateReporter.ReportPermissionApi reportPermissionApi = permissionStateReporter.b;
        if (!z) {
            i = 2;
        }
        reportPermissionApi.report(str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(locationMode), Integer.valueOf(iLIZIZ));
        return null;
    }
}
