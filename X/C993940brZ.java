package X;

import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingApi;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* renamed from: X.0brZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993940brZ extends C2244551CmQ<C413100G1p, InterfaceC993950bra> {
    public C993740brF a;
    public C993750brG b;
    public final DopDiamondTraceHelper c;

    public C993940brZ() {
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        C972830bJW<DopDiamondTraceHelper> c972830bJW = DopDiamondTraceHelper.LJIIIIZZ;
        this.c = C989080bjj.LIZ(nearbyPageType);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        super.onSuccess();
        C998770bzM c998770bzM = C998760bzL.LIZ;
        C998760bzL.LJ = 0;
        NearbySettingApi.LIZLLL.getClass();
        C993740brF c993740brF = this.a;
        if (c993740brF != null) {
            c993740brF.LIZJ((NearbySettingResponse) this.mModel.getData());
        }
        DopDiamondTraceHelper dopDiamondTraceHelper = this.c;
        if (dopDiamondTraceHelper != null) {
            dopDiamondTraceHelper.LIZ("settings_request", null, (NearbySettingResponse) this.mModel.getData());
            this.c.LJFF("before_sdk_process");
        }
        ((InterfaceC993950bra) this.mView).nQ((NearbySettingResponse) this.mModel.getData(), this.b);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        super.onFailed(exc);
        C998770bzM c998770bzM = C998760bzL.LIZ;
        C998760bzL.LJ = 0;
        C993740brF c993740brF = this.a;
        if (c993740brF != null) {
            c993740brF.LIZ(exc);
        }
        DopDiamondTraceHelper dopDiamondTraceHelper = this.c;
        if (dopDiamondTraceHelper != null) {
            dopDiamondTraceHelper.LIZLLL();
        }
        ((InterfaceC993950bra) this.mView).i20(exc);
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        DopDiamondTraceHelper dopDiamondTraceHelper = this.c;
        if (dopDiamondTraceHelper != null) {
            dopDiamondTraceHelper.LJFF("before_request");
            dopDiamondTraceHelper.LIZ("before_request", null, null);
            dopDiamondTraceHelper.LJFF("settings_request");
        }
        boolean zSendRequest = super.sendRequest(objArr);
        if (zSendRequest) {
            C993740brF c993740brF = new C993740brF(jCurrentTimeMillis);
            this.a = c993740brF;
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof C993750brG) {
                    C993750brG c993750brG = (C993750brG) obj;
                    c993740brF.LIZIZ(c993750brG);
                    this.b = c993750brG;
                }
            } else {
                c993740brF.LIZIZ(null);
                this.b = null;
                return zSendRequest;
            }
        }
        return zSendRequest;
    }
}
