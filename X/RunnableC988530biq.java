package X;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob.RefreshMonitor;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC988530biq implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearbyC2Diamond a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ C993750brG d;

    public RunnableC988530biq(NearbyC2Diamond nearbyC2Diamond, String str, Integer num, C993750brG c993750brG) {
        this.a = nearbyC2Diamond;
        this.b = str;
        this.c = num;
        this.d = c993750brG;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String imprId;
        Boolean boolValueOf;
        MutableLiveData<C1001030c30> mutableLiveData;
        C1001030c30 value;
        boolean z;
        MutableLiveData<NearbySettingResponse> mutableLiveData2;
        NearbySettingResponse value2;
        LogPbBean logPbBean;
        NearbyDiamondVM nearbyDiamondVM = this.a.N;
        if (nearbyDiamondVM != null && (mutableLiveData2 = nearbyDiamondVM.f) != null && (value2 = mutableLiveData2.getValue()) != null && (logPbBean = value2.logPb) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        NearbyDiamondVM nearbyDiamondVM2 = this.a.N;
        if (nearbyDiamondVM2 != null && (mutableLiveData = nearbyDiamondVM2.A) != null && (value = mutableLiveData.getValue()) != null) {
            if (value.LIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (TextUtils.equals(this.b, imprId)) {
            LruCache<String, C989620bkb> lruCache = C988770bjE.LIZ;
            if (!C988770bjE.LIZ(this.b) && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                Integer num = this.c;
                if (num != null) {
                    C993750brG c993750brG = this.d;
                    num.intValue();
                    c993750brG.LJIIL = new C989680bkh(0, 0, new C989620bkb(null, null, -1, null, null, num, null, null, null), true);
                }
                C972830bJW<RefreshMonitor> c972830bJW = RefreshMonitor.LIZIZ;
                RefreshMonitor refreshMonitorLIZ = C989120bjn.LIZ(this.a.a.getPageType());
                if (refreshMonitorLIZ != null) {
                    refreshMonitorLIZ.LJ(this.b);
                }
                boolean z2 = C962600b31.LIZ;
                if (C962600b31.LIZ(this.a.a.getPageType())) {
                    NearbyC2Diamond nearbyC2Diamond = this.a;
                    NearbyDiamondVM nearbyDiamondVM3 = nearbyC2Diamond.N;
                    if (nearbyDiamondVM3 != null) {
                        nearbyDiamondVM3.bl1(this.d, nearbyC2Diamond.a);
                    }
                } else {
                    NearbyC2Diamond nearbyC2Diamond2 = this.a;
                    NearbyDiamondVM nearbyDiamondVM4 = nearbyC2Diamond2.N;
                    if (nearbyDiamondVM4 != null) {
                        nearbyDiamondVM4.al1(this.d, nearbyC2Diamond2.a, false);
                    }
                }
                this.a.A = false;
                return;
            }
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            C972830bJW<RefreshMonitor> c972830bJW2 = RefreshMonitor.LIZIZ;
            RefreshMonitor refreshMonitorLIZ2 = C989120bjn.LIZ(this.a.a.getPageType());
            if (refreshMonitorLIZ2 == null) {
                return;
            }
            refreshMonitorLIZ2.LIZLLL(this.b, imprId, "delay", this.a.B);
            return;
        }
        C972830bJW<RefreshMonitor> c972830bJW3 = RefreshMonitor.LIZIZ;
        RefreshMonitor refreshMonitorLIZ3 = C989120bjn.LIZ(this.a.a.getPageType());
        if (refreshMonitorLIZ3 != null) {
            refreshMonitorLIZ3.LIZLLL(this.b, imprId, null, this.a.B);
        }
        this.a.A = false;
    }
}
