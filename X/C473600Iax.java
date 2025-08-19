package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpCrashCallback;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.event.MiniAppEventSender;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONObject;

/* renamed from: X.0Iax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C473600Iax implements BdpCrashCallback {
    public final /* synthetic */ Context LIZ;

    public C473600Iax(Context context) {
        this.LIZ = context;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpCrashCallback
    public final void onCrash(final String str, final String str2, Thread thread) {
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_opt_block_alog_ab");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("enable", false)) {
            BlockALog.unblock();
        }
        AppBrandLogger.e("MiniAppInitializer", "BdpCrashCallback", str, str2, thread);
        BdpExceptionMonitor.reportExceptionEvent(null, null, str, null, null, null, C482950Iq2.LIZIZ(null, null, null, new JSONObject()), MiniAppEventSender.LIZ);
        C0J9U.LJFF(new Runnable() { // from class: X.0Iay
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C483820IrR.LIZIZ().notifyMiniAppProcessCrash(ProcessUtils.getCurProcessName(this.c.LIZ.getApplicationContext()), str2);
                AppBrandLogger.e("MiniAppInitializer", "BdpCrashCallback", str, str2);
            }
        }, ThreadPools.backGround(), true);
    }
}
