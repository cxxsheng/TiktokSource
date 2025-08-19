package X;

import com.GlobalProxyLancet;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.slardar.config.IConfigListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0iyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1267130iyC implements IConfigListener {
    public final /* synthetic */ ConfigManager a;

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onReady() {
    }

    public C1267130iyC(ConfigManager configManager) {
        this.a = configManager;
    }

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onRefresh(JSONObject jSONObject, final boolean z) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (C1284350jPy.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRefresh:");
                sb.append(z);
                sb.append(" ");
                sb.append(jSONObject);
                C1284320jPv.LIZ("APM-Config", StringBuilderCache.release(sb));
            }
            if (ApmContext.LJIIIIZZ() && this.a.mConfigData != null && z) {
                return;
            }
            final JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            this.a.interceptorAsyncTask = new AbstractRunnableC1267520iyp() { // from class: X.0iyD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LIZJ(this.c.a.interceptorAsyncTask);
                        ConfigManager configManager = this.c.a;
                        configManager.interceptorAsyncTask = null;
                        configManager.updateCurrentConfig(jSONObject2, z);
                        if (C1284350jPy.LIZ()) {
                            C1284320jPv.LIZ("APM-Config", "updateCurrentConfig:" + jSONObject2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm6.hub.con1.in.ConfigManager$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C1284320jPv.LIZJ("APM-Config", "onConfigChanged", e);
                    }
                }
            };
            C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LJ(this.a.interceptorAsyncTask);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.hub.con1.in.ConfigManager$2", "oref", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
