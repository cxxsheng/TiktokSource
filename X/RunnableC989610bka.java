package X;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob.RefreshMonitor;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC989610bka implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearbyFullScreenFragmentPanel a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ C993750brG d;

    public RunnableC989610bka(NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel, String str, Integer num, C993750brG c993750brG) {
        this.a = nearbyFullScreenFragmentPanel;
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
        C999310c0E c999310c0E = this.a.l4;
        if (c999310c0E != null && (mutableLiveData2 = c999310c0E.f) != null && (value2 = mutableLiveData2.getValue()) != null && (logPbBean = value2.logPb) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        C999310c0E c999310c0E2 = this.a.l4;
        if (c999310c0E2 != null && (mutableLiveData = c999310c0E2.A) != null && (value = mutableLiveData.getValue()) != null) {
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
                RefreshMonitor refreshMonitorLIZ = C989120bjn.LIZ(this.a.LLZ().getPageType());
                if (refreshMonitorLIZ != null) {
                    refreshMonitorLIZ.LJ(this.b);
                }
                NearbyFullScreenFragmentPanel.k(this.a, false, false, false, 0, null, this.d, 28);
                this.a.V4 = false;
                return;
            }
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            C972830bJW<RefreshMonitor> c972830bJW2 = RefreshMonitor.LIZIZ;
            RefreshMonitor refreshMonitorLIZ2 = C989120bjn.LIZ(this.a.LLZ().getPageType());
            if (refreshMonitorLIZ2 == null) {
                return;
            }
            refreshMonitorLIZ2.LIZLLL(this.b, imprId, "delay", this.a.W4);
            return;
        }
        C972830bJW<RefreshMonitor> c972830bJW3 = RefreshMonitor.LIZIZ;
        RefreshMonitor refreshMonitorLIZ3 = C989120bjn.LIZ(this.a.LLZ().getPageType());
        if (refreshMonitorLIZ3 != null) {
            refreshMonitorLIZ3.LIZLLL(this.b, imprId, null, this.a.W4);
        }
        this.a.V4 = false;
    }
}
