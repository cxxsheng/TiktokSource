package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC473810IbI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ C473820IbJ b;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i;
        int i2;
        LoadStateManager loadStateManager = (LoadStateManager) this.a.getService(LoadStateManager.class);
        Boolean boolValueOf = Boolean.valueOf(((LoadStateManager) this.a.getService(LoadStateManager.class)).isDomready);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlankDetect, isDomReady: ");
        sb.append(boolValueOf);
        sb.append(", isBlank: ");
        sb.append(this.b.LIZJ);
        BdpLogger.e("InnerEventHelper", StringBuilderCache.release(sb));
        if (((RemoteDebugManager) this.a.getService(RemoteDebugManager.class)).isPerformanceTest()) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (this.b.LIZJ) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("is_blank", i);
                if (this.b.LIZLLL) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("is_abnormal_render", i2);
                ((GameTimeline) this.a.getService(GameTimeline.class)).sendGamePerformanceToIDE(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.InnerEventHelper$18", "ru", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendGamePerformance error ");
                sb2.append(e.getMessage());
                BdpLogger.e("InnerEventHelper", StringBuilderCache.release(sb2));
            }
        }
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_blank_screen_detect", this.a, null, null);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ.kv("mp_id", this.a.getAppInfo().getAppId());
        c473260IaPLIZ.LIZ.kv("detect_duration", Long.valueOf(this.b.LJI));
        c473260IaPLIZ.LIZ.kv("total_duration", Long.valueOf(this.b.LJIIJ));
        c473260IaPLIZ.LIZ.kv("is_blank", Integer.valueOf(this.b.LIZJ ? 1 : 0));
        c473260IaPLIZ.LIZ.kv("screen_pic", this.b.LJ);
        c473260IaPLIZ.LIZ.kv("is_domready", Integer.valueOf(boolValueOf.booleanValue() ? 1 : 0));
        c473260IaPLIZ.LIZ.kv("blank_js_error", this.b.LJFF);
        c473260IaPLIZ.LIZ.kv("stay_duration", Long.valueOf(System.currentTimeMillis() - ((PerformanceService) this.a.getService(PerformanceService.class)).getStartTime()));
        c473260IaPLIZ.LIZ.kv("load_state", loadStateManager.getLoadState());
        c473260IaPLIZ.LIZ.kv("is_abnormal_render", Integer.valueOf(this.b.LIZLLL ? 1 : 0));
        c473260IaPLIZ.LIZ.kv("screenshot_duration", Long.valueOf(this.b.LJIIIIZZ));
        c473260IaPLIZ.LIZ.kv("abnormal_render_detect_duration", Long.valueOf(this.b.LJII));
        c473260IaPLIZ.LIZ.kv("upload_duration", Long.valueOf(this.b.LJIIIZ));
        c473260IaPLIZ.LIZ.kv("total_duration", Long.valueOf(this.b.LJIIJ));
        c473260IaPLIZ.LIZ.kv("scene_name", this.b.LJIIJJI);
        c473260IaPLIZ.LIZ();
    }

    public RunnableC473810IbI(BdpAppContext bdpAppContext, C473820IbJ c473820IbJ) {
        this.a = bdpAppContext;
        this.b = c473820IbJ;
    }
}
