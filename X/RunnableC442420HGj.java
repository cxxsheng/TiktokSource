package X;

import O.O;
import android.app.ActivityManager;
import android.content.Context;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC442420HGj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0HLE a;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a.a;
        boolean z = false;
        if (!PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.hasAgreedForPrivacyDialog()) {
            C0HZA.LIZIZ("ToolUtils", "hasAgreedForPrivacyDialog return false when isSmpProcessStart is invoked.");
        } else {
            if (ToolUtils.LJJIIZ(context)) {
                C0HZA.LIZIZ("ToolUtils", "isSmpProcess return true when isSmpProcessStart is invoked.");
            } else {
                C0HZA.LIZIZ("ToolUtils", "getRunningAppProcesses is to be invoked when isSmpProcessStart is invoked.");
                try {
                    List<ActivityManager.RunningAppProcessInfo> listLJIILLIIL = ToolUtils.LJIILLIIL();
                    String packageName = context.getPackageName();
                    new StringBuilder();
                    String strC = O.C(packageName, ":smp");
                    if (listLJIILLIIL != null && !listLJIILLIIL.isEmpty()) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = listLJIILLIIL.iterator();
                        while (it.hasNext()) {
                            if (strC.equals(it.next().processName)) {
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "isSmpProcessStart", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            z = true;
            break;
        }
        if (z) {
            C0HLE c0hle = this.a;
            if (c0hle.e.LIZ(c0hle.a)) {
                C0HTH.LIZ("BDAlliance", "smp process is alive and cur process is second process,check process isolation after 5s");
                C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HGk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C0HTH.LIZ("BDAlliance", "start check process isolation");
                        boolean zLIZLLL = C442440HGl.LIZIZ().LIZLLL(this.a.a.a);
                        Context context2 = this.a.a.a;
                        boolean zLJIL = ToolUtils.LJIL(context2, context2.getPackageName());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check process isolation,allowStartOthersProcess:");
                        sb.append(zLIZLLL);
                        sb.append(" isApplicationForeground:");
                        sb.append(zLJIL);
                        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                        if (!zLIZLLL && !zLJIL) {
                            C0HTH.LIZ("BDAlliance", "cur process not on foreground but need process isolation,report event");
                            JSONObject jSONObject = new JSONObject();
                            this.a.a.add(jSONObject, PushMessageHelper.ERROR_TYPE, 1L);
                            this.a.a.add(jSONObject, PushServiceManager.get().getAliveMonitorService().getProcessStartInfoObject(this.a.a.a));
                            C0HLE c0hle2 = this.a.a;
                            c0hle2.add(jSONObject, "process", ToolUtils.LJIIJ(c0hle2.a));
                            C0HLE c0hle3 = this.a.a;
                            c0hle3.add(jSONObject, "first_process", ToolUtils.LJIILJJIL(c0hle3.a, C442440HGl.LIZIZ().LIZ(this.a.a.a)));
                            PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("alliance_process_isolation_error", jSONObject);
                        }
                    }
                }, 5000L);
                return;
            } else {
                C0HTH.LIZ("BDAlliance", "smp process is alive but cur process is not second process,not check process isolation");
                return;
            }
        }
        C0HTH.LIZ("BDAlliance", "smp process is not alive,needn't check process isolation after 5s");
    }

    public RunnableC442420HGj(C0HLE c0hle) {
        this.a = c0hle;
    }
}
