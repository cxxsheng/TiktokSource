package X;

import android.net.Uri;
import android.os.Handler;
import com.bytedance.ies.bullet.pool.PoolKit;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0psw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532950psw implements IPreRenderCallback {
    public final /* synthetic */ IPreRenderCallback LIZ;
    public final /* synthetic */ Uri LIZIZ;
    public final /* synthetic */ PoolKit LIZJ;
    public final /* synthetic */ Ref.LongRef LIZLLL;
    public final /* synthetic */ String LJ;

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
    public final void onSuccess(String sessionId) throws JSONException {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ.onSuccess(sessionId);
        C530460KkT.LIZ(this.LIZIZ, "load_success", this.LIZJ.config.getPreRenderPoolSize(), this.LIZJ.mKeyPreRenderPool.LIZIZ(), null, this.LIZJ.bid);
        if (this.LIZLLL.element > 0) {
            Handler mainHandler = this.LIZJ.getMainHandler();
            final PoolKit poolKit = this.LIZJ;
            final Uri uri = this.LIZIZ;
            final String str = this.LJ;
            mainHandler.postDelayed(new Runnable() { // from class: X.0psv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    poolKit.remove(uri, str, "timeout");
                    Uri schema = uri;
                    int preRenderPoolSize = poolKit.config.getPreRenderPoolSize();
                    int iLIZIZ = poolKit.mKeyPreRenderPool.LIZIZ();
                    String bid = poolKit.bid;
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(bid, "bid");
                    ReportInfo reportInfo = new ReportInfo("bdx_monitor_xpool_clear_view", null, null, null, null, Boolean.FALSE, null, null);
                    reportInfo.setPageIdentifier(new C1224980hsD(schema));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "timer");
                    jSONObject.put("max_count", preRenderPoolSize);
                    jSONObject.put("remaining_count", preRenderPoolSize - iLIZIZ);
                    reportInfo.setCategory(jSONObject);
                    IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(bid, IMonitorReportService.class);
                    if (iMonitorReportService != null) {
                        iMonitorReportService.report(reportInfo);
                    }
                }
            }, this.LIZLLL.element);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
    public final void onFailed(PoolResult result, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.onFailed(result, str);
        C530460KkT.LIZ(this.LIZIZ, "load_failed", this.LIZJ.config.getPreRenderPoolSize(), this.LIZJ.mKeyPreRenderPool.LIZIZ(), str, this.LIZJ.bid);
    }

    public C1532950psw(IPreRenderCallback iPreRenderCallback, Uri uri, PoolKit poolKit, Ref.LongRef longRef, String str) {
        this.LIZ = iPreRenderCallback;
        this.LIZIZ = uri;
        this.LIZJ = poolKit;
        this.LIZLLL = longRef;
        this.LJ = str;
    }
}
