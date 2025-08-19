package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oN7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474780oN7 {
    public final PluginContext LIZ;
    public final IInteractGameService LIZIZ;
    public final CompositeDisposable LIZJ;
    public final RunnableC1474800oN9 LIZLLL;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0oN9] */
    public C1474780oN7(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.LIZ = pluginContext;
        this.LIZIZ = (IInteractGameService) ServiceManager.getService(IInteractGameService.class);
        this.LIZJ = new CompositeDisposable();
        this.LIZLLL = new Runnable() { // from class: X.0oN9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IInteractGameService iInteractGameService = this.a.LIZIZ;
                Intrinsics.checkNotNull(iInteractGameService);
                iInteractGameService.stopRunningPlugin("invited_end");
            }
        };
    }

    public final void LIZ(int i, C1474770oN6 c1474770oN6) throws JSONException {
        InterfaceC1465410o80 plugin = this.LIZ.getPlugin();
        if (plugin != null) {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonHelper.get(), c1474770oN6);
            try {
                jSONObjectAnyToJSONObject.put("type", i);
                jSONObjectAnyToJSONObject.put("left_time", c1474770oN6.LIZ() - c1474770oN6.LJ());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.son1.son2", "senscocou12e", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendScoreCountingEvent e = ");
                sb.append(e.getMessage());
                C1465310o7q.LJ("BaseOpenMethodUsingCryptData", StringBuilderCache.release(sb));
            }
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "apply(...)");
            plugin.sendEvent("onCounterStatusUpdate", jSONObjectAnyToJSONObject);
        }
    }
}
