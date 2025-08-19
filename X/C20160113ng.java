package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import org.json.JSONObject;

/* renamed from: X.13ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20160113ng implements InterfaceC20053613Rr {
    public static volatile C20160113ng a;

    @Override // X.InterfaceC20053613Rr
    public final /* synthetic */ void onAllUrlInvalid(String str, boolean z) {
    }

    @Override // X.InterfaceC20053613Rr
    public final void onDownloadProgress(String str, long j, long j2) {
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
        C1024360ced.LIZIZ(this, i, jSONObject);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
        C1024360ced.LIZJ(this, str, i, i2, str2);
    }

    @Override // X.InterfaceC20053613Rr
    public void onLogInfoEvent(long j, long j2, String str) {
        if (j <= 0) {
            return;
        }
        ApmAgent.trafficStats(j, "play", UGCMonitor.TYPE_VIDEO, "play", null, null);
    }
}
