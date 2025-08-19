package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob.RefreshMonitor;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingApi;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.notmaintenance.offline.NearbyMallStateManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993740brF implements InterfaceC989220bjx {
    public C989680bkh c;
    public final C976500bPR a = new C976500bPR("nearby_setting_request_monitor");
    public final long b = SystemClock.elapsedRealtime();
    public NearbyPageType d = NearbyPageType.TAB_NEARBY;

    @Override // X.InterfaceC989220bjx
    public final void Ls0(NearbySettingResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        LIZJ(response);
    }

    @Override // X.InterfaceC989220bjx
    public final void U10(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LIZ(e);
    }

    @Override // X.InterfaceC989220bjx
    public final void er0(C993750brG requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        LIZIZ(requestModel);
    }

    public C993740brF(long j) {
    }

    public final void LIZ(Exception exc) {
        Boolean boolValueOf;
        String str;
        String strLIZ;
        C993780brJ c993780brJ;
        Boolean boolValueOf2;
        NearbyNetRetryInterceptor nearbyNetRetryInterceptor = NearbySettingApi.LIZJ;
        if (nearbyNetRetryInterceptor != null) {
            boolValueOf = Boolean.valueOf(nearbyNetRetryInterceptor.a);
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.FALSE;
        if (boolValueOf == null) {
            boolValueOf = bool;
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        NearbyConnectMonitorInterceptor nearbyConnectMonitorInterceptor = NearbySettingApi.LIZLLL;
        nearbyConnectMonitorInterceptor.getClass();
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null && (boolValueOf2 = Boolean.valueOf(iMFPageAbility.z70())) != null) {
            bool = boolValueOf2;
        }
        boolean zBooleanValue2 = bool.booleanValue();
        C976500bPR c976500bPR = this.a;
        Map<String, String> map = nearbyConnectMonitorInterceptor.a;
        NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
        c976500bPR.LIZLLL(map, nearbyMonitorParameterType);
        this.a.LIZJ("total_request_time", String.valueOf(jElapsedRealtime), nearbyMonitorParameterType);
        C976500bPR c976500bPR2 = this.a;
        String str2 = ProfileManager.VERSION;
        if (!zBooleanValue2) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c976500bPR2.LIZJ("in_nearby_tab", str, nearbyMonitorParameterType);
        C976500bPR c976500bPR3 = this.a;
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.d);
        if (nearbyEnterStatusHelperLIZ != null) {
            strLIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
        } else {
            strLIZ = null;
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        c976500bPR3.LIZJ("enter_from", strLIZ, nearbyMonitorParameterType);
        C976500bPR c976500bPR4 = this.a;
        NearbyMallStateManager nearbyMallStateManager = NearbyMallStateManager.LIZ;
        if (!NearbyMallStateManager.LJ()) {
            str2 = "0";
        }
        c976500bPR4.LIZIZ("mall_state", str2, NearbyMonitorParameterType.METRIC);
        C976500bPR c976500bPR5 = this.a;
        if (exc != null) {
            c993780brJ = C997770bxk.LIZIZ(exc);
        } else {
            c993780brJ = new C993780brJ("unknown_error", "");
        }
        c976500bPR5.LJ("", "0", c993780brJ, zBooleanValue, null);
        C989680bkh c989680bkh = this.c;
        if (c989680bkh != null && c989680bkh.LIZJ != null) {
            C972830bJW<RefreshMonitor> c972830bJW = RefreshMonitor.LIZIZ;
            if (C989120bjn.LIZ(this.d) != null) {
                C989680bkh c989680bkh2 = this.c;
                Intrinsics.checkNotNull(c989680bkh2);
                RefreshMonitor.LIZ(c989680bkh2.LIZJ, 301);
            }
            this.c = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d8 A[PHI: r0
      0x01d8: PHI (r0v61 int) = (r0v60 int), (r0v60 int), (r0v62 int) binds: [B:68:0x0140, B:69:0x0142, B:73:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C993750brG r15) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C993740brF.LIZIZ(X.0brG):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r29) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C993740brF.LIZJ(com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse):void");
    }
}
